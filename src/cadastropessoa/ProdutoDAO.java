package cadastropessoa;

import java.sql.*;
import java.util.*;

public class ProdutoDAO {
    public boolean inserir(Produto p) throws SQLException {
        String sql = "INSERT INTO produto(nome, preco, estoque, fornecedor_id) VALUES(?,?,?,?)";
        try (Connection c = Conexao.getConexao();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNome()); ps.setDouble(2, p.getPreco());
            ps.setInt(3, p.getEstoque()); ps.setInt(4, p.getFornecedor().getId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) p.setId(rs.getInt(1)); }
            return true;
        }
    }
    public boolean atualizar(Produto p) throws SQLException {
        String sql = "UPDATE produto SET nome=?, preco=?, estoque=?, fornecedor_id=? WHERE id=?";
        try (Connection c = Conexao.getConexao(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1,p.getNome()); ps.setDouble(2,p.getPreco()); ps.setInt(3,p.getEstoque());
            ps.setInt(4,p.getFornecedor().getId()); ps.setInt(5,p.getId());
            return ps.executeUpdate() > 0;
        }
    }
    public boolean excluir(int id) throws SQLException {
        try (Connection c=Conexao.getConexao(); PreparedStatement ps=c.prepareStatement("DELETE FROM produto WHERE id=?")) {
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }
    }
    public List<Produto> listar() throws SQLException {
        List<Produto> lista=new ArrayList<>();
        String sql="SELECT pr.id,pr.nome,pr.preco,pr.estoque,pr.fornecedor_id,p.nome AS fornecedor_nome,p.endereco,p.email,pj.cnpj,pj.nome_fantasia " +
                   "FROM produto pr JOIN pessoa_juridica pj ON pj.pessoa_id=pr.fornecedor_id " +
                   "JOIN pessoa p ON p.id=pj.pessoa_id ORDER BY pr.id";
        try(Connection c=Conexao.getConexao(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()) {
            while(rs.next()) {
                PessoaJuridica forn=new PessoaJuridica(rs.getString("fornecedor_nome"),rs.getString("endereco"),
                    rs.getString("email"),rs.getString("cnpj"),rs.getString("nome_fantasia"));
                forn.setId(rs.getInt("fornecedor_id"));
                Produto p=new Produto(rs.getString("nome"),rs.getDouble("preco"),rs.getInt("estoque"),forn);
                p.setId(rs.getInt("id")); lista.add(p);
            }
        }
        return lista;
    }
    public List<PessoaJuridica> listarFornecedores() throws SQLException {
        List<PessoaJuridica> lista=new ArrayList<>();
        String sql="SELECT p.id,p.nome,p.endereco,p.email,pj.cnpj,pj.nome_fantasia FROM pessoa p JOIN pessoa_juridica pj ON pj.pessoa_id=p.id ORDER BY p.nome";
        try(Connection c=Conexao.getConexao(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()) {
            while(rs.next()) {
                PessoaJuridica pj=new PessoaJuridica(rs.getString("nome"),rs.getString("endereco"),rs.getString("email"),rs.getString("cnpj"),rs.getString("nome_fantasia"));
                pj.setId(rs.getInt("id")); lista.add(pj);
            }
        }
        return lista;
    }
    public int consultarEstoque(int produtoId) throws SQLException {
        try(Connection c=Conexao.getConexao(); PreparedStatement ps=c.prepareStatement("SELECT estoque FROM produto WHERE id=?")) {
            ps.setInt(1,produtoId); try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return rs.getInt(1); }
        }
        return 0;
    }
}
