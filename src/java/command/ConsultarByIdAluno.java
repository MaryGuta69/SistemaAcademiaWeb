/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import dao.AlunoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Aluno;

/**
 *
 * @author maryg
 */
public class ConsultarByIdAluno implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws ServletException {

        int id = Integer.parseInt(request.getParameter("txtid"));
        String pagina;

        try {
            AlunoDAO adao = new AlunoDAO();
            Aluno aluno = adao.consultarById(id);

            request.setAttribute("aluno", aluno);
            pagina = "WEB-INF/resultadoconsultarbyid.jsp";

        } catch (Exception ex) {
            System.out.println("Erro ClassNotFound: " + ex.getMessage());
            pagina = "WEB-INF/erro.jsp";
        }

        return pagina;
    }
}
