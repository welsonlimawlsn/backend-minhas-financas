package br.com.welson.controlefincanceiro.application.usecase.transacao.excluitransacao;

import br.com.welson.controlefincanceiro.application.usecase.Request;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Builder
public class ExcluiTransacaoRequest extends Request {

    private UUID codigo;

    private TipoExclusaoTransacao tipoExclusao;

    @JsonIgnore
    public boolean isExclusaoParcelada() {
        return Objects.nonNull(tipoExclusao)
                && (List.of(TipoExclusaoTransacao.TODAS, TipoExclusaoTransacao.TODAS_A_PARTIR_DESTA)
                .contains(tipoExclusao));
    }


    public enum TipoExclusaoTransacao {
        SOMENTE_ESTA,
        TODAS_A_PARTIR_DESTA,
        TODAS
    }

}
