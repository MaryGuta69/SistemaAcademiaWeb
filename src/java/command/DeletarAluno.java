package command;

import dao.AlunoDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;

public class DeletarAluno implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws ServletException {

        String pagina;
        AlunoDAO dao = new AlunoDAO();

        int id = Integer.parseInt(request.getParameter("txtid"));

        try {
            dao.excluir(id);

            List<Aluno> laluno = dao.consultarTodos();
            request.setAttribute("laluno", laluno);

            pagina = "WEB-INF/resultadoconsultartodos.jsp";

        } catch (Exception ex) {
            System.out.println("Erro: " + ex.getMessage());
            String msg = "Deletar";
            request.setAttribute("message", msg);
            pagina = "WEB-INF/erro.jsp";
        }

        return pagina;
    }
}
