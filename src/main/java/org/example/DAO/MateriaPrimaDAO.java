package org.example.DAO;

import org.example.Conexao;
import org.example.MODEL.MateriaPrima;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MateriaPrimaDAO {

    public  void inserirMateriaPrima(MateriaPrima materiaPrima){
        String query = "INSERT INTO MateriaPrima (nome, estoque)VALUES(?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, materiaPrima.getNome());
            stmt.setDouble(2, materiaPrima.getEstoque());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public boolean buscarMateriaPrima(MateriaPrima materiaPrima){
        String query  = "SELECT nome  FROM MateriaPrima WHERE nome = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, materiaPrima.getNome());
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
            System.out.println("Máteria-prima cadastrada com sucesso! ");
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
