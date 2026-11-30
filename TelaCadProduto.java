package cadastropessoa;

import java.awt.*;
import java.sql.SQLException;
import java.util.*;
import javax.swing.*;

public class TelaCadProduto extends JInternalFrame {
    private final JTextField txtNome=new JTextField(22), txtPreco=new JTextField(10), txtEstoque=new JTextField(8);
    private final JComboBox<PessoaJuridica> cbFornecedor=new JComboBox<>();
    private final ProdutoDAO dao=new ProdutoDAO();
    private java.util.List<Produto> produtos=new ArrayList<>();
    private int pos=-1;

    public TelaCadProduto() {
        super("Cadastro de Produtos",true,true,true,true);
        setLayout(new BorderLayout(8,8));
        JPanel campos=new JPanel(new GridLayout(4,2,8,8));
        campos.setBorder(BorderFactory.createEmptyBorder(12,12,4,12));
        campos.add(new JLabel("Nome:")); campos.add(txtNome);
        campos.add(new JLabel("Preço:")); campos.add(txtPreco);
        campos.add(new JLabel("Estoque:")); campos.add(txtEstoque);
        campos.add(new JLabel("Fornecedor (Pessoa Jurídica):")); campos.add(cbFornecedor);
        add(campos,BorderLayout.CENTER);
        JPanel botoes=new JPanel(new FlowLayout());
        JButton gravar=new JButton("Gravar"), anterior=new JButton("◀"), proximo=new JButton("▶"),
                excluir=new JButton("Excluir"), listar=new JButton("Listar");
        botoes.add(gravar); botoes.add(anterior); botoes.add(proximo); botoes.add(excluir); botoes.add(listar);
        add(botoes,BorderLayout.SOUTH);
        gravar.addActionListener(e->gravar()); anterior.addActionListener(e->navegar(-1));
        proximo.addActionListener(e->navegar(1)); excluir.addActionListener(e->excluir()); listar.addActionListener(e->carregarProdutos());
        cbFornecedor.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof PessoaJuridica) setText(((PessoaJuridica)value).getNome());
                return this;
            }
        });
        carregarFornecedores(); carregarProdutos(); setSize(560,260);
    }
    private void carregarFornecedores() {
        try { cbFornecedor.removeAllItems(); for(PessoaJuridica p:dao.listarFornecedores()) cbFornecedor.addItem(p); }
        catch(Exception ex){ erro("Não foi possível carregar os fornecedores: "+ex.getMessage()); }
    }
    private void carregarProdutos() {
        try { produtos=dao.listar(); if(produtos.isEmpty()){pos=-1;limpar();JOptionPane.showMessageDialog(this,"Nenhum produto cadastrado.");}
            else {pos=0;mostrar(); JOptionPane.showMessageDialog(this,"Produtos carregados: "+produtos.size());}}
        catch(Exception ex){erro("Erro ao listar produtos: "+ex.getMessage());}
    }
    private void gravar() {
        try {
            String nome=txtNome.getText().trim();
            if(nome.isEmpty() || cbFornecedor.getSelectedItem()==null) throw new IllegalArgumentException("Informe o nome e selecione um fornecedor.");
            double preco=Double.parseDouble(txtPreco.getText().trim().replace(",","."));
            int estoque=Integer.parseInt(txtEstoque.getText().trim());
            if(preco<=0) throw new IllegalArgumentException("O preço deve ser maior que zero.");
            if(estoque<0) throw new IllegalArgumentException("O estoque não pode ser negativo.");
            Produto p=new Produto(nome,preco,estoque,(PessoaJuridica)cbFornecedor.getSelectedItem());
            if(pos>=0 && pos<produtos.size()){p.setId(produtos.get(pos).getId());dao.atualizar(p);JOptionPane.showMessageDialog(this,"Produto atualizado com sucesso.");}
            else {dao.inserir(p);JOptionPane.showMessageDialog(this,"Produto cadastrado com sucesso.");}
            produtos=dao.listar(); pos=-1; limpar();
        } catch(NumberFormatException ex){erro("Preço e estoque devem ser números válidos.");}
          catch(Exception ex){erro("Não foi possível gravar: "+ex.getMessage());}
    }
    private void excluir() {
        if(pos<0 || pos>=produtos.size()){erro("Selecione um produto para excluir.");return;}
        if(JOptionPane.showConfirmDialog(this,"Deseja excluir o produto selecionado?","Confirmar",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        try { dao.excluir(produtos.get(pos).getId()); produtos=dao.listar(); pos=-1; limpar(); JOptionPane.showMessageDialog(this,"Produto excluído.");}
        catch(Exception ex){erro("Não foi possível excluir. Se o produto já foi vendido, ele não pode ser removido.\n"+ex.getMessage());}
    }
    private void navegar(int delta) {
        try { if(produtos.isEmpty()) produtos=dao.listar(); if(produtos.isEmpty()){erro("Não há produtos cadastrados.");return;}
            pos=Math.max(0,Math.min(produtos.size()-1,pos<0?0:pos+delta)); mostrar(); }
        catch(Exception ex){erro(ex.getMessage());}
    }
    private void mostrar() {
        Produto p=produtos.get(pos); txtNome.setText(p.getNome()); txtPreco.setText(String.valueOf(p.getPreco()));
        txtEstoque.setText(String.valueOf(p.getEstoque())); cbFornecedor.setSelectedItem(null);
        for(int i=0;i<cbFornecedor.getItemCount();i++) if(cbFornecedor.getItemAt(i).getId()==p.getFornecedor().getId()){cbFornecedor.setSelectedIndex(i);break;}
        setTitle("Cadastro de Produtos - "+p.getNome()+" | Fornecedor: "+p.getFornecedor().getNome());
    }
    private void limpar(){txtNome.setText("");txtPreco.setText("");txtEstoque.setText("");cbFornecedor.setSelectedIndex(cbFornecedor.getItemCount()>0?0:-1);setTitle("Cadastro de Produtos");}
    private void erro(String msg){JOptionPane.showMessageDialog(this,msg,"Atenção",JOptionPane.WARNING_MESSAGE);}
}
