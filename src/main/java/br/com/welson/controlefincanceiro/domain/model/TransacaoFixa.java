package br.com.welson.controlefincanceiro.domain.model;

import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "transacao_fixa")
public class TransacaoFixa {


    @Id
    @Column(name = "codigo_transacao_fixa")
    private UUID codigo;

    @ManyToOne
    @JoinColumn(name = "codigo_conta")
    private Conta conta;

    @Column(name = "valor_transacao_fixa")
    private BigDecimal valor;

    @Column(name = "data_vencimento_transacao_fixa")
    private LocalDate dataVencimento;

    @Column(name = "descricao_transacao_fixa")
    private String descricao;

    @Column(name = "tipo_transacao_fixa")
    private TipoTransacao tipo;

    public static TransacaoFixa criaTransacaoFixa(Conta conta, BigDecimal valor, LocalDate dataVencimentoInicio, String descricao, TipoTransacao tipoTransacao) {
        TransacaoFixa transacaoFixa = new TransacaoFixa();

        transacaoFixa.setCodigo(UUID.randomUUID());
        transacaoFixa.setConta(conta);
        transacaoFixa.setValor(valor);
        transacaoFixa.setDataVencimento(dataVencimentoInicio);
        transacaoFixa.setDescricao(descricao);
        transacaoFixa.setTipo(tipoTransacao);

        return transacaoFixa;
    }

    public void setCodigo(UUID codigo) {
        if (Objects.isNull(codigo)) {
            throw new NegocioException("O código é obrigatório");
        }

        if (Objects.nonNull(this.codigo)) {
            throw new NegocioException("O código não pode ser alterado");
        }
        this.codigo = codigo;
    }


    public void setConta(Conta conta) {
        if (Objects.isNull(conta)) {
            throw new NegocioException("A conta da transação é obrigatória");
        }
        this.conta = conta;
    }


    public void setValor(BigDecimal valor) {
        if (Objects.isNull(valor)) {
            throw new NegocioException("O valor da transação é obrigatória");
        }

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new NegocioException("O valor da transação não deve ser negativo");
        }
        this.valor = valor;
    }


    public void setDescricao(String descricao) {
        if (Objects.isNull(descricao) || descricao.trim().isEmpty()) {
            throw new NegocioException("O nome da transação é obrigatório");
        }
        this.descricao = descricao;
    }


    public void setTipo(TipoTransacao tipo) {
        if (Objects.isNull(tipo)) {
            throw new NegocioException("O tipo da transação é obrigatório");
        }
        this.tipo = tipo;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        if (Objects.isNull(dataVencimento)) {
            throw new NegocioException("É obrigatório informar a data de vencimento da transacao");
        }
        this.dataVencimento = dataVencimento;
    }

}
