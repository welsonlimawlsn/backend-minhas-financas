package br.com.welson.controlefincanceiro.application.usecase.conta.ajustasaldoconta;

import br.com.welson.controlefincanceiro.application.service.ContaService;
import br.com.welson.controlefincanceiro.application.usecase.AbstractUseCase;
import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import br.com.welson.controlefincanceiro.domain.model.Conta;
import br.com.welson.controlefincanceiro.domain.model.TipoTransacao;
import br.com.welson.controlefincanceiro.domain.model.Transacao;
import br.com.welson.controlefincanceiro.domain.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AjustaSaldoAtualContaUseCase extends AbstractUseCase<AjustaSaldoAtualContaRequest, Response<UUID>> {

    private final ContaService contaService;

    private final TransacaoRepository transacaoRepository;

    @Override
    protected Response<UUID> processaUseCase(AjustaSaldoAtualContaRequest requisicao) {
        Conta conta = contaService.buscaContaPorCodigo(requisicao.getCodigoConta())
                .orElseThrow(() -> new NegocioException("Conta não encontrada"));

        BigDecimal valorTransacaoAjuste = requisicao.getNovoSaldo().subtract(conta.getSaldo());

        Transacao transacaoAjuste = Transacao.criaTransacao("Ajuste saldo da conta", valorTransacaoAjuste.abs(), conta, isDespesaOuReceita(valorTransacaoAjuste), true, LocalDate.now());

        conta.sensibilizaSaldo(transacaoAjuste);
        
        transacaoRepository.save(transacaoAjuste);

        return new Response<>(transacaoAjuste.getCodigo());
    }

    private TipoTransacao isDespesaOuReceita(BigDecimal valorTransacaoAjuste) {
        return valorTransacaoAjuste.signum() < 0 ? TipoTransacao.DESPESA : TipoTransacao.RECEITA;
    }

}
