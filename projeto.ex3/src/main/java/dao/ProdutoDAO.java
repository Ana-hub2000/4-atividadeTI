package dao;

import model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO extends DAO {

    public ProdutoDAO() {
        super();
        conectar();
    }

    public void finalize() {
        close();
    }

    public boolean insert(Produto produto) {
        boolean status = false;

        try {
            String sql = "INSERT INTO produto (descricao, preco, quantidade, datafabricacao, datavalidade) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setString(1, produto.getDescricao());
            st.setDouble(2, produto.getPreco());
            st.setInt(3, produto.getQuantidade());

            if (produto.getDataFabricacao() != null)
                st.setTimestamp(4, Timestamp.valueOf(produto.getDataFabricacao()));
            else
                st.setNull(4, Types.TIMESTAMP);

            if (produto.getDataValidade() != null)
                st.setDate(5, Date.valueOf(produto.getDataValidade()));
            else
                st.setNull(5, Types.DATE);

            st.executeUpdate();
            st.close();

            status = true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return status;
    }

    public Produto get(int id) {
        Produto produto = null;

        try {
            String sql = "SELECT * FROM produto WHERE id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, id);

            ResultSet rs = st.executeQuery();

            if (rs.next()) {

                Timestamp ts = rs.getTimestamp("datafabricacao");
                Date dv = rs.getDate("datavalidade");

                produto = new Produto(
                        rs.getInt("id"),
                        rs.getString("descricao"),
                        (float) rs.getDouble("preco"),
                        rs.getInt("quantidade"),
                        ts != null ? ts.toLocalDateTime() : null,
                        dv != null ? dv.toLocalDate() : null
                );
            }

            st.close();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return produto;
    }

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

        List<Produto> produtos = new ArrayList<>();

        try {
            String sql = "SELECT * FROM produto";

            if (orderBy != null && !orderBy.trim().isEmpty()) {
                sql += " ORDER BY " + orderBy;
            }

            Statement st = conexao.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Timestamp ts = rs.getTimestamp("datafabricacao");
                Date dv = rs.getDate("datavalidade");

                Produto p = new Produto(
                        rs.getInt("id"),
                        rs.getString("descricao"),
                        (float) rs.getDouble("preco"),
                        rs.getInt("quantidade"),
                        ts != null ? ts.toLocalDateTime() : null,
                        dv != null ? dv.toLocalDate() : null
                );

                produtos.add(p);
            }

            st.close();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return produtos;
    }

    public boolean update(Produto produto) {
        boolean status = false;

        try {
            String sql = "UPDATE produto SET descricao=?, preco=?, quantidade=?, datafabricacao=?, datavalidade=? WHERE id=?";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setString(1, produto.getDescricao());
            st.setDouble(2, produto.getPreco());
            st.setInt(3, produto.getQuantidade());

            if (produto.getDataFabricacao() != null)
                st.setTimestamp(4, Timestamp.valueOf(produto.getDataFabricacao()));
            else
                st.setNull(4, Types.TIMESTAMP);

            if (produto.getDataValidade() != null)
                st.setDate(5, Date.valueOf(produto.getDataValidade()));
            else
                st.setNull(5, Types.DATE);

            st.setInt(6, produto.getID());

            st.executeUpdate();
            st.close();

            status = true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return status;
    }

    public boolean delete(int id) {
        boolean status = false;

        try {
            String sql = "DELETE FROM produto WHERE id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, id);

            st.executeUpdate();
            st.close();

            status = true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return status;
    }
}