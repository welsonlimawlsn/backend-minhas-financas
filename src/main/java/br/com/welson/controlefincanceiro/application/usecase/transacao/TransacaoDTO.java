package br.com.welson.controlefincanceiro.application.usecase.transacao;

import br.com.welson.controlefincanceiro.domain.model.TipoTransacao;
import br.com.welson.controlefincanceiro.domain.model.Transacao;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class TransacaoDTO {

    private UUID codigo;

    private UUID codigoConta;

    private BigDecimal valor;

    private String descricao;

    private TipoTransacao tipo;

    private LocalDate dataVencimento;

    private Boolean efetivada;

    private String numeroParcela;

    public static TransacaoDTO mapper(Transacao transacao) {
        TransacaoDTO dto = new TransacaoDTO();

        dto.setCodigo(transacao.getCodigo());
        dto.setDescricao(transacao.getNome());
        dto.setValor(transacao.getValor());
        dto.setEfetivada(transacao.getEfetivada());
        dto.setTipo(transacao.getTipo());
        dto.setDataVencimento(transacao.getDataVencimento());
        dto.setCodigoConta(transacao.getConta().getCodigo());
        dto.setNumeroParcela(transacao.getNumeroParcela());

        return dto;
    }

}
