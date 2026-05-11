/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import command.AtualizarAluno;
import command.CadastrarAluno;
import command.ConsultarByIdAluno;
import command.ConsultarTodosAluno;
import command.DeletarAluno;
import command.ICommand;

/**
 *
 * @author maryg
 */
public class FabricaComando {
public static ICommand criarComando(String op) {
        if (op == null) return null;

    return switch (op) {
        case "CADASTRAR" -> new CadastrarAluno();
        case "DELETAR" -> new DeletarAluno();
        case "ATUALIZAR" -> new AtualizarAluno();
        case "CONSULTAR TODOS" -> new ConsultarTodosAluno();
        case "CONSULTAR BY ID" -> new ConsultarByIdAluno();
        default -> null;
    };
    }

    
}
