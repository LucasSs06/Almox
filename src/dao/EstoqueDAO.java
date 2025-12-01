/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DAO.ErpDAOException;
import Util.Conexao;
import Classes.Estoque;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EstoqueDAO {
    
    private Connection conn;

    public EstoqueDAO() {
        try {
            this.conn = Conexao.getConnection();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    public void inserir(Estoque estoque){
        PreparedStatement ps = null;
        Connection connL = null;
        try {
            String SQL = "INSERT INTO almoxarifado_estoque (item, quantidade, descricao, emprestados, indisponivel, inativo) "
                    + "values (?,?,?,?,?,?)";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, estoque.getItem());
            ps.setInt(2, estoque.getQuantidade());
            ps.setString(3, estoque.getDescricao());
            ps.setInt(4, estoque.getEmprestados());
            ps.setInt(5, estoque.getIndisponivel());
            ps.setInt(6, estoque.getInativo());
            
            ps.executeUpdate();
        }catch(SQLException sqle){
            System.out.println("Erro ao inserir novo item no estoque" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
    }

    public void atualizar(Estoque estoque){
        PreparedStatement ps = null;
        Connection connL = null;
        
        try {
            String SQL = "UPDATE almoxarifado_estoque set item = ?, quantidade = ?, descricao = ?, emprestados = ?, indisponivel = ?, inativo = ? where ID_item = ?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, estoque.getItem());
            ps.setInt(2, estoque.getQuantidade());
            ps.setString(3, estoque.getDescricao());
            ps.setInt(4, estoque.getEmprestados());
            ps.setInt(5, estoque.getIndisponivel());
            ps.setInt(6, estoque.getInativo());
            ps.setInt(7, estoque.getID_item());
            
            ps.executeUpdate();

        }catch(SQLException sqle){
            System.out.println("Erro ao atualizar item do estoque" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
    }

    public Estoque procurar(int codigo) {
        Estoque estoque = new Estoque();
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;

        try {
            String SQL = "SELECT * FROM almoxarifado_estoque WHERE ID_item = ?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setInt(1, codigo);
            rs = ps.executeQuery();
            while (rs.next()) {
                int ID_item = rs.getInt("ID_item");
                String item = rs.getString("item");
                int quantidade = rs.getInt("quantidade");
                String descricao = rs.getString("descricao");
                int emprestados = rs.getInt("emprestados");
                int indisponivel = rs.getInt("indisponivel");
                int inativo = rs.getInt("inativo");
                
                estoque = new Estoque(ID_item, item, quantidade, descricao, emprestados, indisponivel, inativo);
            }

        }catch(SQLException sqle){
            System.out.println("Erro ao procurar item" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
        return estoque;
    }

    public ArrayList Listar() {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        ArrayList listaEstoque = new ArrayList();
        try {
            String SQL = "SELECT * FROM almoxarifado_estoque ORDER BY item";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                int ID_item = rs.getInt("ID_item");
                String item = rs.getString("item");
                int quantidade = rs.getInt("quantidade");
                String descricao = rs.getString("descricao");
                int emprestados = rs.getInt("emprestados");
                int indisponivel = rs.getInt("indisponivel");
                int inativo = rs.getInt("inativo");

                listaEstoque.add(new Estoque(ID_item, item, quantidade, descricao, emprestados, indisponivel, inativo));
            }

        } catch (SQLException sqle) {
            System.out.println(sqle.getMessage());
        } finally {
            Conexao.close(connL, ps);
        }

        return listaEstoque;
    }

    public void excluir(Estoque estoque) {
        PreparedStatement ps = null;
        Connection connL = null;
        if (estoque == null) {
            System.out.println("O objeto estoque não pode ser nulo.");
        }

        try {
            String SQL = "DELETE FROM almoxarifado_estoque WHERE ID_item=?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, estoque.getID_item());
            ps.executeUpdate();
        } catch (SQLException sqle) {
            System.out.println("Erro ao excluir item " + sqle);
        } finally {
            Conexao.close(connL, ps);
        }
    }
}