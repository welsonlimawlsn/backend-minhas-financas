package br.com.welson.controlefincanceiro.application.usecase.conta.cadastranovaconta;

import br.com.welson.controlefincanceiro.application.usecase.AbstractUseCase;
import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.domain.model.Conta;
import br.com.welson.controlefincanceiro.domain.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CadastraNovaContaUseCase extends AbstractUseCase<CadastraNovaContaRequest, Response<UUID>> {

    private final ContaRepository contaRepository;

    @Override
    protected Response<UUID> processaUseCase(CadastraNovaContaRequest requisicao) {

        Conta conta = Conta.criaNovaConta(requisicao.getNome());

        contaRepository.save(conta);

        return new Response<>(conta.getCodigo());
    }

}
