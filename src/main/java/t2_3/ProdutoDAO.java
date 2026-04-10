package t2_3;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO extends DAO {
    
    public ProdutoDAO() {
        super();
        conectar(); // Usa o conectar que corrigimos no DAO pai
    }

    public void finalizar() {
        close();
    }

    // Inserir (Create)
    public boolean insert(Produto produto) {
        boolean status = false;
        String sql = "INSERT INTO produto (descricao, preco) VALUES (?, ?)";

        try {
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setString(1, produto.getDescricao());
            st.setFloat(2, produto.getPreco());
            
            st.executeUpdate();
            st.close();
            status = true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
        return status;
    }
    
    // Buscar por ID (Read)
    public Produto get(int id) {
        Produto produto = null;
        try {
            Statement st = conexao.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            String sql = "SELECT * FROM produto WHERE id=" + id;
            ResultSet rs = st.executeQuery(sql);    
            if(rs.next()){            
                produto = new Produto();
                produto.setId(rs.getInt("id"));
                produto.setDescricao(rs.getString("descricao"));
                produto.setPreco(rs.getFloat("preco"));
            }
            st.close();
        } catch (Exception e) {
            System.err.println("Erro no get(id): " + e.getMessage());
        }
        return produto;
    }
    
    // Listar todos
    public List<Produto> get() {
        return get("");
    }
    
    public List<Produto> getOrderByID() {
        return get("id");        
    }
    
    public List<Produto> getOrderByDescricao() {
        return get("descricao");        
    }
    
    public List<Produto> getOrderByPreco() {
        return get("preco");        
    }
    
    private List<Produto> get(String orderBy) {
        List<Produto> lista = new ArrayList<Produto>();
        try {
            Statement st = conexao.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            String sql = "SELECT * FROM produto" + ((orderBy.trim().length() == 0) ? "" : (" ORDER BY " + orderBy));
            ResultSet rs = st.executeQuery(sql);               
            while(rs.next()) {                  
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setDescricao(rs.getString("descricao"));
                p.setPreco(rs.getFloat("preco"));
                lista.add(p);
            }
            st.close();
        } catch (Exception e) {
            System.err.println("Erro no get(orderBy): " + e.getMessage());
        }
        return lista;
    }
    
    // Atualizar (Update)
    public boolean update(Produto produto) {
        String sql = "UPDATE produto SET descricao = ?, preco = ? WHERE id = ?";
        try {
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setString(1, produto.getDescricao());
            st.setFloat(2, produto.getPreco());
            st.setInt(3, produto.getId());
            
            st.executeUpdate();
            st.close();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
            return false;
        }
    }

    // Excluir (Delete)
    public boolean delete(int id) {
        String sql = "DELETE FROM produto WHERE id = ?";
        try {
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, id);
            
            st.executeUpdate();
            st.close();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir: " + e.getMessage());
            return false;
        }
    }
}