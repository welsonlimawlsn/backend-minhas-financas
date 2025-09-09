package br.com.welson.controlefincanceiro.domain.model;

import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "conta")
@Getter
@Setter
public class Conta {

    @Id
    @Column(name = "codigo_conta")
    private UUID codigo;

    @Column(name = "nome_conta")
    private String nome;

    @Column(name = "saldo_conta")
    private BigDecimal saldo;

    public static Conta criaNovaConta(String nome) {
        Conta conta = new Conta();
        conta.setCodigo(UUID.randomUUID());
        conta.setNome(nome);
        conta.setSaldo(BigDecimal.ZERO);

        return conta;
    }

    public void sensibilizaSaldo(Transacao transacao) {
        if (!transacao.getEfetivada()) {
            throw new NegocioException("Só é permitido sensibilizar saldo com uma transação efetivada");
        }

        if (Objects.isNull(saldo)) {
            saldo = BigDecimal.ZERO;
        }

        if (transacao.isCredito()) {
            saldo = saldo.add(transacao.getValor());
        }

        if (transacao.isDebito()) {
            saldo = saldo.subtract(transacao.getValor());
        }
    }

    public void desensibilizaSaldo(Transacao transacao) {
        if (transacao.isCredito()) {
            saldo = saldo.subtract(transacao.getValor());
        }

        if (transacao.isDebito()) {
            saldo = saldo.add(transacao.getValor());
        }
    }

    public void setCodigo(UUID codigo) {
        if (Objects.isNull(codigo)) {
            throw new NegocioException("O código da conta é obrigatório");
        }

        if (Objects.nonNull(this.codigo) && !this.codigo.equals(codigo)) {
            throw new NegocioException("O código da conta não pode ser alterado");
        }

        this.codigo = codigo;
    }

    public void setNome(String nome) {
        if (Objects.isNull(nome) || nome.trim().isEmpty()) {
            throw new NegocioException("O nome da conta é obrigatório");
        }

        nome = nome.trim();

        if (nome.length() < 3) {
            throw new NegocioException("O nome da conta deve ter pelo menos 3 caracteres");
        }

        this.nome = nome;
    }


    public void setSaldo(BigDecimal saldo) {
        if (Objects.nonNull(this.saldo)) {
            throw new NegocioException("O saldo são pode ser alterado diretamente");
        }
        this.saldo = saldo;
    }


}
