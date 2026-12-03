	
	package main.dao;
	
	import main.Reserva;
	import main.Cliente;
	import main.PacoteViagem;
	import main.Conexao;
	
	import java.time.LocalDate;
	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.sql.Date;
	import java.sql.Timestamp;
	
	import java.util.ArrayList;
	import java.util.HashMap;
	import java.util.List;
	import java.util.Map;
	
	public class ReservaDAO {
	
	    public int cadastrarReserva(Reserva reserva, int idCliente, int idPacote)
	            throws SQLException {
	
	        if (reserva == null || reserva.getData() == null
	                || !reserva.getData().isAfter(LocalDate.now())) {
	
	            throw new SQLException(
	                "A data da viagem deve ser posterior à data atual."
	            );
	        }
	
	        int quantidade = reserva.getQuantidade();
	
	        if (quantidade <= 0) {
	            throw new SQLException(
	                "A quantidade de passageiros deve ser maior que zero."
	            );
	        }
	
	        if (idCliente <= 0 || idPacote <= 0) {
	            throw new SQLException("Dados inválidos.");
	        }
	
	        String sqlVaga = "UPDATE pacote_viagem "
	                + "SET vagas_disponiveis = vagas_disponiveis - ? "
	                + "WHERE id_pacote = ? AND vagas_disponiveis >= ?";
	
	        String sqlReserva = "INSERT INTO reserva "
	                + "(data, quantidade, status, id_cliente, id_pacote) "
	                + "VALUES (?, ?, 'Pendente', ?, ?)";
	
	        try (Connection conexao = Conexao.conectar()) {
	
	            if (conexao == null) {
	                throw new SQLException(
	                    "Não foi possível conectar ao banco de dados."
	                );
	            }
	
	            conexao.setAutoCommit(false);
	
	            try {
	
	                if (!existeCliente(conexao, idCliente)) {
	                    throw new SQLException("Cliente não encontrado.");
	                }
	
	                if (!existePacote(conexao, idPacote)) {
	                    throw new SQLException("Pacote não encontrado.");
	                }
	
	                expirarReservasVencidas(conexao, idPacote);
	
	                try (PreparedStatement stmt =
	                        conexao.prepareStatement(sqlVaga)) {
	
	                    stmt.setInt(1, quantidade);
	                    stmt.setInt(2, idPacote);
	                    stmt.setInt(3, quantidade);
	
	                    if (stmt.executeUpdate() == 0) {
	                        throw new SQLException(
	                            "Não há vagas suficientes para esta reserva."
	                        );
	                    }
	                }
	
	                int codigo;
	
	                try (PreparedStatement stmt = conexao.prepareStatement(
	                        sqlReserva, PreparedStatement.RETURN_GENERATED_KEYS)) {
	
	                    stmt.setDate(1, Date.valueOf(reserva.getData()));
	                    stmt.setInt(2, quantidade);
	                    stmt.setInt(3, idCliente);
	                    stmt.setInt(4, idPacote);
	
	                    stmt.executeUpdate();
	
	                    try (ResultSet resultado = stmt.getGeneratedKeys()) {
	
	                        if (resultado.next()) {
	                            codigo = resultado.getInt(1);
	                        } else {
	                            throw new SQLException(
	                                "Não foi possível obter o código da reserva."
	                            );
	                        }
	                    }
	                }
	
	                conexao.commit();
	                return codigo;
	
	            } catch (SQLException | RuntimeException e) {
	                conexao.rollback();
	                throw e;
	            }
	        }
	    }
	
	    private boolean existeCliente(Connection conexao, int idCliente)
	            throws SQLException {
	
	        String sql = "SELECT 1 FROM cliente WHERE id_usuario = ?";
	
	        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	            stmt.setInt(1, idCliente);
	
	            try (ResultSet resultado = stmt.executeQuery()) {
	                return resultado.next();
	            }
	        }
	    }
	
	    private boolean existePacote(Connection conexao, int idPacote)
	            throws SQLException {
	
	        String sql = "SELECT 1 FROM pacote_viagem WHERE id_pacote = ?";
	
	        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	            stmt.setInt(1, idPacote);
	
	            try (ResultSet resultado = stmt.executeQuery()) {
	                return resultado.next();
	            }
	        }
	    }
	
	    public boolean confirmarReserva(int codigo) throws SQLException {
	
	        String sql = "SELECT id_pacote, quantidade, status, "
	                + "(data_criacao <= DATE_SUB(NOW(), INTERVAL 7 DAY) "
	                + "OR data <= CURDATE()) AS vencida "
	                + "FROM reserva WHERE codigo = ? FOR UPDATE";
	
	        try (Connection conexao = Conexao.conectar()) {
	
	            if (conexao == null) {
	                throw new SQLException(
	                    "Não foi possível conectar ao banco de dados."
	                );
	            }
	
	            conexao.setAutoCommit(false);
	
	            try {
	
	                int idPacote;
	                int quantidade;
	                String status;
	                boolean vencida;
	
	                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	                    stmt.setInt(1, codigo);
	
	                    try (ResultSet resultado = stmt.executeQuery()) {
	
	                        if (!resultado.next()) {
	                            conexao.commit();
	                            return false;
	                        }
	
	                        idPacote = resultado.getInt("id_pacote");
	                        quantidade = resultado.getInt("quantidade");
	                        status = resultado.getString("status");
	                        vencida = resultado.getBoolean("vencida");
	                    }
	                }
	
	                if ("Confirmada".equals(status)) {
	                    conexao.commit();
	                    return true;
	                }
	
	                if (!"Pendente".equals(status)) {
	                    conexao.commit();
	                    return false;
	                }
	
	                if (vencida) {
	
	                    atualizarStatus(conexao, codigo, "Expirada");
	
	                    liberarVagas(conexao, idPacote, quantidade);
	
	                    conexao.commit();
	                    return false;
	                }
	
	                atualizarStatus(conexao, codigo, "Confirmada");
	
	                conexao.commit();
	                return true;
	
	            } catch (SQLException | RuntimeException e) {
	                conexao.rollback();
	                throw e;
	            }
	        }
	    }
	
	    public boolean cancelarReserva(int codigo) throws SQLException {
	
	        String sql = "SELECT id_pacote, quantidade, status, "
	                + "(data_criacao <= DATE_SUB(NOW(), INTERVAL 7 DAY) "
	                + "OR data <= CURDATE()) AS vencida "
	                + "FROM reserva WHERE codigo = ? FOR UPDATE";
	
	        try (Connection conexao = Conexao.conectar()) {
	
	            if (conexao == null) {
	                throw new SQLException(
	                    "Não foi possível conectar ao banco de dados."
	                );
	            }
	
	            conexao.setAutoCommit(false);
	
	            try {
	
	                int idPacote;
	                int quantidade;
	                String status;
	                boolean vencida;
	
	                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	                    stmt.setInt(1, codigo);
	
	                    try (ResultSet resultado = stmt.executeQuery()) {
	
	                        if (!resultado.next()) {
	                            conexao.commit();
	                            return false;
	                        }
	
	                        idPacote = resultado.getInt("id_pacote");
	                        quantidade = resultado.getInt("quantidade");
	                        status = resultado.getString("status");
	                        vencida = resultado.getBoolean("vencida");
	                    }
	                }
	
	                if ("Pendente".equals(status) && vencida) {
	
	                    atualizarStatus(conexao, codigo, "Expirada");
	
	                    liberarVagas(conexao, idPacote, quantidade);
	
	                    conexao.commit();
	                    return false;
	                }
	
	                if (!"Pendente".equals(status)
	                        && !"Confirmada".equals(status)) {
	
	                    conexao.commit();
	                    return false;
	                }
	
	                if ("Confirmada".equals(status)) {
	
	                    String sqlData = "SELECT data <= CURDATE() "
	                            + "AS viagem_iniciada FROM reserva "
	                            + "WHERE codigo = ?";
	
	                    try (PreparedStatement stmt =
	                            conexao.prepareStatement(sqlData)) {
	
	                        stmt.setInt(1, codigo);
	
	                        try (ResultSet resultado = stmt.executeQuery()) {
	
	                            if (resultado.next()
	                                    && resultado.getBoolean("viagem_iniciada")) {
	
	                                conexao.commit();
	                                return false;
	                            }
	                        }
	                    }
	                }
	
	                int atualizadas = cancelarStatus(conexao, codigo);
	
	                if (atualizadas == 0) {
	                    conexao.rollback();
	                    return false;
	                }
	
	                liberarVagas(conexao, idPacote, quantidade);
	
	                conexao.commit();
	                return true;
	
	            } catch (SQLException | RuntimeException e) {
	                conexao.rollback();
	                throw e;
	            }
	        }
	    }
	
	    public Reserva consultarReserva(int codigo) throws SQLException {
	
	        expirarReservasVencidas();
	
	        String sql = """
	            SELECT
	                r.codigo,
	                r.data,
	                r.data_criacao,
	                r.status,
	                r.quantidade,
	
	                u.nome AS cliente_nome,
	                u.email AS cliente_email,
	                c.telefone AS cliente_telefone,
	                c.cpf AS cliente_cpf,
	
	                p.id_pacote,
	                p.destino,
	                p.duracao_dias,
	                p.preco,
	                p.hospedagem,
	                p.voo_ida,
	                p.voo_volta,
	                p.vagas_totais,
	                p.vagas_disponiveis
	
	            FROM reserva r
	
	            INNER JOIN cliente c
	                ON r.id_cliente = c.id_usuario
	
	            INNER JOIN usuario u
	                ON c.id_usuario = u.id_usuario
	
	            INNER JOIN pacote_viagem p
	                ON r.id_pacote = p.id_pacote
	
	            WHERE r.codigo = ?
	            """;
	
	        try (Connection conexao = Conexao.conectar()) {
	
	            if (conexao == null) {
	                throw new SQLException(
	                    "Não foi possível conectar ao banco de dados."
	                );
	            }
	
	            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	                stmt.setInt(1, codigo);
	
	                try (ResultSet resultado = stmt.executeQuery()) {
	
	                    if (resultado.next()) {
	
	                        Cliente cliente = new Cliente(
	                            resultado.getString("cliente_nome"),
	                            resultado.getString("cliente_email"),
	                            resultado.getString("cliente_telefone"),
	                            resultado.getString("cliente_cpf")
	                        );
	
	                        PacoteViagem pacote = new PacoteViagem(
	                            resultado.getInt("id_pacote"),
	                            resultado.getString("destino"),
	                            resultado.getInt("duracao_dias"),
	                            resultado.getDouble("preco"),
	                            null,
	                            resultado.getString("hospedagem"),
	                            resultado.getString("voo_ida"),
	                            resultado.getString("voo_volta"),
	                            resultado.getInt("vagas_totais"),
	                            resultado.getInt("vagas_disponiveis")
	                        );
	
	                        Timestamp timestamp =
	                            resultado.getTimestamp("data_criacao");
	
	                        return new Reserva(
	                            resultado.getInt("codigo"),
	                            resultado.getDate("data").toLocalDate(),
	                            cliente,
	                            pacote,
	                            resultado.getString("status"),
	                            timestamp.toLocalDateTime(),
	                            resultado.getInt("quantidade")
	                        );
	                    }
	                }
	            }
	        }
	
	        return null;
	    }
	    
		public Reserva consultarReservaPorCodigoECpf(int codigo, String cpf)
		        throws SQLException {
		
		    if (codigo <= 0 || cpf == null) {
		        return null;
		    }
		
		    String cpfNumeros = cpf.replaceAll("\\D", "");
		
		    if (!cpfNumeros.matches("\\d{11}")) {
		        return null;
		    }
		
		    expirarReservasVencidas();
		
		    String sql = """
		        SELECT
		            r.codigo,
		            r.data,
		            r.data_criacao,
		            r.status,
		            r.quantidade,
		
		            u.nome AS cliente_nome,
		            u.email AS cliente_email,
		            c.telefone AS cliente_telefone,
		            c.cpf AS cliente_cpf,
		
		            p.id_pacote,
		            p.destino,
		            p.duracao_dias,
		            p.preco,
		            p.hospedagem,
		            p.voo_ida,
		            p.voo_volta,
		            p.vagas_totais,
		            p.vagas_disponiveis
		
		        FROM reserva r
		
		        INNER JOIN cliente c
		            ON r.id_cliente = c.id_usuario
		
		        INNER JOIN usuario u
		            ON c.id_usuario = u.id_usuario
		
		        INNER JOIN pacote_viagem p
		            ON r.id_pacote = p.id_pacote
		
		        WHERE r.codigo = ?
		        AND c.cpf = ?
		        """;
		
		    try (Connection conexao = Conexao.conectar()) {
		
		        if (conexao == null) {
		            throw new SQLException(
		                "Não foi possível conectar ao banco de dados."
		            );
		        }
		
		        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
		
		            stmt.setInt(1, codigo);
		            stmt.setString(2, cpfNumeros);
		
		            try (ResultSet resultado = stmt.executeQuery()) {
		
		                if (resultado.next()) {
		
		                    Cliente cliente = new Cliente(
		                        resultado.getString("cliente_nome"),
		                        resultado.getString("cliente_email"),
		                        resultado.getString("cliente_telefone"),
		                        resultado.getString("cliente_cpf")
		                    );
		
		                    PacoteViagem pacote = new PacoteViagem(
		                        resultado.getInt("id_pacote"),
		                        resultado.getString("destino"),
		                        resultado.getInt("duracao_dias"),
		                        resultado.getDouble("preco"),
		                        null,
		                        resultado.getString("hospedagem"),
		                        resultado.getString("voo_ida"),
		                        resultado.getString("voo_volta"),
		                        resultado.getInt("vagas_totais"),
		                        resultado.getInt("vagas_disponiveis")
		                    );
		
		                    Timestamp timestamp =
		                        resultado.getTimestamp("data_criacao");
		
		                    return new Reserva(
		                        resultado.getInt("codigo"),
		                        resultado.getDate("data").toLocalDate(),
		                        cliente,
		                        pacote,
		                        resultado.getString("status"),
		                        timestamp.toLocalDateTime(),
		                        resultado.getInt("quantidade")
		                    );
		                }
		            }
		        }
		    }
		
		    return null;
		}

	
	    public void expirarReservasVencidas() throws SQLException {
	
	        try (Connection conexao = Conexao.conectar()) {
	
	            if (conexao == null) {
	                throw new SQLException(
	                    "Não foi possível conectar ao banco de dados."
	                );
	            }
	
	            conexao.setAutoCommit(false);
	
	            try {
	
	                expirarReservasVencidas(conexao, null);
	
	                conexao.commit();
	
	            } catch (SQLException | RuntimeException e) {
	                conexao.rollback();
	                throw e;
	            }
	        }
	    }
	
	    private void expirarReservasVencidas(
	            Connection conexao, Integer idPacote)
	            throws SQLException {
	
	        String sql = "SELECT codigo, id_pacote, quantidade FROM reserva "
	                + "WHERE status = 'Pendente' "
	                + "AND (data_criacao <= DATE_SUB(NOW(), INTERVAL 7 DAY) "
	                + "OR data <= CURDATE()) ";
	
	        if (idPacote != null) {
	            sql += "AND id_pacote = ? ";
	        }
	
	        sql += "ORDER BY codigo FOR UPDATE";
	
	        Map<Integer, Integer> vagasPorPacote = new HashMap<>();
	        List<Integer> codigos = new ArrayList<>();
	        List<Integer> pacotes = new ArrayList<>();
	        List<Integer> quantidades = new ArrayList<>();
	
	        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	            if (idPacote != null) {
	                stmt.setInt(1, idPacote);
	            }
	
	            try (ResultSet resultado = stmt.executeQuery()) {
	
	                while (resultado.next()) {
	                    codigos.add(resultado.getInt("codigo"));
	                    pacotes.add(resultado.getInt("id_pacote"));
	                    quantidades.add(resultado.getInt("quantidade"));
	                }
	            }
	        }
	
	        for (int i = 0; i < codigos.size(); i++) {
	
	            int codigo = codigos.get(i);
	            int pacote = pacotes.get(i);
	            int quantidade = quantidades.get(i);
	
	            int atualizadas = atualizarStatus(
	                conexao, codigo, "Expirada"
	            );
	
	            if (atualizadas > 0) {
	
	                vagasPorPacote.put(
	                    pacote,
	                    vagasPorPacote.getOrDefault(pacote, 0) + quantidade
	                );
	            }
	        }
	
	        for (Map.Entry<Integer, Integer> entrada
	                : vagasPorPacote.entrySet()) {
	
	            liberarVagas(
	                conexao,
	                entrada.getKey(),
	                entrada.getValue()
	            );
	        }
	    }
	
	    private int atualizarStatus(
	            Connection conexao, int codigo, String status)
	            throws SQLException {
	
	        String sql = "UPDATE reserva SET status = ? "
	                + "WHERE codigo = ? AND status = 'Pendente'";
	
	        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	            stmt.setString(1, status);
	            stmt.setInt(2, codigo);
	
	            return stmt.executeUpdate();
	        }
	    }
	
	    private int cancelarStatus(Connection conexao, int codigo)
	            throws SQLException {
	
	        String sql = "UPDATE reserva SET status = 'Cancelada' "
	                + "WHERE codigo = ? "
	                + "AND status IN ('Pendente', 'Confirmada')";
	
	        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	            stmt.setInt(1, codigo);
	
	            return stmt.executeUpdate();
	        }
	    }
	
	    private void liberarVagas(
	            Connection conexao, int idPacote, int quantidade)
	            throws SQLException {
	
	        String sql = "UPDATE pacote_viagem "
	                + "SET vagas_disponiveis = LEAST("
	                + "vagas_totais, vagas_disponiveis + ?) "
	                + "WHERE id_pacote = ?";
	
	        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
	
	            stmt.setInt(1, quantidade);
	            stmt.setInt(2, idPacote);
	
	            stmt.executeUpdate();
	        }
	    }
	}
