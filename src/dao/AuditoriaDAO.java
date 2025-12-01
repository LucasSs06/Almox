/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DAO.ErpDAOException;
import Util.Conexao;
import Classes.Auditoria;
import Classes.Estoque;
import Classes.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AuditoriaDAO {
    
    private Connection conn;

    public AuditoriaDAO() {
        try {
            this.conn = Conexao.getConnection();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    public void inserir(Auditoria auditoria){
        PreparedStatement ps = null;
        Connection connL = null;
        try {
            String SQL = "INSERT INTO almoxarifado_auditoria (Id_item, id_usuario, motivo, data_hora, evento, quantidade) "
                    + "values (?,?,?,?,?,?)";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            
            ps.setInt(1, auditoria.getEstoque().getID_item());
            ps.setInt(2, auditoria.getUsuario().getID_usuario());
            ps.setString(3, auditoria.getMotivo());
            
            java.util.Date dataJAVA = auditoria.getData_hora();
            java.sql.Timestamp dataSQL = new java.sql.Timestamp(dataJAVA.getTime());
            ps.setTimestamp(4, dataSQL);
            
            ps.setString(5, auditoria.getEvento());
            ps.setInt(6, auditoria.getQuantidade());
            
            ps.executeUpdate();
        }catch(SQLException sqle){
            System.out.println("Erro ao inserir auditoria" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
    }

    public ArrayList Listar() {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        ArrayList auditorias = new ArrayList();
        try {
            String SQL = "SELECT * FROM almoxarifado_auditoria ORDER BY data_hora DESC";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                int id_auditoria = rs.getInt("id_auditoria");
                int Id_item = rs.getInt("Id_item");
                int id_usuario = rs.getInt("id_usuario");
                String motivo = rs.getString("motivo");
                java.util.Date data_hora = rs.getTimestamp("data_hora");
                String evento = rs.getString("evento");
                int quantidade = rs.getInt("quantidade");

                // Objetos Associados
                Estoque estObj = new Estoque();
                estObj.setID_item(Id_item);
                
                Usuario userObj = new Usuario();
                userObj.setID_usuario(id_usuario);

                auditorias.add(new Auditoria(id_auditoria, estObj, userObj, motivo, data_hora, evento, quantidade));
            }

        } catch (SQLException sqle) {
            System.out.println(sqle.getMessage());
        } finally {
            Conexao.close(connL, ps);
        }

        return auditorias;
    }
}