/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import strategy.AcessoStrategy;
import strategy.AcessoSimples;

/**
 *
 * @author maryg
 */
@WebServlet(name = "LoginController", urlPatterns = {"/Login"})
public class LoginController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
        String login = request.getParameter("login");
        String senha = request.getParameter("senha");
 
        // Validação simples (simulação)
        AcessoStrategy acesso =new
AcessoSimples();

if (acesso.autenticar(login, senha)) {
    response.sendRedirect("index.html");
}else{
    
    response.sendRedirect("https://wwww.sebrae.com.br");
 
            // Login válido → entra no sistema
            request.getRequestDispatcher("telaAluno.jsp").forward(request, response);
 
        
 
            // Login inválido → redireciona para recurso externo
            response.sendRedirect("https://www.sebrae.com.br");
 
        }
    }
 
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
        // Se alguém acessar via GET, redireciona para o login
        response.sendRedirect("index.html");
    }
}
//Sebrae | Abra, Formalize e Faça seu Negócio Crescer
//O Sebrae é o parceiro do empreendedorismo e dos pequenos negócios. Conte com nossas orientações e capacitações para começar, crescer ou transformar sua empresa!
 