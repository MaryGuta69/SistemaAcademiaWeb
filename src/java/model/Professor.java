/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * * @author maryg
 */
public class Professor extends Pessoa {

    private String especialidade;
    private double salario;
    private String crf;
    private String plano;

    public Professor() {
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public String getCrf() {
        return crf;
    }
    
    public String getPlano() {
        return plano;
    }

    public static ProfessorBuilder getBuilder() {
        return new ProfessorBuilder();
    }

    public static class ProfessorBuilder {

        private final Professor professor = new Professor();

        public ProfessorBuilder comId(int id) {
            professor.id = id;
            return this;
        }

        public ProfessorBuilder comNome(String nome) {
            professor.nome = nome;
            return this;
        }

        public ProfessorBuilder comTelefone(String telefone) {
            professor.telefone = telefone;
            return this;
        }

        public ProfessorBuilder comEmail(String email) {
            professor.email = email;
            return this;
        }

        public ProfessorBuilder comIdade(int idade) {
            professor.idade = idade;
            return this;
        }

        public ProfessorBuilder comPeso(double peso) {
            professor.peso = peso;
            return this;
        }

        public ProfessorBuilder comAltura(int altura) {
            professor.altura = altura;
            return this;

        }

        public Professor.ProfessorBuilder comCrf(String crf) {
            professor.crf = crf;
            return this;
        }

        public Professor.ProfessorBuilder comPlano(String plano) {
            professor.plano = plano;
            return this;
        }

        public Professor.ProfessorBuilder comEspecialidade(String especialidade) {
            professor.especialidade = especialidade;
            return this;
        }

        public Professor.ProfessorBuilder comSalario(double salario) {
            professor.salario = salario;
            return this;
        }

        public Professor constroi() {
            return professor;
        }
    }
}
