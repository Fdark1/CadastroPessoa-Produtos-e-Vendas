/*
 * Clique em nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt para alterar esta licença
 * Clique em nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java para editar este modelo
 */
package cadastropessoa;

import javax.swing.JOptionPane;

/**
 *
 * @author Professor
 */
public class CadastroPessoa {

    /**
     * @param args argumentos da linha de comando
     */
    public static void main(String[] args) {
        // TODO lógica da aplicação
        //JOptionPane.showMessageDialog(null, "Oi!");
        Conexao.criarBaseDados(); //antes da tela, que já busca as pessoas no banco
        TelaPrincipal telaPrincipal = new TelaPrincipal();
        telaPrincipal.setSize(600,600);
        telaPrincipal.setVisible(true);
    }
    
}
