package br.com.welson.controlefincanceiro.application.usecase.transacao.atualizatransacao;

import br.com.welson.controlefincanceiro.application.service.ContaService;
import br.com.welson.controlefincanceiro.application.usecase.AbstractUseCase;
import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.application.usecase.transacao.TransacaoDTO;
import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import br.com.welson.controlefincanceiro.domain.model.Conta;
import br.com.welson.controlefincanceiro.domain.model.Transacao;
import br.com.welson.controlefincanceiro.domain.repository.TransacaoRepository;
import org.springframework.stereotype.Component;


@Component
public class AtualizaTransacaoUseCase extends AbstractUseCase<AtualizaTransacaoRequest, Response<TransacaoDTO>> {

    private final TransacaoRepository transacaoRepository;

    private final ContaService contaService;

    public AtualizaTransacaoUseCase(TransacaoRepository transacaoRepository, ContaService contaService) {
        this.transacaoRepository = transacaoRepository;
        this.contaService = contaService;
    }

    @Override
    protected Response<TransacaoDTO> processaUseCase(AtualizaTransacaoRequest requisicao) {
        Transacao transacao = transacaoRepository.findById(requisicao.getCodigo())
                .orElseThrow(() -> new NegocioException("Transação não encontrada"));

        if (transacao.getEfetivada()) {
            transacao.getConta().desensibilizaSaldo(transacao);
        }

        if (isContaAlterada(requisicao, transacao)) {
            Conta novaConta = contaService.buscaContaPorCodigo(requisicao.getCodigo())
                    .orElseThrow(() -> new NegocioException("Conta não encontrada"));

            transacao.setConta(novaConta);
        }

        transacao.setValor(requisicao.getValor());
        transacao.setTipo(requisicao.getTipo());
        transacao.setNome(requisicao.getDescricao());
        transacao.setEfetivada(requisicao.getEfetivada());
        transacao.setDataVencimento(requisicao.getDataVencimento());

        if (transacao.getEfetivada()) {
            transacao.getConta().sensibilizaSaldo(transacao);
        }

        return new Response<>(TransacaoDTO.mapper(transacao));
    }

    private static boolean isContaAlterada(AtualizaTransacaoRequest requisicao, Transacao transacao) {
        return !transacao.getConta().getCodigo().equals(requisicao.getCodigoConta());
    }

}
