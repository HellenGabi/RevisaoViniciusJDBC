package org.example.DAO;

import org.example.Conexao;
import org.example.MODEL.Maquinas;
import org.example.MODEL.Produto;
import org.example.MODEL.Setores;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public void inserirProduto(Produto produto){
        String query = "INSERT INTO Produto (nome, categoria)VALUES(?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public boolean buscarProduto(Produto produto){
        String query = "SELECT nome, categoria FROM Produto WHERE nome = ? AND categoria = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public List<Produto> listarProdutos() {
            List <Produto> produtos = new ArrayList<>();
            String query =  "SELECT id, nome, categoria FROM Produto";

            try(Connection conn = Conexao.conectar();
                PreparedStatement stmt = conn.prepareStatement(query)){
                ResultSet rs = stmt.executeQuery();

                if(rs.next()){
                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String categoria = rs.getString("categoria");
                    var Produto = new Produto(id, nome, categoria);
                    produtos.add(Produto);
                }
            }catch (SQLException e ){
                e.printStackTrace();
            }
            return produtos;
    }
}
