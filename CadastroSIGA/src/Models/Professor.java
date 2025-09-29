/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Models;

/**
 *
 * @author 2830482411045
 */
public class Professor {

    public int id;
    public String nome;
    public String disciplina;
    public String sexo;
    public float salario;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
    
    public String getSexo() {
        return sexo;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public float getSalario() {
        return salario;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }
}
