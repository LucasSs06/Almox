/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.util.Date;

public class Auditoria {

    int id_auditoria;
    Estoque estoque; // Representa o Id_item (Join)
    Usuario usuario; // Representa o id_usuario (Join)
    String motivo;
    Date data_hora;
    String evento;
    int quantidade;

    public Auditoria() {
    }

    public Auditoria(int id_auditoria, Estoque estoque, Usuario usuario, String motivo, Date data_hora, String evento, int quantidade) {
        this.id_auditoria = id_auditoria;
        this.estoque = estoque;
        this.usuario = usuario;
        this.motivo = motivo;
        this.data_hora = data_hora;
        this.evento = evento;
        this.quantidade = quantidade;
    }

    public int getId_auditoria() {
        return id_auditoria;
    }

    public void setId_auditoria(int id_auditoria) {
        this.id_auditoria = id_auditoria;
    }

    public Estoque getEstoque() {
        return estoque;
    }

    public void setEstoque(Estoque estoque) {
        this.estoque = estoque;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Date getData_hora() {
        return data_hora;
    }

    public void setData_hora(Date data_hora) {
        this.data_hora = data_hora;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}