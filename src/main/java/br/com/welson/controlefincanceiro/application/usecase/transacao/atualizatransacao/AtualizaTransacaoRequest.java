package br.com.welson.controlefincanceiro.application.usecase.transacao.atualizatransacao;

import br.com.welson.controlefincanceiro.application.usecase.Request;
import br.com.welson.controlefincanceiro.domain.model.TipoTransacao;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class AtualizaTransacaoRequest extends Request {

    private UUID codigoConta;

    private BigDecimal valor;

    private String descricao;

    private TipoTransacao tipo;

    private Boolean efetivada;

    private UUID codigo;

    private LocalDate dataVencimento;

}
