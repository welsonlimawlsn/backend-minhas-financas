package br.com.welson.controlefincanceiro.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "compra")
public class Compra {

    @Id
    @Column(name = "codigo_compra")
    private UUID codigo;

    @Column(name = "quantidade_parcelas_compra")
    private Integer quantidadeParcelas;

    @Column(name = "nome_compra")
    private String nome;

    @Column(name = "fixa_compra")
    private Boolean fixa;

    @OneToMany(mappedBy = "compra")
    private List<Parcela> parcelas;



}
