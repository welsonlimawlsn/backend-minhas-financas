package br.com.welson.controlefincanceiro.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "transacao_parcelada")
public class TransacaoParcelada {

    @Id
    @Column(name = "codigo_transacao_parcelada")
    private UUID codigo;

    @Column(name = "numero_parcela_inicial_transacao_parcelada")
    private Integer numeroParcelaInicial;

    @Column(name = "numero_parcela_final_transacao_parcelada")
    private Integer numeroParcelaFinal;

    @Column(name = "valor_parcela_transacao_parcelada")
    private BigDecimal valorParcela;

    @Column(name = "valor_total_transacao_parcelada")
    private BigDecimal valorTotal;

    @OneToMany(mappedBy = "transacaoParcelada")
    private List<Transacao> transacoes;

    public static TransacaoParcelada criaTransacaoParcelada(Integer numeroParcelaInicial, Integer numeroParcelaFinal, BigDecimal valorParcela) {
        TransacaoParcelada transacaoParcelada = new TransacaoParcelada();

        transacaoParcelada.setCodigo(UUID.randomUUID());
        transacaoParcelada.setValorParcela(valorParcela);
        transacaoParcelada.setNumeroParcelaFinal(numeroParcelaFinal);
        transacaoParcelada.setNumeroParcelaInicial(numeroParcelaInicial);
        transacaoParcelada.setValorTotal(valorParcela.multiply(new BigDecimal(numeroParcelaFinal - numeroParcelaInicial)));

        return transacaoParcelada;
    }

}
