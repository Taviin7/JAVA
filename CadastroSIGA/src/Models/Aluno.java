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
public class Aluno {

    public int ra;
    public String nome;
    public String sexo;
    public String semestre;
    public String curso;

    public int getRA() {
        return ra;
    }

    public String getNome() {
        return nome;
    }

    public String getSexo() {
        return sexo;
    }

    public String getSemestre() {
        return semestre;
    }

    public String getCurso() {
        return curso;
    }

    public void setRA(int id) {
        this.ra = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}
