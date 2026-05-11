<%@page import="model.Aluno"%>
<%@page import="dao.AlunoDAO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Editar Aluno</title>
        <meta charset="UTF-8">
    </head>
    <body>
        <h2>Editar Cadastro de Aluno</h2>
        <%
            int id = Integer.parseInt(request.getParameter("txtid"));
            AlunoDAO dao = new AlunoDAO();
            Aluno a = dao.consultarById(id);
        %>
        <form action="ControleAluno" method="GET">
            <input type="hidden" name="txtid" value="<%= a.getId() %>">
            <input type="hidden" name="op" value="ATUALIZAR">
            
            Nome: <input type="text" name="nome" value="<%= a.getNome() %>"><br><br>
            CPF: <input type="text" name="cpf" value="<%= a.getCpf() %>"><br><br>
            Idade: <input type="number" name="idade" value="<%= a.getIdade() %>"><br><br>
            
            <button type="submit">Salvar Alterações</button>
            <button href="controle_aluno?op=CONSULTAR TODOS">Cancelar</button>
        </form>
    </body>
</html>
 