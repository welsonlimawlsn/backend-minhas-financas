package br.com.welson.controlefincanceiro.application.usecase.conta;

import br.com.welson.controlefincanceiro.domain.model.Conta;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class ContaDTO {

    private UUID codigo;

    private String nome;

    private BigDecimal saldo;

    private BigDecimal saldoPrevisto;

    public static ContaDTO mapper(Conta e) {
        ContaDTO dto = new ContaDTO();
        dto.setCodigo(e.getCodigo());
        dto.setNome(e.getNome());
        dto.setSaldo(e.getSaldo());

        return dto;
    }

}
