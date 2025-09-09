package br.com.welson.controlefincanceiro.application.usecase.conta.listacontas;

import br.com.welson.controlefincanceiro.application.usecase.FiltroRequest;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class ListaContasRequest extends FiltroRequest {

    private LocalDate dataFim;

    public void setDataFim(LocalDate dataFim) {
        addFiltro("dataFim", dataFim);
        this.dataFim = dataFim;
    }

}
