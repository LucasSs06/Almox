/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DAO.ErpDAOException;
import Util.Conexao;
import Classes.Usuario;
import java.sql.Connection;
import java.sql.Date; // Ou Timestamp se quiser hora exata
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UsuarioDAO {
    
    private Connection conn;

    public UsuarioDAO() {
        try {
            this.conn = Conexao.getConnection();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    public void inserir(Usuario usuario){
        PreparedStatement ps = null;
        Connection connL = null;
        try {
            String SQL = "INSERT INTO almoxarifado_usuario (nome, data_hora_cadastro, inativo, login, senha, administrador) "
                    + "values (?,?,?,?,?,?)";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, usuario.getNome());
            
            // Tratamento de Data
            java.util.Date dataJAVA = usuario.getData_hora_cadastro();
            java.sql.Timestamp dataSQL = new java.sql.Timestamp(dataJAVA.getTime()); // Usando Timestamp para pegar a hora também
            ps.setTimestamp(2, dataSQL);
            
            ps.setInt(3, usuario.getInativo());
            ps.setString(4, usuario.getLogin());
            ps.setString(5, usuario.getSenha());
            ps.setInt(6, usuario.getAdministrador());
            
            ps.executeUpdate();
        }catch(SQLException sqle){
            System.out.println("Erro ao inserir um novo usuario" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
    }

    public void atualizar(Usuario usuario){
        PreparedStatement ps = null;
        Connection connL = null;
        
        try {
            String SQL = "UPDATE almoxarifado_usuario set nome = ?, data_hora_cadastro = ?, inativo = ?, login = ?, senha = ?, administrador = ? where ID_usuario = ?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, usuario.getNome());
            
            java.util.Date dataJAVA = usuario.getData_hora_cadastro();
            java.sql.Timestamp dataSQL = new java.sql.Timestamp(dataJAVA.getTime());
            ps.setTimestamp(2, dataSQL);
            
            ps.setInt(3, usuario.getInativo());
            ps.setString(4, usuario.getLogin());
            ps.setString(5, usuario.getSenha());
            ps.setInt(6, usuario.getAdministrador());
            ps.setInt(7, usuario.getID_usuario());
            
            ps.executeUpdate();

        }catch(SQLException sqle){
            System.out.println("Erro ao atualizar um usuario" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
    }

    public Usuario procurar(int codigo) {
        Usuario usuario = new Usuario();
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;

        try {
            String SQL = "SELECT * FROM almoxarifado_usuario WHERE ID_usuario = ?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setInt(1, codigo);
            rs = ps.executeQuery();
            while (rs.next()) {
                int ID_usuario = rs.getInt("ID_usuario");
                String nome = rs.getString("nome");
                java.util.Date data_hora_cadastro = rs.getTimestamp("data_hora_cadastro");
                int inativo = rs.getInt("inativo");
                String login = rs.getString("login");
                String senha = rs.getString("senha");
                int administrador = rs.getInt("administrador");
                
                usuario = new Usuario(ID_usuario, nome, data_hora_cadastro, inativo, login, senha, administrador);
            }

        }catch(SQLException sqle){
            System.out.println("Erro ao procurar usuario" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
        return usuario;
    }

    public ArrayList Listar() {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        ArrayList usuarios = new ArrayList();
        try {
            String SQL = "SELECT * FROM almoxarifado_usuario ORDER BY nome";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                int ID_usuario = rs.getInt("ID_usuario");
                String nome = rs.getString("nome");
                java.util.Date data_hora_cadastro = rs.getTimestamp("data_hora_cadastro");
                int inativo = rs.getInt("inativo");
                String login = rs.getString("login");
                String senha = rs.getString("senha");
                int administrador = rs.getInt("administrador");

                usuarios.add(new Usuario(ID_usuario, nome, data_hora_cadastro, inativo, login, senha, administrador));
            }

        } catch (SQLException sqle) {
            System.out.println(sqle.getMessage());
        } finally {
            Conexao.close(connL, ps);
        }

        return usuarios;
    }

    public void excluir(Usuario usuario) {
        PreparedStatement ps = null;
        Connection connL = null;
        if (usuario == null) {
            System.out.println("O objeto usuario não pode ser nulo.");
        }

        try {
            String SQL = "DELETE FROM almoxarifado_usuario WHERE ID_usuario=?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, usuario.getID_usuario());
            ps.executeUpdate();
        } catch (SQLException sqle) {
            System.out.println("Erro ao excluir usuario " + sqle);
        } finally {
            Conexao.close(connL, ps);
        }
    }
}