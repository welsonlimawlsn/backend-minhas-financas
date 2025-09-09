package br.com.welson.controlefincanceiro.application.usecase;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class FiltroRequest extends Request {

    private Map<String, Object> filtros = new HashMap<>();

    protected void addFiltro(String nome, Object valor) {
        filtros.put(nome, valor);
    }

}
