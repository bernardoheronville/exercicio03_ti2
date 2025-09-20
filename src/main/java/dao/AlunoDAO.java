package dao;

import model.Aluno;

import java.sql.*;
import java.util.*;

public class AlunoDAO extends DAO {
    
    public AlunoDAO() {
        super();
        conectar();
    }
    
    public void finalize() {
        close();
    }
    
    public boolean inserirAluno(Aluno aluno) {
        boolean status = false;
        try {
            String sql = "INSERT INTO \"public\".\"aluno\" (codigo, nome, idade, nota) VALUES (?, ?, ?, ?)";
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, aluno.getCodigo());
            st.setString(2, aluno.getNome());
            st.setInt(3, aluno.getIdade());
            st.setDouble(4, aluno.getNota());
            st.executeUpdate();
            st.close();
            status = true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir aluno: " + e.getMessage());
        }
        return status;
    }
    
    public Aluno get(int codigo) {
        Aluno aluno = null;
        try {
            String sql = "SELECT * FROM \"public\".\"aluno\" WHERE codigo = ?";
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, codigo);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                aluno = new Aluno(rs.getInt("codigo"), rs.getString("nome"), rs.getInt("idade"), rs.getDouble("nota"));
            }
            st.close();
        } catch (SQLException e) {
            System.err.println("Erro ao buscar aluno: " + e.getMessage());
        }
        return aluno;
    }

    public List<Aluno> getAll() {
        List<Aluno> alunos = new ArrayList<>();
        try {
            String sql = "SELECT * FROM \"public\".\"aluno\" ORDER BY nome";
            PreparedStatement st = conexao.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Aluno p = new Aluno(rs.getInt("codigo"), rs.getString("nome"), rs.getInt("idade"), rs.getDouble("nota"));
                alunos.add(p);
            }
            st.close();
        } catch (Exception e) {
            System.err.println("Erro ao listar alunos: " + e.getMessage());
        }
        return alunos;
    }

    public boolean atualizarAluno(Aluno aluno) {
        boolean status = false;
        try {
            String sql = "UPDATE \"public\".\"aluno\" SET nome = ?, idade = ?, nota = ? WHERE codigo = ?";
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setString(1, aluno.getNome());
            st.setInt(2, aluno.getIdade());
            st.setDouble(3, aluno.getNota());
            st.setInt(4, aluno.getCodigo());
            st.executeUpdate();
            st.close();
            status = true;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar aluno: " + e.getMessage());
        }
        return status;
    }

    public boolean excluirAluno(int codigo) {
        boolean status = false;
        try {
            String sql = "DELETE FROM \"public\".\"aluno\" WHERE codigo = ?";
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, codigo);
            st.executeUpdate();
            st.close();
            status = true;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir aluno: " + e.getMessage());
        }
        return status;
    }
}