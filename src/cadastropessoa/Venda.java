package cadastropessoa;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Venda {
    private int id;
    private Date dataVenda;
    private PessoaFisica cliente;
    private List<ItemVenda> itens = new ArrayList<>();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Date getDataVenda() { return dataVenda; }
    public void setDataVenda(Date dataVenda) { this.dataVenda = dataVenda; }
    public PessoaFisica getCliente() { return cliente; }
    public void setCliente(PessoaFisica cliente) { this.cliente = cliente; }
    public List<ItemVenda> getItens() { return itens; }
    public void setItens(List<ItemVenda> itens) { this.itens = itens; }
    public double getTotal() { return itens.stream().mapToDouble(ItemVenda::getSubtotal).sum(); }
}
