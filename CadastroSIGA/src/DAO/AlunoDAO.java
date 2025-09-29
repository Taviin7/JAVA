/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import Connection.Conexao;
import Models.Aluno;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author 2830482411045
 */
public class AlunoDAO {

    private Conexao conexao;
    private Connection conn;

    public AlunoDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    public void inserirAluno(Aluno aluno) {
        String query = "INSERT INTO Aluno(alu_nome, alu_sexo, alu_semestre, alu_curso) VALUES(?, ?, ?, ?);";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(query);
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getSexo());
            stmt.setString(3, aluno.getSemestre());
            stmt.setString(4, aluno.getCurso());

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Aluno cadastrado com sucesso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir Aluno " + e.getMessage());
        }
    }//fim de inserir aluno

    public Aluno buscarAluno(int ra) {
        String query = "SELECT * from Aluno WHERE alu_ra = ?;";

        try {
            PreparedStatement stmt = conn.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_UPDATABLE);
            stmt.setInt(1, ra);
            ResultSet rs = stmt.executeQuery();
            Aluno aluno = new Aluno();
            rs.first();
            aluno.setRA(ra);
            aluno.setNome(rs.getString("alu_nome"));
            aluno.setSexo(rs.getString("alu_sexo"));
            aluno.setCurso(rs.getString("alu_curso"));
            aluno.setSemestre(rs.getString("alu_semestre"));

            JOptionPane.showMessageDialog(null, "Aluno encontrado!!");

            return aluno;
        } catch (SQLException ex) {
            System.out.println("Erro ao consultar aluno: " + ex.getMessage());
            return null;
        }
    }//fim do buscarAluno

    public void editarAluno(Aluno aluno) {
        String query = "UPDATE Aluno SET alu_nome = ?, alu_sexo = ?, alu_curso = ?, alu_semestre = ? WHERE alu_ra = ?;";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(query);
            stmt.setString(1, aluno.nome);
            stmt.setString(2, aluno.sexo);
            stmt.setString(3, aluno.curso);
            stmt.setString(4, aluno.semestre);
            stmt.setInt(5, aluno.ra);

            stmt.execute();
            JOptionPane.showMessageDialog(null, "Dados de Aluno atualizados com sucesso!!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados de Aluno " + e.getMessage());
        }

    }

    public void excluirAluno(int ra) {
        try {
            String sql = "DELETE FROM Aluno WHERE alu_ra = ?;";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, ra);
            stmt.execute();
        } catch (SQLException ex) {
            System.out.println("Erro ao excluir Aluno: " + ex.getMessage());
        }
    }
}
