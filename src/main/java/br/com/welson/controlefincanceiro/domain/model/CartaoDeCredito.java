package br.com.welson.controlefincanceiro.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Table(name = "cartao_credito")
@Entity
@Getter
@Setter
public class CartaoDeCredito {

    @Id
    @Column(name = "codigo_cartao_credito")
    private UUID codigo;

    @Column(name = "nome_cartao_credito")
    private String nome;

    @Column(name = "dia_fechamento_cartao_credito")
    private Integer diaFechamento;

    @Column(name = "dia_vencimento_cartao_credito")
    private Integer diaVencimento;

    @OneToMany(mappedBy = "cartaoDeCredito")
    private List<Fatura> faturas;

}
