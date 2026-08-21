package br.com.fiap.main;

import br.com.fiap.bean.DragonBallSuper;

import javax.swing.*;

public class UsaDBSuper {
    static void main() {
        String nome, path;
        int KI, Tecnicas, Velocidade, Transformacoes, pessoa;
        DragonBallSuper dbs = new DragonBallSuper();
        do {

        } while (JOptionPane.showConfirmDialog(null, "Deseja Continuar?",
                "Atencao", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0);
        JOptionPane.showMessageDialog(null, "Fim de Programa");
    }
}