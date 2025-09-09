package br.com.welson.controlefincanceiro.application.usecase.transacao.excluitransacao;

import br.com.welson.controlefincanceiro.application.usecase.AbstractUseCase;
import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import br.com.welson.controlefincanceiro.domain.model.Conta;
import br.com.welson.controlefincanceiro.domain.model.Transacao;
import br.com.welson.controlefincanceiro.domain.model.TransacaoParcelada;
import br.com.welson.controlefincanceiro.domain.repository.TransacaoParceladaRepository;
import br.com.welson.controlefincanceiro.domain.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class ExcluiTransacaoUseCase extends AbstractUseCase<ExcluiTransacaoRequest, Response<Void>> {

    private final TransacaoRepository transacaoRepository;

    private final TransacaoParceladaRepository transacaoParceladaRepository;

    @Override
    protected Response<Void> processaUseCase(ExcluiTransacaoRequest requisicao) {
        Transacao transacao = transacaoRepository.findById(requisicao.getCodigo())
                .orElseThrow(() -> new NegocioException("Transação não encontrada"));

        TransacaoParcelada transacaoParcelada = transacao.getTransacaoParcelada();

        if (requisicao.isExclusaoParcelada() && Objects.nonNull(transacaoParcelada)) {
            switch (requisicao.getTipoExclusao()) {
                case TODAS -> excluiTodasParcelas(transacao);
                case TODAS_A_PARTIR_DESTA -> excluiTodasAPartirDesta(transacao);
            }
        } else {
            excluiParcelaUnica(transacao);
        }

        if (Objects.nonNull(transacaoParcelada)
                && transacaoRepository.countAllByTransacaoParcelada(transacaoParcelada) == 0) {
            transacaoParceladaRepository.delete(transacaoParcelada);
        }

        return new Response<>();
    }

    private void excluiTodasAPartirDesta(Transacao transacao) {
        transacao.getTransacaoParcelada().getTransacoes().stream()
                .filter(t -> !t.getDataVencimento().isBefore(transacao.getDataVencimento()))
                .forEach(this::excluiParcelaUnica);
    }

    private void excluiTodasParcelas(Transacao transacao) {
        List<Transacao> transacoes = transacao.getTransacaoParcelada().getTransacoes();

        transacoes.forEach(this::excluiParcelaUnica);
    }

    private void excluiParcelaUnica(Transacao transacao) {
        if (transacao.getEfetivada()) {
            Conta conta = transacao.getConta();
            conta.desensibilizaSaldo(transacao);
        }
        transacaoRepository.delete(transacao);
    }

}
