package org.example.DAO;

import org.example.Conexao;
import org.example.MODEL.Setores;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SetoresDAO {

    public void inserirSetores (Setores setores){
        String query = "INSERT INTO Setor (nome)VALUES(?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1,setores.getNome());
            stmt.executeUpdate();

        }catch (SQLException e ){
            e.printStackTrace();
        }
    }

    public boolean buscarSetores(Setores setores) {

        String query = "SELECT nome FROM Setor WHERE nome = ? ";

        try (Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
        stmt.setString(1, setores.getNome());
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }catch (SQLException e ){
            e.printStackTrace();
        }
        return false;
    }


    public List<Setores> listarSetores() {
        List <Setores> setores = new ArrayList<>();
        String query =  "SELECT id,  nome FROM Setor";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){


            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");

                var Setores = new Setores(id,nome);
                setores.add(Setores);
            }
        }catch (SQLException e ){
            e.printStackTrace();
        }
        return setores;
    }
}
