CREATE TABLE veiculos
(
    veiculo_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    marca        VARCHAR(255),
    modelo       VARCHAR(255),
    placa        VARCHAR(255),
    ano          INT,
    cor          VARCHAR(255),
    valor_diaria DECIMAL(10, 2)
);

INSERT INTO veiculos(marca, modelo, placa, ano, cor, valor_diaria)
VALUES ('BMW', 'X5', 'ABC-1234', 2019, 'Preto', 1560.00);

INSERT INTO veiculos(marca, modelo, placa, ano, cor, valor_diaria)
VALUES ('Toyota', 'Corolla', 'XYZ-5678', 2021, 'Branco', 320.00);

INSERT INTO veiculos(marca, modelo, placa, ano, cor, valor_diaria)
VALUES ('Fiat', 'Argo', 'DEF-9012', 2020, 'Vermelho', 280.00);


CREATE TABLE pessoas
(
    pessoa_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome      VARCHAR(255),
    cpf       VARCHAR(11),
    telefone  VARCHAR(255),
    email     VARCHAR(255)
);

INSERT INTO pessoas(nome, cpf, telefone, email)
VALUES ('Luana Matos', '12345678912', '5542998571415', 'luhmatos@gmail.com');

INSERT INTO pessoas(nome, cpf, telefone, email)
VALUES ('Eduardo Schiliga', '98765432165', '5542998372701', 'eschiliga@outlook.com');

CREATE TABLE alugueis
(
    aluguel_id  BIGINT AUTO_INCREMENT PRIMARY KEY,
    pessoa_id   BIGINT NOT NULL,
    veiculo_id  BIGINT NOT NULL,
    data_inicio DATE,
    data_fim    DATE,
    valor_total DECIMAL(10, 2),

    FOREIGN KEY (pessoa_id) REFERENCES pessoas (pessoa_id),
    FOREIGN KEY (veiculo_id) REFERENCES veiculos (veiculo_id)
);

INSERT INTO alugueis(pessoa_id, veiculo_id, data_inicio, data_fim, valor_total)
VALUES (1, 1, '2021-01-01', '2021-01-05', 1560.00);

INSERT INTO alugueis(pessoa_id, veiculo_id, data_inicio, data_fim, valor_total)
VALUES (2, 2, '2021-01-01', '2021-01-05', 320.00);
