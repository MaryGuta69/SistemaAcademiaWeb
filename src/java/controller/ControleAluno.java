package controller;

import command.CadastrarAluno;
import command.DeletarAluno;
import command.AtualizarAluno;
import command.ConsultarByIdAluno;
import command.ConsultarTodosAluno;
import command.ICommand;
import factory.FabricaComando;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/ControleAluno")
public class ControleAluno extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");
        ICommand comando = null;
        String pagina = null;

        try {

            comando = FabricaComando.criarComando(op);
            if (comando != null) {
                pagina = comando.executar(request, response);
                request.getRequestDispatcher(pagina).forward(request, response);

            } else {
                response.sendRedirect("index.html");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", e.getMessage());
            request.getRequestDispatcher("/erro.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
