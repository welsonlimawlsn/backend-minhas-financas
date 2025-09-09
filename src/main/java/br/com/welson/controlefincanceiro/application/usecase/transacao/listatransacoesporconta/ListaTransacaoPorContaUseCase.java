package br.com.welson.controlefincanceiro.application.usecase.transacao.listatransacoesporconta;

import br.com.welson.controlefincanceiro.application.usecase.AbstractUseCase;
import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.application.usecase.transacao.TransacaoDTO;
import br.com.welson.controlefincanceiro.domain.repository.TransacaoRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ListaTransacaoPorContaUseCase extends AbstractUseCase<ListaTransacaoPorContaRequest, Response<List<TransacaoDTO>>> {


    private final TransacaoRepository transacaoRepository;

    public ListaTransacaoPorContaUseCase(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    @Override
    protected Response<List<TransacaoDTO>> processaUseCase(ListaTransacaoPorContaRequest requisicao) {
        return new Response<>(transacaoRepository.lista(requisicao.getFiltros()).stream()
                .map(TransacaoDTO::mapper).toList());
    }

}
