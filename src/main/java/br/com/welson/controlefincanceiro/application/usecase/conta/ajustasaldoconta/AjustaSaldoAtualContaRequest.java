package br.com.welson.controlefincanceiro.application.usecase.conta.ajustasaldoconta;

import br.com.welson.controlefincanceiro.application.usecase.Request;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class AjustaSaldoAtualContaRequest extends Request {

    private UUID codigoConta;

    private BigDecimal novoSaldo;

}
