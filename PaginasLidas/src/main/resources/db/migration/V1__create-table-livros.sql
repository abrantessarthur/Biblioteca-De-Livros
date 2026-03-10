create table livros(

    id bigint not null auto_increment,
    nomeDoLivro varchar(100) not null,
    anoDeLancamento varchar (20) not null,
    numeroDePaginas int not null,
    primary key(id)

);