create table usuario(
id integer primary key auto_increment not null,
nome text not null,
email text not null,
data_cadastro datetime not null);

create table post(
id integer primary key auto_increment not null,
conteudo text not null,
data_criacao datetime not null,
autor integer not null references usuario(id));

create table curtida(
id integer primary key auto_increment not null,
usuario integer not null references usuario(id),
post integer not null references post(id));

create table comentario(
id integer primary key auto_increment not null,
texto text not null,
autor integer not null references usuario(id),
post integer not null references post(id),
data_criacao datetime not null);
