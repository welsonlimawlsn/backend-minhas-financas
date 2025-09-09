package br.com.welson.controlefincanceiro.application.usecase.conta.listacontas;

import br.com.welson.controlefincanceiro.application.service.ContaService;
import br.com.welson.controlefincanceiro.application.usecase.AbstractUseCase;
import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.application.usecase.conta.ContaDTO;
import br.com.welson.controlefincanceiro.domain.model.Conta;
import br.com.welson.controlefincanceiro.domain.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ListaContasUseCase extends AbstractUseCase<ListaContasRequest, Response<List<ContaDTO>>> {

    private final ContaRepository contaRepository;

    private final ContaService contaService;

    @Override
    protected Response<List<ContaDTO>> processaUseCase(ListaContasRequest requisicao) {
        Map<UUID, BigDecimal> saldoPrevistoPorConta = contaService.getSaldoPrevistoPorConta(requisicao.getDataFim());
        List<ContaDTO> list = new ArrayList<>();
        for (Conta conta : contaRepository.findAll()) {
            ContaDTO mapper = ContaDTO.mapper(conta);
            mapper.setSaldoPrevisto(saldoPrevistoPorConta.get(conta.getCodigo()));
            list.add(mapper);
        }
        return new Response<>(list);
    }

}
