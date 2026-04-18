create table IF NOT EXISTS tarefas (
                         id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         nome varchar(200) not null,
                         descricao varchar(500) not NULL,
                         status int not null,
                         observacoes varchar(500),
                         data_criacao DATE not NULL,
                         data_atualizacao DATE
);