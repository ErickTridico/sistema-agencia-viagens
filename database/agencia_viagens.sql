-- ============================================================
--  Banco de dados completo: Agência de Viagens (MySQL 8+)
--
--  Cria o banco, as tabelas, o usuário usado pela aplicação
--  (veja Conexao.java) e o primeiro Gerente para o login.
--
--  Pode ser executado em um banco novo. Também pode ser
--  executado de novo sem apagar dados, pois só cria o que
--  ainda não existe. Execute com um usuário administrador
--  do MySQL (por exemplo, root).
--
--  Se o seu banco já existe e foi criado com os scripts
--  antigos, ele continua funcionando: este arquivo não altera
--  tabelas existentes.
-- ============================================================

CREATE DATABASE IF NOT EXISTS agencia_viagens
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE agencia_viagens;

-- ------------------------------------------------------------
-- USUARIO (superclasse): dados comuns a clientes e funcionários.
-- senha_hash só é preenchida para funcionários (login).
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(150) NOT NULL,
    email      VARCHAR(150) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NULL
);

-- ------------------------------------------------------------
-- CLIENTE (herda de Usuario)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS cliente (
    id_usuario INT PRIMARY KEY,
    telefone   VARCHAR(20) NOT NULL,
    cpf        CHAR(11)    NOT NULL UNIQUE,
    CONSTRAINT fk_cliente_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
        ON DELETE CASCADE
);

-- ------------------------------------------------------------
-- FUNCIONARIO (herda de Usuario)
-- O cargo "Gerente" libera o cadastro de funcionários no painel.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS funcionario (
    id_usuario INT PRIMARY KEY,
    cargo      VARCHAR(50) NOT NULL,
    matricula  INT         NOT NULL UNIQUE,
    CONSTRAINT fk_funcionario_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
        ON DELETE CASCADE
);

-- ------------------------------------------------------------
-- PACOTE_VIAGEM (Funcionario 1 ---- 0..* PacoteViagem)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS pacote_viagem (
    id_pacote         INT AUTO_INCREMENT PRIMARY KEY,
    destino           VARCHAR(100)   NOT NULL,
    duracao_dias      INT            NOT NULL,
    preco             DECIMAL(10, 2) NOT NULL,
    hospedagem        VARCHAR(150)   NOT NULL DEFAULT 'A definir',
    voo_ida           VARCHAR(150)   NOT NULL DEFAULT 'A definir',
    voo_volta         VARCHAR(150)   NOT NULL DEFAULT 'A definir',
    vagas_totais      INT            NOT NULL DEFAULT 20,
    vagas_disponiveis INT            NOT NULL DEFAULT 20,
    id_funcionario    INT            NOT NULL,
    CONSTRAINT chk_pacote_duracao CHECK (duracao_dias > 0),
    CONSTRAINT chk_pacote_preco   CHECK (preco >= 0),
    CONSTRAINT chk_pacote_vagas   CHECK (
        vagas_totais >= 0
        AND vagas_disponiveis >= 0
        AND vagas_disponiveis <= vagas_totais
    ),
    CONSTRAINT fk_pacote_funcionario
        FOREIGN KEY (id_funcionario) REFERENCES funcionario (id_usuario)
);

-- ------------------------------------------------------------
-- RESERVA (Cliente 1 ---- 0..* Reserva, PacoteViagem 1 ---- 0..* Reserva)
-- Status: Pendente -> Confirmada | Cancelada | Expirada
-- (Pendente vira Expirada após 7 dias ou quando a data da viagem chega)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS reserva (
    codigo       INT AUTO_INCREMENT PRIMARY KEY,
    data         DATE     NOT NULL,
    status       ENUM('Pendente', 'Confirmada', 'Cancelada', 'Expirada')
                 NOT NULL DEFAULT 'Pendente',
    data_criacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    id_cliente   INT      NOT NULL,
    id_pacote    INT      NOT NULL,
    CONSTRAINT fk_reserva_cliente
        FOREIGN KEY (id_cliente) REFERENCES cliente (id_usuario),
    CONSTRAINT fk_reserva_pacote
        FOREIGN KEY (id_pacote) REFERENCES pacote_viagem (id_pacote),
    INDEX idx_reserva_cliente (id_cliente),
    INDEX idx_reserva_pacote (id_pacote),
    INDEX idx_reserva_status (status)
);

-- ------------------------------------------------------------
-- USUÁRIO DO MYSQL USADO PELA APLICAÇÃO
-- (os mesmos dados que estão em Conexao.java)
-- ------------------------------------------------------------
CREATE USER IF NOT EXISTS 'agencia_app'@'localhost'
    IDENTIFIED BY 'projeto123';

GRANT SELECT, INSERT, UPDATE, DELETE
    ON agencia_viagens.* TO 'agencia_app'@'localhost';

-- ------------------------------------------------------------
-- PRIMEIRO GERENTE (para entrar na área administrativa)
--
--   E-mail:    gerente@agencia.com
--   Senha:     Gerente@123
--   Matrícula: 1000
--
-- Depois do primeiro acesso, cadastre os demais funcionários
-- pela tela "Funcionários" do painel (disponível só ao Gerente).
-- A senha abaixo está salva como hash (PBKDF2), nunca em texto.
-- ------------------------------------------------------------
INSERT INTO usuario (nome, email, senha_hash)
SELECT 'Gerente Inicial', 'gerente@agencia.com',
       'pbkdf2$210000$VOS9WdaC48UiMZNHckKNaQ==$Vx+7HQLFvQ/bKp0Pn0FKfFALMAOBUHNPDh74uHER5Hc='
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM usuario WHERE email = 'gerente@agencia.com')
  AND NOT EXISTS (SELECT 1 FROM funcionario WHERE matricula = 1000);

INSERT INTO funcionario (id_usuario, cargo, matricula)
SELECT u.id_usuario, 'Gerente', 1000
FROM usuario u
WHERE u.email = 'gerente@agencia.com'
  AND NOT EXISTS (SELECT 1 FROM funcionario f WHERE f.id_usuario = u.id_usuario)
  AND NOT EXISTS (SELECT 1 FROM funcionario WHERE matricula = 1000);

-- Conferência: deve listar o Gerente.
SELECT u.id_usuario, u.nome, u.email, f.cargo, f.matricula
FROM usuario u
JOIN funcionario f ON f.id_usuario = u.id_usuario;
