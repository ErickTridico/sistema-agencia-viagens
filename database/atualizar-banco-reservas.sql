
-- Atualizações do banco para controle de vagas e reservas.
-- Executar uma única vez em um banco que ainda não recebeu estas alterações.
-- As tabelas reserva e pacote_viagem devem existir previamente.

USE agencia_viagens;

-- Adiciona a data de criação das reservas.
ALTER TABLE reserva
ADD COLUMN data_criacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP;

-- Adiciona o controle de vagas dos pacotes.
ALTER TABLE pacote_viagem
ADD COLUMN vagas_totais INT NOT NULL DEFAULT 20,
ADD COLUMN vagas_disponiveis INT NOT NULL DEFAULT 20;

-- Adiciona o status de reserva expirada.
ALTER TABLE reserva
MODIFY COLUMN status
ENUM('Pendente', 'Confirmada', 'Cancelada', 'Expirada')
NOT NULL DEFAULT 'Pendente';
