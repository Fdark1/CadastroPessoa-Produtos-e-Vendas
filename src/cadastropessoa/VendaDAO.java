package cadastropessoa;

import java.sql.*;
import java.util.*;

public class VendaDAO {
    public List<PessoaFisica> listarClientes() throws SQLException {
        List<PessoaFisica> lista=new ArrayList<>();
        String sql="SELECT p.id,p.nome,p.endereco,p.email,pf.cpf FROM pessoa p JOIN pessoa_fisica pf ON pf.pessoa_id=p.id ORDER BY p.nome";
        try(Connection c=Conexao.getConexao(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()) {
            while(rs.next()) {
                PessoaFisica pf=new PessoaFisica(rs.getString("nome"),rs.getString("endereco"),rs.getString("email"),rs.getString("cpf"));
                pf.setId(rs.getInt("id")); lista.add(pf);
            }
        }
        return lista;
    }
    public void finalizar(Venda venda) throws SQLException {
        if(venda.getCliente()==null || venda.getItens()==null || venda.getItens().isEmpty())
            throw new SQLException("Selecione um cliente e adicione pelo menos um item.");
        String sqlVenda="INSERT INTO venda(cliente_id) VALUES(?)";
        String sqlItem="INSERT INTO item_venda(venda_id,produto_id,quantidade,valor_unitario) VALUES(?,?,?,?)";
        String sqlEstoque="UPDATE produto SET estoque=estoque-? WHERE id=? AND estoque>=?";
        try(Connection c=Conexao.getConexao()) {
            c.setAutoCommit(false);
            try(PreparedStatement pv=c.prepareStatement(sqlVenda,Statement.RETURN_GENERATED_KEYS);
                PreparedStatement pi=c.prepareStatement(sqlItem);
                PreparedStatement pe=c.prepareStatement(sqlEstoque)) {
                pv.setInt(1,venda.getCliente().getId()); pv.executeUpdate();
                int vendaId;
                try(ResultSet keys=pv.getGeneratedKeys()) {
                    if(!keys.next()) throw new SQLException("Não foi possível obter o código da venda.");
                    vendaId=keys.getInt(1);
                }
                for(ItemVenda item:venda.getItens()) {
                    int qtd=item.getQuantidade();
                    pe.setInt(1,qtd); pe.setInt(2,item.getProduto().getId()); pe.setInt(3,qtd);
                    if(pe.executeUpdate()==0) throw new SQLException("Estoque insuficiente para o produto: "+item.getProduto().getNome()+". A venda foi cancelada.");
                    pi.setInt(1,vendaId); pi.setInt(2,item.getProduto().getId()); pi.setInt(3,qtd); pi.setDouble(4,item.getValorUnitario());
                    pi.executeUpdate();
                }
                c.commit(); venda.setId(vendaId);
            } catch(SQLException ex) {
                try { c.rollback(); } catch(SQLException rollback) { ex.addSuppressed(rollback); }
                throw ex;
            } finally {
                try { c.setAutoCommit(true); } catch(SQLException ignored) {}
            }
        }
    }
}
