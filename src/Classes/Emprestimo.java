/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.util.Date;

public class Emprestimo {

    int ID_emprestimo;
    Usuario usuario; // Representa o ID_usuario (Join)
    String nome_aluno;
    String nome_professor;
    String observacao;
    Date data_hora_retirada;
    Date data_hora_devolucao;

    public Emprestimo() {
    }

    public Emprestimo(int ID_emprestimo, Usuario usuario, String nome_aluno, String nome_professor, String observacao, Date data_hora_retirada, Date data_hora_devolucao) {
        this.ID_emprestimo = ID_emprestimo;
        this.usuario = usuario;
        this.nome_aluno = nome_aluno;
        this.nome_professor = nome_professor;
        this.observacao = observacao;
        this.data_hora_retirada = data_hora_retirada;
        this.data_hora_devolucao = data_hora_devolucao;
    }

    public int getID_emprestimo() {
        return ID_emprestimo;
    }

    public void setID_emprestimo(int ID_emprestimo) {
        this.ID_emprestimo = ID_emprestimo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getNome_aluno() {
        return nome_aluno;
    }

    public void setNome_aluno(String nome_aluno) {
        this.nome_aluno = nome_aluno;
    }

    public String getNome_professor() {
        return nome_professor;
    }

    public void setNome_professor(String nome_professor) {
        this.nome_professor = nome_professor;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Date getData_hora_retirada() {
        return data_hora_retirada;
    }

    public void setData_hora_retirada(Date data_hora_retirada) {
        this.data_hora_retirada = data_hora_retirada;
    }

    public Date getData_hora_devolucao() {
        return data_hora_devolucao;
    }

    public void setData_hora_devolucao(Date data_hora_devolucao) {
        this.data_hora_devolucao = data_hora_devolucao;
    }
}