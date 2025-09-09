package br.com.welson.controlefincanceiro.application.usecase.conta.buscaporcodigo;

import br.com.welson.controlefincanceiro.application.service.ContaService;
import br.com.welson.controlefincanceiro.application.usecase.AbstractUseCase;
import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.application.usecase.conta.ContaDTO;
import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import br.com.welson.controlefincanceiro.domain.model.Conta;
import org.springframework.stereotype.Component;

@Component
public class BuscaContaPorCodigoUserCase extends AbstractUseCase<BuscaContaPorCodigoRequest, Response<ContaDTO>> {

    private final ContaService contaService;

    public BuscaContaPorCodigoUserCase(ContaService contaService) {
        this.contaService = contaService;
    }

    @Override
    protected Response<ContaDTO> processaUseCase(BuscaContaPorCodigoRequest requisicao) {
        Conta conta = contaService.buscaContaPorCodigo(requisicao.getCodigo())
                .orElseThrow(() -> new NegocioException("Conta não encontrada"));
        ContaDTO mapper = ContaDTO.mapper(conta);
        mapper.setSaldoPrevisto(contaService.getSaldoPrevistoConta(requisicao.getCodigo(), requisicao.getDataFim()));
        return new Response<>(mapper);
    }


}
