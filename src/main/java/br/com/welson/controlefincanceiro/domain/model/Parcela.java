package br.com.welson.controlefincanceiro.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "parcela")
public class Parcela {

    @Id
    @Column(name = "codigo_parcela")
    private UUID codigo;

    @Column(name = "numero_parcela")
    private Integer numero;

    @Column(name = "valor_parcela")
    private BigDecimal valor;

    @ManyToOne
    @JoinColumn(name = "codigo_compra")
    private Compra compra;

    @ManyToOne
    @JoinColumn(name = "codigo_fatura")
    private Fatura fatura;

    @Column(name = "arquivada_parcela")
    private Boolean arquivada;

}
