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
    <title>Resultado Consultar Todos</title>
</head>
<body>
 
<h1>Todos os Alunos</h1>
 
<%
List<Aluno> laluno = (List<Aluno>) request.getAttribute("laluno");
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
 
<% for (Aluno a : laluno) { %>
    <tr> 
        <td><%=a.getId()%></td>
        <td><%=a.getNome()%></td>
        <td><%=a.getCpf()%></td>
        <td><%=a.getIdade()%></td>
 
        <td align="center">
            <a href="ControleAluno?op=DELETAR&txtid=<%=a.getId()%>">
                <img src="images/lixeira01.png" width="25" height="25">
            </a>
        </td>
 
        <td align="center">
            <a href="editar.jsp?op=ATUALIZAR&txtid=<%=a.getId()%>">
                <img src="images/editar01.png" width="25" height="25">
            </a>
        </td>
    </tr>
<% } %>
 
</table>
 
</body>
</html>
 
