package command;
 
import dao.AlunoDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;
 
public class CadastrarAluno implements ICommand {
 
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws ServletException {
 
        String pagina;
 
        AlunoDAO dao = new AlunoDAO();
 
        String nome = request.getParameter("txtnome");
        String cpf = request.getParameter("txtcpf");
        int idade = Integer.parseInt(request.getParameter("txtidade"));
        String email = request.getParameter("txtemail");
        String telefone = request.getParameter("txttelefone");
        double peso = Double.parseDouble(request.getParameter("txtpeso"));
        double altura = Double.parseDouble(request.getParameter("txtaltura"));
        String objetivo = request.getParameter("txtobjetivo");
        String matricula = request.getParameter("txtmatricula");
        String plano = request.getParameter("txtplano");
        
        Aluno aluno = Aluno.getBuilder()
                .comNome(nome)
                .comCpf(cpf)
                .comIdade(idade)
                .comEmail(email)
                .comTelefone(telefone)
                .comPeso(peso)
                .comAltura(altura)
                .comObjetivo(objetivo)
                .comMatricula(matricula)
                .comPlano(plano)
                .constroi();
 
        try {
            dao.cadastrar(aluno);
            System.out.println("Cadastrado com sucesso!!");
 
            request.setAttribute("laluno", dao.consultarTodos());
            pagina = "WEB-INF/resultadoconsultartodos.jsp";
        } catch (Exception ex) {
            System.out.println("Erro: " + ex.getMessage());
 
            request.setAttribute("message", "Erro ao cadastrar aluno");
            pagina = "WEB-INF/erro.jsp";
        }
 
        return pagina;
    }
}
 