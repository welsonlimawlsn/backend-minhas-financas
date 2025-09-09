package br.com.welson.controlefincanceiro.application.usecase.transacao.cadastratransacaoconta;

import br.com.welson.controlefincanceiro.application.usecase.Request;
import br.com.welson.controlefincanceiro.domain.model.TipoTransacao;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class CadastraTransacaoContaRequest extends Request {

    private UUID codigoConta;

    private BigDecimal valor;

    private String descricao;

    private TipoTransacao tipo;

    private Boolean efetivada;

    private LocalDate dataVencimento;

    private Boolean fixa;

    private Boolean parcelado;

    private Integer numeroParcelaInicio;

    private Integer numeroParcelaFim;


}
