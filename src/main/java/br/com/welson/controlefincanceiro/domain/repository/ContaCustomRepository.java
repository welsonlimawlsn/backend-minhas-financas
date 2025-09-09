package br.com.welson.controlefincanceiro.domain.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

public interface ContaCustomRepository {

    Map<UUID, BigDecimal> getSaldoPrevistoPorConta(LocalDate dataFim);

    BigDecimal getSaldoPrevistoConta(UUID codigo, LocalDate dataFim);

}
