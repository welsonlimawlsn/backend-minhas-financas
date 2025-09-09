package br.com.welson.controlefincanceiro.application.usecase.conta.cadastranovaconta;

import br.com.welson.controlefincanceiro.application.usecase.Request;

public class CadastraNovaContaRequest extends Request {

    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
