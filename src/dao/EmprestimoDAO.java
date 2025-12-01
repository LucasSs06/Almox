/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DAO.ErpDAOException;
import Util.Conexao;
import Classes.Emprestimo;
import Classes.Usuario; // Importante
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmprestimoDAO {
    
    private Connection conn;

    public EmprestimoDAO() {
        try {
            this.conn = Conexao.getConnection();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    public void inserir(Emprestimo emprestimo){
        PreparedStatement ps = null;
        Connection connL = null;
        try {
            String SQL = "INSERT INTO almoxarifado_emprestimo (ID_usuario, nome_aluno, nome_professor, observacao, data_hora_retirada, data_hora_devolucao) "
                    + "values (?,?,?,?,?,?)";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            
            // Pegando o ID do objeto Usuario dentro de Emprestimo
            ps.setInt(1, emprestimo.getUsuario().getID_usuario());
            
            ps.setString(2, emprestimo.getNome_aluno());
            ps.setString(3, emprestimo.getNome_professor());
            ps.setString(4, emprestimo.getObservacao());
            
            java.util.Date dataRetirada = emprestimo.getData_hora_retirada();
            java.sql.Timestamp dataSQLRetirada = new java.sql.Timestamp(dataRetirada.getTime());
            ps.setTimestamp(5, dataSQLRetirada);
            
            java.util.Date dataDevolucao = emprestimo.getData_hora_devolucao();
            if(dataDevolucao != null) {
                java.sql.Timestamp dataSQLDevolucao = new java.sql.Timestamp(dataDevolucao.getTime());
                ps.setTimestamp(6, dataSQLDevolucao);
            } else {
                ps.setNull(6, java.sql.Types.TIMESTAMP);
            }
            
            ps.executeUpdate();
        }catch(SQLException sqle){
            System.out.println("Erro ao inserir emprestimo" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
    }

    public void atualizar(Emprestimo emprestimo){
        PreparedStatement ps = null;
        Connection connL = null;
        
        try {
            String SQL = "UPDATE almoxarifado_emprestimo set ID_usuario = ?, nome_aluno = ?, nome_professor = ?, observacao = ?, data_hora_retirada = ?, data_hora_devolucao = ? where ID_emprestimo = ?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setInt(1, emprestimo.getUsuario().getID_usuario());
            ps.setString(2, emprestimo.getNome_aluno());
            ps.setString(3, emprestimo.getNome_professor());
            ps.setString(4, emprestimo.getObservacao());
            
            java.util.Date dataRetirada = emprestimo.getData_hora_retirada();
            java.sql.Timestamp dataSQLRetirada = new java.sql.Timestamp(dataRetirada.getTime());
            ps.setTimestamp(5, dataSQLRetirada);
            
            java.util.Date dataDevolucao = emprestimo.getData_hora_devolucao();
            if(dataDevolucao != null) {
                java.sql.Timestamp dataSQLDevolucao = new java.sql.Timestamp(dataDevolucao.getTime());
                ps.setTimestamp(6, dataSQLDevolucao);
            } else {
                ps.setNull(6, java.sql.Types.TIMESTAMP);
            }

            ps.setInt(7, emprestimo.getID_emprestimo());
            
            ps.executeUpdate();

        }catch(SQLException sqle){
            System.out.println("Erro ao atualizar emprestimo" + sqle);
        }
        finally{
           Conexao.close(connL,ps);
        }
    }

    public ArrayList Listar() {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        ArrayList emprestimos = new ArrayList();
        try {
            String SQL = "SELECT * FROM almoxarifado_emprestimo ORDER BY data_hora_retirada DESC";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                int ID_emprestimo = rs.getInt("ID_emprestimo");
                int ID_usuario = rs.getInt("ID_usuario"); // FK
                String nome_aluno = rs.getString("nome_aluno");
                String nome_professor = rs.getString("nome_professor");
                String observacao = rs.getString("observacao");
                java.util.Date data_hora_retirada = rs.getTimestamp("data_hora_retirada");
                java.util.Date data_hora_devolucao = rs.getTimestamp("data_hora_devolucao");

                // Recriando o objeto Usuario apenas com o ID para manter o join preparado
                Usuario usuarioObj = new Usuario();
                usuarioObj.setID_usuario(ID_usuario);

                emprestimos.add(new Emprestimo(ID_emprestimo, usuarioObj, nome_aluno, nome_professor, observacao, data_hora_retirada, data_hora_devolucao));
            }

        } catch (SQLException sqle) {
            System.out.println(sqle.getMessage());
        } finally {
            Conexao.close(connL, ps);
        }

        return emprestimos;
    }
    
    public void excluir(Emprestimo emprestimo) {
        PreparedStatement ps = null;
        Connection connL = null;
        if (emprestimo == null) {
            System.out.println("O objeto emprestimo não pode ser nulo.");
        }

        try {
            String SQL = "DELETE FROM almoxarifado_emprestimo WHERE ID_emprestimo=?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, emprestimo.getID_emprestimo());
            ps.executeUpdate();
        } catch (SQLException sqle) {
            System.out.println("Erro ao excluir emprestimo " + sqle);
        } finally {
            Conexao.close(connL, ps);
        }
    }
}