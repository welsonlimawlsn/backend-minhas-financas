package br.com.welson.controlefincanceiro.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "fatura")
@Getter
@Setter
public class Fatura {

    @Id
    @Column(name = "codigo_fatura")
    private UUID codigo;

    @Column(name = "data_fechamento_fatura")
    private LocalDate dataFechamento;

    @Column(name = "data_vencimento_fatura")
    private LocalDate dataVencimento;

    @Column(name = "valor_fatura")
    private BigDecimal valor;

    @ManyToOne
    @JoinColumn(name = "codigo_cartao_credito")
    private CartaoDeCredito cartaoDeCredito;

    @OneToMany(mappedBy = "fatura")
    private List<Parcela> parcelas;


}
