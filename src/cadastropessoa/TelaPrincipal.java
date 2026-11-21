/*
 * Clique em nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt para alterar esta licença
 * Clique em nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java para editar este modelo
 */
package cadastropessoa;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Professor
 */
public class TelaPrincipal extends javax.swing.JFrame {
    
    //banco de dados
    private List<Pessoa> listaPessoa = new ArrayList<>();
    
    /**
     * Cria o novo formulário TelaPrincipal
     */
    public TelaPrincipal() {
        initComponents();
        atualizarBaseDados();
        
        /*
        if(Conexao.getConexao() != null){
            PessoaDAO pessoaDAO = new PessoaDAO();
            listaPessoa = pessoaDAO.listar();
        }*/
            //System.out.println("Conectou!");
        
    }

    /**
     * Este método é chamado pelo construtor para inicializar o formulário.
     * ATENÇÃO: NÃO modifique este código. O conteúdo deste método é sempre
     * regenerado pelo Editor de Formulários.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Código Gerado">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem5 = new javax.swing.JMenuItem();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem4 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        jMenuItem6 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();

        jMenuItem5.setText("jMenuItem5");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Cadastro de Pessoas");

        jDesktopPane1.setPreferredSize(new java.awt.Dimension(600, 600));

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );

        jMenu1.setText("Arquivo");

        jMenuItem1.setText("Pessoa física");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem1);

        jMenuItem4.setText("Pessoa jurídica");
        jMenuItem4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem4ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem4);

        jMenuItem2.setText("Endereços");
        jMenu1.add(jMenuItem2);
        jMenu1.add(jSeparator1);

        jMenuItem3.setText("Sair");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem3);

        jMenuBar1.add(jMenu1);

        jMenu3.setText("Listar");

        jMenuItem6.setText("Listar pessoa");
        jMenuItem6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem6ActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItem6);

        jMenuBar1.add(jMenu3);

        javax.swing.JMenu menuNegocio = new javax.swing.JMenu("Comercial");
        javax.swing.JMenuItem itemProdutos = new javax.swing.JMenuItem("Cadastro de produtos");
        javax.swing.JMenuItem itemVendas = new javax.swing.JMenuItem("Vendas");
        itemProdutos.addActionListener(evt -> {
            TelaCadProduto tela = new TelaCadProduto();
            jDesktopPane1.add(tela);
            tela.setVisible(true);
        });
        itemVendas.addActionListener(evt -> {
            TelaVendas tela = new TelaVendas();
            jDesktopPane1.add(tela);
            tela.setVisible(true);
        });
        menuNegocio.add(itemProdutos);
        menuNegocio.add(itemVendas);
        jMenuBar1.add(menuNegocio);

        jMenu2.setText("Sair");
        jMenu2.setToolTipText("Opção de sair da aplicação");
        jMenu2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu2ActionPerformed(evt);
            }
        });
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jDesktopPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jDesktopPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 12, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        // TODO adicione aqui o código de tratamento do evento:
        TelaCadPessoaFisica telaCadPessoa = new TelaCadPessoaFisica(this);
        jDesktopPane1.add(telaCadPessoa);
        telaCadPessoa.setVisible(true);
        atualizarBaseDados();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        // TODO adicione aqui o código de tratamento do evento:
        System.exit(0);
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenu2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu2ActionPerformed
        // TODO adicione aqui o código de tratamento do evento:
        System.exit(0);
    }//GEN-LAST:event_jMenu2ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
        // TODO adicione aqui o código de tratamento do evento:
        TelaCadPessoaJuridica telaCadPessoa = new TelaCadPessoaJuridica(this);
        jDesktopPane1.add(telaCadPessoa);
        telaCadPessoa.setVisible(true);
        atualizarBaseDados();
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem6ActionPerformed
        atualizarBaseDados();
        List<Pessoa> lstPessoa = getListaPessoa();
        String texto = "";
        for(Pessoa p : lstPessoa){
            //+= ==> texto = texto + concatenar            
            texto += p.toString() + "\n --------- \n";
        }
        JOptionPane.showMessageDialog(null, texto);        
    }//GEN-LAST:event_jMenuItem6ActionPerformed

    /**
     * @param args argumentos da linha de comando
     */
    public static void main(String args[]) {
        /* Define o visual (look and feel) Nimbus */
        //<editor-fold defaultstate="collapsed" desc=" Código de configuração do visual (opcional) ">
        /* Se o Nimbus (introduzido no Java SE 6) não estiver disponível, mantém o visual padrão.
         * Para mais detalhes, veja http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Cria e exibe o formulário */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaPrincipal().setVisible(true);
            }
        });
    }

    // Declaração de variáveis - não modificar//GEN-BEGIN:variables
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JMenuItem jMenuItem6;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    // Fim da declaração de variáveis//GEN-END:variables

    public List<Pessoa> getListaPessoa() {
        return listaPessoa;
    }

    public void setListaPessoa(List<Pessoa> listaPessoa) {
        this.listaPessoa = listaPessoa;
    }
    
    public void adicionarPessoaLista(Pessoa pessoa){
        //adicionar na lista
        //this.listaPessoa.add(pessoa);
        if(Conexao.getConexao() != null){
            PessoaDAO pessoaDAO = new PessoaDAO();            
            pessoaDAO.inserir(pessoa);
        }
        atualizarBaseDados();
    }

    public void atualizarPessoaLista(Pessoa pessoa, int posicao) {
        //atualizar o objeto na posição X dentro do array
        //this.listaPessoa.set(posicao, pessoa);
        if(Conexao.getConexao() != null){
            PessoaDAO pessoaDAO = new PessoaDAO();
            //a tela cria um objeto novo (id = 0), então pego o id da pessoa que está na posição
            pessoa.setId(getListaPessoa().get(posicao).getId());
            pessoaDAO.atualizar(pessoa);
        }
        atualizarBaseDados();
    }

    public void removerPessoaLista(int posicao) {
        //remover o objeto na posição X dentro do array
        //this.listaPessoa.remove(posicao);
        if(Conexao.getConexao() != null){
            PessoaDAO pessoaDAO = new PessoaDAO();
            Pessoa pessoa = getListaPessoa().get(posicao);
            pessoaDAO.excluir(pessoa);
        }
        atualizarBaseDados();
    }
    
    public void atualizarBaseDados(){
        listaPessoa = new ArrayList<>(); //zero a lista e atualizo no banco de dados
        if(Conexao.getConexao() != null){
            PessoaDAO pessoaDAO = new PessoaDAO();            
            listaPessoa = pessoaDAO.listar();
        }
    }
    
}
