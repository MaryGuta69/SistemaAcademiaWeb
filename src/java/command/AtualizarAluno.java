package command;

import dao.AlunoDAO;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Aluno;

public class AtualizarAluno implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws ServletException {

        String pagina;
        AlunoDAO adao = new AlunoDAO();
        int id = Integer.parseInt(request.getParameter("txtid"));
        String nome = request.getParameter("nome");
        String cpf = request.getParameter("cpf");
        int idade = Integer.parseInt(request.getParameter("idade"));

        Aluno a = Aluno.getBuilder()
                .comNome(nome)
                .comCpf(cpf)
                .comId(id)
                .comIdade(idade)
                .constroi();
        try {
            adao.atualizar(a);

            request.setAttribute("laluno", adao.consultarTodos());
            pagina = "WEB-INF/resultadoconsultartodos.jsp";
        } catch (Exception ex) {
            System.out.println("Erro ClassNotFound: " + ex.getMessage());
            pagina = "WEB-INF/erro.jsp";
        }

        return pagina;
    }
}
