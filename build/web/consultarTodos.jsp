<%@page import="java.util.List"%>
<%@page import="model.Aluno"%>
<%@page import="dao.AlunoDAO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<% // não está sendo utilizado ainda %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Alunos - Academia</title>
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 100%; border-collapse: collapse; margin-top: 20px; }
            th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
            th { background-color: #007bff; color: white; }
            tr:nth-child(even) { background-color: #f2f2f2; }
            .btn-excluir { color: #d9534f; text-decoration: none; font-weight: bold; }
            .btn-editar { color: #5bc0de; text-decoration: none; font-weight: bold; }
            .container { max-width: 900px; margin: auto; }
        </style>
    </head>
    <body>
        <div class="container">
            <h1>Alunos Cadastrados</h1>
            <a href="index.html">[ + Cadastrar Novo Aluno ]</a>
 
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>CPF</th>
                        <th>Idade</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        // 1. Instancia o DAO
                        AlunoDAO dao = new AlunoDAO();
                        try {
                            // 2. Chama o método que você já criou no AlunoDAO.java
                            List<Aluno> lista = dao.consultarTodos();
                            
                            // 3. Percorre a lista e cria as linhas da tabela
                            for (Aluno a : lista) {
                    %>
                    <tr>
                        <td><%= a.getId() %></td>
                        <td><%= a.getNome() %></td>
                        <td><%= a.getCpf() %></td>
                        <td><%= a.getIdade() %></td>
                        <td>
                            <a href="editar.jsp?id=<%= a.getId() %>" class="btn-editar">Editar</a> | 
                            
                            <a href="ExcluirAluno?id=<%= a.getId() %>" 
                               class="btn-excluir" 
                               onclick="return confirm('Deseja realmente excluir este aluno?')">
                               Excluir
                            </a>
                        </td>
                    </tr>
                    <% 
                            }
                        } catch (Exception e) {
                            // Se o banco não estiver rodando (XAMPP desligado), o erro aparece aqui
                            out.print("<p style='color:red;'>Erro ao conectar ao banco: " + e.getMessage() + "</p>");
                        }
                    %>
                </tbody>
            </table>
        </div>
    </body>
</html>
 