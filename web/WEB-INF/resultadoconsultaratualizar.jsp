<%-- 
 Document : resultadocosultaratualizar
 --%>
 
<%@page import="model.Aluno"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
 
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Resultado Consultar By ID</title>
</head>
<body>
 
<h1>Atualizar Aluno</h1>
 
<%
Aluno a = (Aluno) request.getAttribute("aluno");
%>
 
<% if (a.getNome() != null) { %>
 
<form name="f1" action="/SistemaAcademiaWeb/ControleAluno" method="GET">
 
    ID..........:
    <%=a.getId()%>
    <input type="hidden" name="txtid" value="<%=a.getId()%>">
    <br>
 
    Nome........:
    <input type="text" name="txtnome" value="<%=a.getNome()%>">
    <br>
 
    CPF.........:
    <input type="text" name="txtcpf" value="<%=a.getCpf()%>">
    <br>
 
    Idade.......:
    <input type="text" name="txtidade" value="<%=a.getIdade()%>">
    <br>
 
    <input type="submit" name="op" value="EFETIVAR ATUALIZAÇÃO">
 
</form>
 
<% } else { %>
    <h2>Aluno não encontrado.</h2>
<% } %>
 
</body>
</html>
 
