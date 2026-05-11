package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Aluno;
import util.Conexao;

public class AlunoDAO {

    // 🔹 CADASTRAR
    public void cadastrar(Aluno aluno) throws Exception {
        try (Connection con = Conexao.getConexao()) {

            String sql = "INSERT INTO aluno (nome, cpf, idade, telefone, email, peso, altura,objetivo, matricula, plano) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement comando = con.prepareStatement(sql); 

            comando.setString(1, aluno.getNome());
            comando.setString(2, aluno.getCpf());
            comando.setInt(3, aluno.getIdade());
            comando.setString(4, aluno.getTelefone());
            comando.setString(5, aluno.getEmail());
            comando.setDouble(6, aluno.getPeso());
            comando.setDouble(7, aluno.getAltura());
            comando.setString(8, aluno.getObjetivo());
            comando.setString(9, aluno.getMatricula());
            comando.setString(10, aluno.getPlano());

            comando.execute();
            con.close();
        }
    }

    // 🔹 EXCLUIR
    public void excluir(int id) throws Exception {
        try (Connection con = Conexao.getConexao()) {

            String sql = "DELETE FROM aluno WHERE id = ?";
            PreparedStatement comando = con.prepareStatement(sql);

            comando.setInt(1, id);
            comando.execute();
            con.close();
        }
    }

    // 🔹 ATUALIZAR
    public void atualizar(Aluno aluno) throws Exception {
        try (Connection con = Conexao.getConexao()) {

            String sql = "UPDATE aluno SET nome=?, cpf=?, idade=?, telefone=?, email=?, peso=?, altura=?, objetivo=?, matricula=?, plano=?  WHERE id=?";
            PreparedStatement comando = con.prepareStatement(sql);

            comando.setString(1, aluno.getNome());
            comando.setString(2, aluno.getCpf());
            comando.setInt(3, aluno.getIdade());
            comando.setString(4, aluno.getTelefone());
            comando.setString(5, aluno.getEmail());
            comando.setDouble(6, aluno.getPeso());
            comando.setDouble(7, aluno.getAltura());
            comando.setString(8, aluno.getObjetivo());
            comando.setString(9, aluno.getMatricula());
            comando.setString(10, aluno.getPlano());
            comando.setInt(11, aluno.getId());

            comando.execute();
            con.close();
        }
    }

    // 🔹 BUSCAR POR ID
    public Aluno consultarById(int id) throws Exception {

        Aluno aluno = null;

        try (Connection con = Conexao.getConexao()) {

            String sql = "SELECT * FROM aluno WHERE id=?";
            PreparedStatement comando = con.prepareStatement(sql);

            comando.setInt(1, id);
            ResultSet rs = comando.executeQuery();

            if (rs.next()) {
                aluno = Aluno.getBuilder()
                        .comId(rs.getInt("id"))
                        .comNome(rs.getString("nome"))
                        .comCpf(rs.getString("cpf"))
                        .comIdade(rs.getInt("idade"))
                        .constroi();
            }
        }

        return aluno;
    }
    // 🔹 LISTAR TODOS
    public List<Aluno> consultarTodos() throws Exception {

        List<Aluno> lista = new ArrayList<>();

        try (Connection con = Conexao.getConexao()) {

            String sql = "SELECT * FROM aluno";
            PreparedStatement comando = con.prepareStatement(sql);

            ResultSet rs = comando.executeQuery();

            while (rs.next()) {
                Aluno aluno = Aluno.getBuilder()
                        .comId(rs.getInt("id"))
                        .comNome(rs.getString("nome"))
                        .comCpf(rs.getString("cpf"))
                        .comIdade(rs.getInt("idade"))
                        .constroi();

                lista.add(aluno);
            }
        }

        return lista;
    }
}
