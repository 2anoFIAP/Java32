package br.com.fiap.main;

import br.com.fiap.bean.Pessoa;

import javax.swing.*;
import java.io.IOException;

public class MainPessoa {
    static void main() {
        String codigo, nome, email, path;
        Pessoa pessoa;
        int opcao;
        do {
            try {
                opcao = Integer.parseInt(JOptionPane.showInputDialog("Escolha\n1.Cadastrar\n2.Consultar"));
                path = JOptionPane.showInputDialog("Digite o caminho completo da pasta");
                pessoa = new Pessoa();
                switch (opcao) {
                    case 1:
                        codigo = JOptionPane.showInputDialog("Digite codigo");
                        nome = JOptionPane.showInputDialog("Digite nome");
                        email = JOptionPane.showInputDialog("Digite email");
                        pessoa.setCodigo(codigo);
                        pessoa.setNome(nome);
                        pessoa.setEmail(email);
                        JOptionPane.showMessageDialog(null, pessoa.gravar(path));
                        break;
                    case 2:
                        codigo = JOptionPane.showInputDialog("Digite codigo");
                        pessoa.setCodigo(codigo);
                        pessoa = pessoa.ler(path);
                        if (pessoa == null) {
                            JOptionPane.showMessageDialog(null, "Caminho e/ou codigo informado inexistente");
                        } else {
                            JOptionPane.showMessageDialog(null, "Exibindo dados"
                                    + "\nCaminho: " + path
                                    + "\nArquivo: " + pessoa.getCodigo() + ".txt"
                                    + "\nCOdigo: " + pessoa.getCodigo()
                                    + "\nNome: " + pessoa.getNome()
                                    + "\nE-mail: " + pessoa.getEmail()
                            );
                        }
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Escolha incorreta");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro de Conversao: " + e.getMessage());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Erro ao acessar arquivo: " + e.getMessage());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
            }
        } while (JOptionPane.showConfirmDialog(null, "Deseja Continuar?",
                "Atencao", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0);
        JOptionPane.showMessageDialog(null, "Fim de Programa");
    }
}
