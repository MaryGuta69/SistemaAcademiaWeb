/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

/**
 *
 * @author maryg
 */
public class AcessoSimples implements AcessoStrategy {

    @Override

    public boolean autenticar(String login, String senha) {
        return "aluno".equals(login) && "123".equals(senha);

    }

}
