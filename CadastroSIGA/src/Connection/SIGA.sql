-- drop database if exists SIGA;
create database SIGA;
use SIGA;

create table Professor(
	pro_id int not null auto_increment primary key,
    pro_nome varchar(45),
    pro_sexo varchar(9),
    pro_disciplina varchar(30),
    pro_salario double
);

create table Aluno(
	alu_ra int not null auto_increment primary key,
    alu_nome varchar(45),
    alu_sexo varchar(9),
    alu_semestre varchar(12),
    alu_curso varchar(45)
);

select * from Aluno;