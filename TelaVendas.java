package cadastropessoa;

import java.awt.*;
import java.sql.SQLException;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TelaVendas extends JInternalFrame {
    private final JComboBox<PessoaFisica> cbCliente=new JComboBox<>();
    private final JComboBox<Produto> cbProduto=new JComboBox<>();
    private final JTextField txtQuantidade=new JTextField("1",6), txtValor=new JTextField(9);
    private final JLabel lblTotal=new JLabel("Total: R$ 0,00");
    private final DefaultTableModel modelo=new DefaultTableModel(new Object[]{"Produto","Quantidade","Valor unitário","Subtotal"},0) {
        @Override public boolean isCellEditable(int r,int c){return false;}
    };
    private final JTable tabela=new JTable(modelo);
    private final java.util.List<ItemVenda> itens=new ArrayList<>();
    private final ProdutoDAO produtoDAO=new ProdutoDAO();
    private final VendaDAO vendaDAO=new VendaDAO();
    private java.util.List<Produto> produtos=new ArrayList<>();

    public TelaVendas() {
        super("Vendas",true,true,true,true);
        setLayout(new BorderLayout(8,8));
        JPanel topo=new JPanel(new GridLayout(3,4,8,8)); topo.setBorder(BorderFactory.createEmptyBorder(10,10,4,10));
        topo.add(new JLabel("Cliente (Pessoa Física):")); topo.add(cbCliente); topo.add(new JLabel("Produto:")); topo.add(cbProduto);
        topo.add(new JLabel("Quantidade:")); topo.add(txtQuantidade); topo.add(new JLabel("Valor unitário:")); topo.add(txtValor);
        JButton adicionar=new JButton("Adicionar item"); topo.add(adicionar); topo.add(new JLabel()); topo.add(new JLabel()); topo.add(new JLabel());
        add(topo,BorderLayout.NORTH); add(new JScrollPane(tabela),BorderLayout.CENTER);
        JPanel rodape=new JPanel(new BorderLayout());
        JPanel acoes=new JPanel(new FlowLayout(FlowLayout.LEFT)); JButton remover=new JButton("Remover item"), finalizar=new JButton("Finalizar venda");
        acoes.add(remover); acoes.add(finalizar); rodape.add(acoes,BorderLayout.WEST);
        lblTotal.setBorder(BorderFactory.createEmptyBorder(0,12,0,12)); rodape.add(lblTotal,BorderLayout.EAST); add(rodape,BorderLayout.SOUTH);
        cbCliente.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof PessoaFisica) setText(((PessoaFisica)value).getNome());
                return this;
            }
        });
        cbProduto.addActionListener(e->atualizarPreco()); adicionar.addActionListener(e->adicionarItem());
        remover.addActionListener(e->removerItem()); finalizar.addActionListener(e->finalizar());
        carregarCombos(); setSize(760,430);
    }
    private void carregarCombos() {
        try {
            for(PessoaFisica p:vendaDAO.listarClientes()) cbCliente.addItem(p);
            produtos=produtoDAO.listar(); for(Produto p:produtos) cbProduto.addItem(p); atualizarPreco();
        } catch(Exception ex){erro("Não foi possível carregar clientes e produtos: "+ex.getMessage());}
    }
    private void atualizarPreco(){Produto p=(Produto)cbProduto.getSelectedItem();txtValor.setText(p==null?"":String.valueOf(p.getPreco()));}
    private int quantidadeJaAdicionada(int id){int total=0;for(ItemVenda i:itens)if(i.getProduto().getId()==id)total+=i.getQuantidade();return total;}
    private void adicionarItem() {
        try {
            Produto p=(Produto)cbProduto.getSelectedItem();
            if(p==null)throw new IllegalArgumentException("Cadastre ou selecione um produto.");
            int qtd=Integer.parseInt(txtQuantidade.getText().trim());
            double valor=Double.parseDouble(txtValor.getText().trim().replace(",","."));
            if(qtd<=0)throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
            if(valor<=0)throw new IllegalArgumentException("O valor unitário deve ser maior que zero.");
            int estoque=produtoDAO.consultarEstoque(p.getId());
            if(qtd+quantidadeJaAdicionada(p.getId())>estoque)throw new IllegalArgumentException("Estoque insuficiente. Disponível: "+estoque+"; já adicionado: "+quantidadeJaAdicionada(p.getId())+".");
            ItemVenda item=new ItemVenda(p,qtd,valor);itens.add(item);
            modelo.addRow(new Object[]{p.getNome(),qtd,String.format("R$ %.2f",valor),String.format("R$ %.2f",item.getSubtotal())});
            atualizarTotal();
        }catch(NumberFormatException ex){erro("Informe quantidade e valor válidos.");}
         catch(Exception ex){erro(ex.getMessage());}
    }
    private void removerItem(){int linha=tabela.getSelectedRow();if(linha<0){erro("Selecione um item na tabela.");return;}itens.remove(linha);modelo.removeRow(linha);atualizarTotal();}
    private void atualizarTotal(){lblTotal.setText(String.format("Total: R$ %.2f",itens.stream().mapToDouble(ItemVenda::getSubtotal).sum()));}
    private void finalizar() {
        try {
            PessoaFisica cliente=(PessoaFisica)cbCliente.getSelectedItem();
            if(cliente==null)throw new IllegalArgumentException("Selecione um cliente.");
            Venda venda=new Venda();venda.setCliente(cliente);venda.setItens(new ArrayList<>(itens));
            vendaDAO.finalizar(venda);
            JOptionPane.showMessageDialog(this,String.format("Venda #%d finalizada com sucesso! Total: R$ %.2f",venda.getId(),venda.getTotal()));
            itens.clear();modelo.setRowCount(0);atualizarTotal(); produtos=produtoDAO.listar();
            cbProduto.removeAllItems();for(Produto p:produtos)cbProduto.addItem(p);atualizarPreco();
        }catch(Exception ex){erro("Não foi possível finalizar a venda: "+ex.getMessage());}
    }
    private void erro(String msg){JOptionPane.showMessageDialog(this,msg,"Atenção",JOptionPane.WARNING_MESSAGE);}
}
