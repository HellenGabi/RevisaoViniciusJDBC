package org.example.DAO;

import org.example.Conexao;
import org.example.MODEL.OrdemProducao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CheckedInputStream;

public class OrdemProducaoDAO {

    public void inserirOrdemProducao(OrdemProducao ordemProducao) {
        String query = "INSERT INTO OrdemProducao (idProduto, idMaquina,quantidadeProduzir, dataSolicitacao, status) VALUES (?,?,?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, ordemProducao.getIdProduto());
            stmt.setInt(2, ordemProducao.getIdMaquina());
            stmt.setDouble(3, ordemProducao.getQuantidadeProduzir());
            stmt.setDate(4, Date.valueOf(LocalDate.now()));
            stmt.setString(5, ordemProducao.getStatus());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void atualizarStatus(int idOrdem){
        String query = "UPDATE OrdemProducao SET status = 'EXECUTADA' WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, idOrdem);
            stmt.executeUpdate();

            System.out.println("Ordem de Produção " + idOrdem + " atualizada com sucesso!! ");
        }catch (SQLException e ){
            e.printStackTrace();
        }
    }


    public List<OrdemProducao> listarOrdensProducoesPendentes() {
        List<OrdemProducao> ordens = new ArrayList<>();
        String query = "SELECT id, idProduto, idMaquina, dataSolicitacao, status FROM OrdemProducao WHERE status = 'PENDENTE'";
        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                int idProduto = rs.getInt("idProduto");
                int idMaquina = rs.getInt("idMaquina");
                Date dataSolicitacao = rs.getDate("dataSolicitacao");
                String status = rs.getString("status");

                var ordem = new OrdemProducao(id, idProduto, idMaquina, dataSolicitacao.toLocalDate(), status);
                ordens.add(ordem);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ordens;
    }
}
