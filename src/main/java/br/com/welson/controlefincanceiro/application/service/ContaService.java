package br.com.welson.controlefincanceiro.application.service;

import br.com.welson.controlefincanceiro.domain.model.Conta;
import br.com.welson.controlefincanceiro.domain.repository.ContaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class ContaService {


    private final ContaRepository contaRepository;

    public ContaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public Optional<Conta> buscaContaPorCodigo(UUID codigo) {
        return contaRepository.findById(codigo);
    }

    public Map<UUID, BigDecimal> getSaldoPrevistoPorConta(LocalDate dataFim) {
        return contaRepository.getSaldoPrevistoPorConta(dataFim);
    }

    public BigDecimal getSaldoPrevistoConta(UUID codigo, LocalDate dataFim) {
        return contaRepository.getSaldoPrevistoConta(codigo, dataFim);
    }

}
