 
package command;
 
import dao.AlunoDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;
 
public class ConsultarTodosAluno implements ICommand {
 
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws ServletException {
 
        String pagina;
 
        try {
            AlunoDAO adao = new AlunoDAO();
            List<Aluno> laluno = adao.consultarTodos();
 
            request.setAttribute("laluno", laluno);
            pagina = "WEB-INF/resultadoconsultartodos.jsp";
 
        } catch (Exception ex) {
            System.out.println("Erro ClassNotFound: " + ex.getMessage());
            pagina = "WEB-INF/erro.jsp";
        }
 
        return pagina;
    }
}
 