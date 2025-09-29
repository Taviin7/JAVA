/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import Connection.Conexao;
import Models.Professor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author 2830482411045
 */
public class ProfessorDAO {

    private Conexao conexao;
    private Connection conn;

    public ProfessorDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    public void inserirProfessor(Professor professor) {
        String query = "INSERT INTO Professor(pro_nome, pro_sexo, pro_disciplina, pro_salario) VALUES(?, ?, ?, ?);";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(query);
            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getSexo());
            stmt.setString(3, professor.getDisciplina());
            stmt.setFloat(4, professor.getSalario());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Professor cadastrado com sucesso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir Professor " + e.getMessage());
        }
    }//fim de inserir aluno

    public Professor buscarProfessor(int id) {
        String query = "SELECT * from Professor WHERE pro_id = ?;";

        try {
            PreparedStatement stmt = conn.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_UPDATABLE);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            Professor pro = new Professor();
            rs.first();
            pro.setId(id);
            pro.setNome(rs.getString("pro_nome"));
            pro.setSexo(rs.getString("pro_sexo"));
            pro.setDisciplina(rs.getString("pro_disciplina"));
            pro.setSalario(rs.getInt("pro_salario"));

            JOptionPane.showMessageDialog(null, "Professor encontrado!!");

            return pro;
        } catch (SQLException ex) {
            System.out.println("Erro ao consultar professor: " + ex.getMessage());
            return null;
        }
    }//fim do buscarAluno

    public void editarProfessor(Professor pro) {
        String query = "UPDATE Professor SET pro_nome = ?, pro_sexo = ?, pro_disciplina = ?, pro_salario = ? WHERE pro_id = ?;";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(query);
            stmt.setString(1, pro.nome);
            stmt.setString(2, pro.sexo);
            stmt.setString(3, pro.disciplina);
            stmt.setFloat(4, pro.salario);
            stmt.setInt(5, pro.id);

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Dados de Professo atualizados com sucesso!!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados de Professor " + e.getMessage());
        }

    }

    public void excluirProfessor(int id) {
        try {
            String sql = "DELETE FROM Professor WHERE pro_id = ?;";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
        } catch (SQLException ex) {
            System.out.println("Erro ao excluir Professor:" + ex.getMessage());
        }
    }
}
