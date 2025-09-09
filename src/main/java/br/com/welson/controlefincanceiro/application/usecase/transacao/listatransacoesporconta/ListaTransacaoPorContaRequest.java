package br.com.welson.controlefincanceiro.application.usecase.transacao.listatransacoesporconta;

import br.com.welson.controlefincanceiro.application.usecase.FiltroRequest;
import br.com.welson.controlefincanceiro.application.usecase.conta.listacontas.ListaContasRequest;
import lombok.Getter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
public class ListaTransacaoPorContaRequest extends FiltroRequest {

    private UUID codigoConta;

    private LocalDate dataInicio;

    private LocalDate dataFim;

    public void setCodigoConta(UUID codigoConta) {
        addFiltro("codigoConta", codigoConta);
        this.codigoConta = codigoConta;
    }

    public void setDataInicio(LocalDate dataInicio) {
        addFiltro("dataInicio", dataInicio);
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        addFiltro("dataFim", dataFim);
        this.dataFim = dataFim;
    }

}
