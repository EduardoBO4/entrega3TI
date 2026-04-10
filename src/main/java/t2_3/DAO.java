package t2_3;

import java.sql.*;

public class DAO {
    protected Connection conexao;

    public DAO() {
        conexao = null;
    }

    // 1. MÉTODO CONECTAR (Você precisa dele para a senha 123 funcionar!)
    public boolean conectar() {
        String driverName = "org.postgresql.Driver";
        String url = "jdbc:postgresql://localhost:5432/teste"; 
        String username = "postgres"; 
        String password = "123"; 
        boolean status = false;

        try {
            Class.forName(driverName);
            conexao = DriverManager.getConnection(url, username, password);
            status = (conexao != null);
            System.out.println("Conexão efetuada com o PostgreSQL!");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC não encontrado!");
        } catch (SQLException e) {
            System.err.println("Erro ao conectar: " + e.getMessage());
        }
        return status;
    }

    // 2. MÉTODO INSERIR (Com o AutoCommit para garantir que salve)
    public boolean inserirProduto(Produto produto) {
        boolean status = false;
        try {
            conexao.setAutoCommit(true); 
            String sql = "INSERT INTO produto (descricao, preco) VALUES (?, ?);";
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setString(1, produto.getDescricao());
            st.setFloat(2, produto.getPreco());
            
            st.executeUpdate();
            st.close();
            status = true;
            System.out.println("Dado gravado no banco com sucesso!");
        } catch (SQLException u) {
            System.err.println("Erro ao inserir: " + u.getMessage());
            throw new RuntimeException(u);
        }
        return status;
    }

    // 3. MÉTODO FECHAR
    public boolean close() {
        boolean status = false;
        try {
            conexao.close();
            status = true;
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return status;
    }
}