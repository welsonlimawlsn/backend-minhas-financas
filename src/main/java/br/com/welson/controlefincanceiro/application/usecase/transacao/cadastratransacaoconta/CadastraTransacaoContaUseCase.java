package br.com.welson.controlefincanceiro.application.usecase.transacao.cadastratransacaoconta;

import br.com.welson.controlefincanceiro.application.service.ContaService;
import br.com.welson.controlefincanceiro.application.usecase.AbstractUseCase;
import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import br.com.welson.controlefincanceiro.domain.model.Conta;
import br.com.welson.controlefincanceiro.domain.model.Transacao;
import br.com.welson.controlefincanceiro.domain.model.TransacaoFixa;
import br.com.welson.controlefincanceiro.domain.model.TransacaoParcelada;
import br.com.welson.controlefincanceiro.domain.repository.TransacaoFixaRepository;
import br.com.welson.controlefincanceiro.domain.repository.TransacaoParceladaRepository;
import br.com.welson.controlefincanceiro.domain.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CadastraTransacaoContaUseCase extends AbstractUseCase<CadastraTransacaoContaRequest, Response<UUID>> {

    private final TransacaoRepository transacaoRepository;

    private final TransacaoFixaRepository transacaoFixaRepository;

    private final TransacaoParceladaRepository transacaoParceladaRepository;

    private final ContaService contaService;

    @Override
    protected Response<UUID> processaUseCase(CadastraTransacaoContaRequest requisicao) {
        Conta conta = contaService.buscaContaPorCodigo(requisicao.getCodigoConta())
                .orElseThrow(() -> new NegocioException("Conta inválida"));

        if (Objects.nonNull(requisicao.getParcelado()) && requisicao.getParcelado()) {
            Transacao transacao = criaTransacaoParcelada(requisicao, conta);
            return new Response<>(transacao.getCodigo());
        } else if (Objects.nonNull(requisicao.getFixa()) && requisicao.getFixa()) {
            Transacao transacao = criaTransacaoFixa(requisicao, conta);
            return new Response<>(transacao.getCodigo());
        } else {
            Transacao transacao = criaTransacaoSimples(requisicao, conta);
            return new Response<>(transacao.getCodigo());
        }
    }

    private Transacao criaTransacaoSimples(CadastraTransacaoContaRequest requisicao, Conta conta) {
        Transacao transacao = Transacao.criaTransacao(requisicao.getDescricao(), requisicao.getValor(), conta,
                requisicao.getTipo(), requisicao.getEfetivada(), requisicao.getDataVencimento());

        transacaoRepository.save(transacao);

        if (transacao.getEfetivada()) {
            conta.sensibilizaSaldo(transacao);
        }
        return transacao;
    }

    private Transacao criaTransacaoFixa(CadastraTransacaoContaRequest requisicao, Conta conta) {
        TransacaoFixa transacaoFixa = TransacaoFixa.criaTransacaoFixa(conta, requisicao.getValor(),
                requisicao.getDataVencimento(), requisicao.getDescricao(), requisicao.getTipo());

        Transacao transacao = Transacao.criaTransacao(requisicao.getDescricao(), requisicao.getValor(), conta,
                requisicao.getTipo(), requisicao.getEfetivada(), requisicao.getDataVencimento(), transacaoFixa);

        transacaoFixaRepository.save(transacaoFixa);
        transacaoRepository.save(transacao);

        if (transacao.getEfetivada()) {
            conta.sensibilizaSaldo(transacao);
        }

        return transacao;
    }

    private Transacao criaTransacaoParcelada(CadastraTransacaoContaRequest requisicao, Conta conta) {
        TransacaoParcelada transacaoParcelada = TransacaoParcelada.criaTransacaoParcelada(
                requisicao.getNumeroParcelaInicio(), requisicao.getNumeroParcelaFim(), requisicao.getValor());

        List<Transacao> parcelas = new ArrayList<>();
        LocalDate dataVencimento = requisicao.getDataVencimento();
        for (int i = transacaoParcelada.getNumeroParcelaInicial(); i <= transacaoParcelada.getNumeroParcelaFinal(); i++) {
            boolean parcelaEfetivada = requisicao.getEfetivada() && i == transacaoParcelada.getNumeroParcelaInicial();
            Transacao transacao = Transacao.criaTransacao(requisicao.getDescricao(), requisicao.getValor(), conta,
                    requisicao.getTipo(), parcelaEfetivada, dataVencimento,
                    transacaoParcelada, String.format("%d/%d", i, transacaoParcelada.getNumeroParcelaFinal()));

            dataVencimento = dataVencimento.plusMonths(1);

            if (parcelaEfetivada) {
                conta.sensibilizaSaldo(transacao);
            }
            parcelas.add(transacao);
        }

        transacaoParceladaRepository.save(transacaoParcelada);
        transacaoRepository.saveAll(parcelas);

        return parcelas.getFirst();
    }

}
