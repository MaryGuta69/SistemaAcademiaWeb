/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author maryg
 */
public class Aluno extends Pessoa {

    protected String objetivo;
    protected String matricula;
    protected String plano;

    public Aluno() {
    }

    public String getObjetivo() {
        return objetivo;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getPlano() {
        return plano;
    }

    public static AlunoBuilder getBuilder() {
        return new AlunoBuilder();
    }

    public static class AlunoBuilder {

        private final Aluno aluno = new Aluno();

        public AlunoBuilder comId(int id) {
            aluno.id = id;
            return this;
        }

        public AlunoBuilder comNome(String nome) {
            aluno.nome = nome;
            return this;
        }
        
        public AlunoBuilder comCpf(String cpf) {
            aluno.cpf = cpf;
            return this;
        }

        public AlunoBuilder comTelefone(String telefone) {
            aluno.telefone = telefone;
            return this;
        }

        public AlunoBuilder comEmail(String email) {
            aluno.email = email;
            return this;
        }

        public AlunoBuilder comIdade(int idade) {
            aluno.idade = idade;
            return this;
        }

        public AlunoBuilder comPeso(double peso) {
            aluno.peso = peso;
            return this;
        }

        public AlunoBuilder comAltura(double altura) {
            aluno.altura = altura;
            return this;
        }

        public AlunoBuilder comObjetivo(String objetivo) {
            aluno.objetivo = objetivo;
            return this;
        }

        public AlunoBuilder comMatricula(String matricula) {
            aluno.matricula = matricula;
            return this;
        }

        public AlunoBuilder comPlano(String plano) {
            aluno.plano = plano;
            return this;
        }

        public Aluno constroi() {
            return aluno;
        }
    }
}
