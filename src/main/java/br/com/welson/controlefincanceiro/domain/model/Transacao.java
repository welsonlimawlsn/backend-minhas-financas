package br.com.welson.controlefincanceiro.domain.model;

import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "transacao")
@Getter
@Setter
public class Transacao {

    @Id
    @Column(name = "codigo_transacao")
    private UUID codigo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codigo_conta")
    private Conta conta;

    @Column(name = "valor_transacao")
    private BigDecimal valor;

    @Column(name = "nome_transacao")
    private String nome;

    @Column(name = "tipo_transacao")
    @Convert(converter = TipoTransacao.TipoTransacaoConverter.class)
    private TipoTransacao tipo;

    @Column(name = "transacao_efetivada")
    private Boolean efetivada;

    @Column(name = "data_vencimento_transacao")
    private LocalDate dataVencimento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codigo_transacao_fixa")
    private TransacaoFixa transacaoFixa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codigo_transacao_parcelada")
    private TransacaoParcelada transacaoParcelada;

    @Column(name = "numero_parcela_transacao")
    private String numeroParcela;

    public static Transacao criaTransacao(String nome, BigDecimal valor, Conta conta, TipoTransacao tipoTransacao,
                                          Boolean efetivada, LocalDate dataVencimento, TransacaoFixa transacaoFixa,
                                          TransacaoParcelada transacaoParcelada, String numeroParcela) {
        Transacao transacao = new Transacao();

        transacao.setCodigo(UUID.randomUUID());
        transacao.setNome(nome);
        transacao.setValor(valor);
        transacao.setConta(conta);
        transacao.setTipo(tipoTransacao);
        transacao.setEfetivada(efetivada);
        transacao.setDataVencimento(dataVencimento);
        transacao.setTransacaoFixa(transacaoFixa);
        transacao.setTransacaoParcelada(transacaoParcelada);
        transacao.setNumeroParcela(numeroParcela);

        return transacao;
    }

    public static Transacao criaTransacao(String nome, BigDecimal valor, Conta conta, TipoTransacao tipoTransacao,
                                          Boolean efetivada, LocalDate dataVencimento) {
        return criaTransacao(nome, valor, conta, tipoTransacao, efetivada, dataVencimento, null, null, null);
    }

    public static Transacao criaTransacao(String nome, BigDecimal valor, Conta conta, TipoTransacao tipoTransacao,
                                          Boolean efetivada, LocalDate dataVencimento, TransacaoFixa transacaoFixa) {
        return criaTransacao(nome, valor, conta, tipoTransacao, efetivada, dataVencimento, transacaoFixa, null, null);
    }

    public static Transacao criaTransacao(String nome, BigDecimal valor, Conta conta, TipoTransacao tipoTransacao,
                                          Boolean efetivada, LocalDate dataVencimento, TransacaoParcelada transacaoParcelada, String numeroParcela) {
        return criaTransacao(nome, valor, conta, tipoTransacao, efetivada, dataVencimento, null, transacaoParcelada, numeroParcela);
    }

    @Transient
    public boolean isCredito() {
        return TipoTransacao.RECEITA == tipo;
    }

    @Transient
    public boolean isDebito() {
        return TipoTransacao.DESPESA == tipo;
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


    public void setNome(String nome) {
        if (Objects.isNull(nome) || nome.trim().isEmpty()) {
            throw new NegocioException("O nome da transação é obrigatório");
        }
        this.nome = nome;
    }


    public void setTipo(TipoTransacao tipo) {
        if (Objects.isNull(tipo)) {
            throw new NegocioException("O tipo da transação é obrigatório");
        }
        this.tipo = tipo;
    }


    public void setEfetivada(Boolean efetivada) {
        if (Objects.isNull(efetivada)) {
            this.efetivada = false;
        }
        this.efetivada = efetivada;
    }


    public void setDataVencimento(LocalDate dataVencimento) {
        if (Objects.isNull(dataVencimento)) {
            throw new NegocioException("É obrigatório informar a data de vencimento da transacao");
        }
        this.dataVencimento = dataVencimento;
    }

}

