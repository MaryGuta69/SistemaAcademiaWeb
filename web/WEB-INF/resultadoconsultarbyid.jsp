<%-- 
 Document : resultadoconsultartodos
--%>

<%@page import="java.util.List"%>
<%@page import="model.Aluno"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Resultado Consultar ById</title>
    </head>
    <body>

        <h1>Resultado Consultar By Id</h1>

        <%
            Aluno aluno = (Aluno) request.getAttribute("aluno");
        %>
       

        <table border="1">
            <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>CPF</th>
                <th>Idade</th>
                <th>Remover</th>
                <th>Editar</th>
            </tr>

            <% if (aluno != null) {%>
            <tr> 
                <td><%=aluno.getId()%></td>
                <td><%=aluno.getNome()%></td>
                <td><%=aluno.getCpf()%></td>
                <td><%=aluno.getIdade()%></td>

                <td align="center">
                    <a href="ControleAluno?op=DELETAR&txtid=<%=aluno.getId()%>">
                        <img src="images/lixeira01.png" width="25" height="25">
                    </a>
                </td>

                <td align="center">
                    <a href="editar.jsp?op=ATUALIZAR&txtid=<%=aluno.getId()%>">
                        <img src="images/editar01.png" width="25" height="25">
                    </a>
                </td>
            </tr>
            <% }%>

        </table>

    </body>
</html>

