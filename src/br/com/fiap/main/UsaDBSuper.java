package br.com.fiap.main;

import br.com.fiap.bean.DragonBallSuper;

import javax.swing.*;
import java.io.IOException;

public class UsaDBSuper {
    static void main() {
        String nome, path;
        int KI, Tecnicas, Velocidade, Transformacoes,opcao;
        do {
            try {
                opcao = Integer.parseInt(JOptionPane.showInputDialog("Escolha\n1.Cadastrar\n2.Consultar"));
                path = JOptionPane.showInputDialog("Digite o caminho completo da pasta");
                DragonBallSuper dbs = new DragonBallSuper();
                switch (opcao) {
                    case 1:
                        break;
                    case 2:
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Tem essa opcao ai nao apelão");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        } while (JOptionPane.showConfirmDialog(null, "Deseja Continuar?",
                "Atencao", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0);
        JOptionPane.showMessageDialog(null, "Fim de Programa");
    }
}