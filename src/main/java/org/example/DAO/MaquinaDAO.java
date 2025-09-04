package org.example.DAO;

import org.example.Conexao;
import org.example.MODEL.Maquinas;
import org.example.MODEL.Setores;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MaquinaDAO {


    public void inserirMaquina(Maquinas maquina) {
        String query = "INSERT INTO Maquina (nome,idSetor, status)VALUES(?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, maquina.getNome());
            stmt.setInt(2,maquina.getIdSetor());
            stmt.setString(3, maquina.getStatus());
            stmt.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean buscarMaquina(Maquinas maquinas) {
        String query = "SELECT nome, idSetor FROM Maquina WHERE nome = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, maquinas.getNome());

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    public List<Maquinas> listarMaquinasOperacionais() {
        List<Maquinas> maquinas = new ArrayList<>();
        String query = "SELECT id, nome, idSetor, status FROM Maquina WHERE status = 'OPERACIONAL'";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();


            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                int idSetor = rs.getInt("idSetor");
                String status = rs.getString("status");

                var maquina = new Maquinas(id, nome, idSetor, status);
                maquinas.add(maquina);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maquinas;
    }


    public void atualizarStatus(int id, String status) {
        String query = "UPDATE Maquina SET status = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();

            System.out.println("Status da maquina atualizado para:" + status);
        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
}
