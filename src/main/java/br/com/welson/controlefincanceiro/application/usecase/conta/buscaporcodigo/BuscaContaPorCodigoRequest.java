package br.com.welson.controlefincanceiro.application.usecase.conta.buscaporcodigo;

import br.com.welson.controlefincanceiro.application.usecase.Request;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
public class BuscaContaPorCodigoRequest extends Request {

    private UUID codigo;

    private LocalDate dataFim;

}
