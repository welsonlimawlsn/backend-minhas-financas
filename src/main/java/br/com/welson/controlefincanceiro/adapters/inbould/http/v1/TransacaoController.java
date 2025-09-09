package br.com.welson.controlefincanceiro.adapters.inbould.http.v1;

import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.application.usecase.transacao.TransacaoDTO;
import br.com.welson.controlefincanceiro.application.usecase.transacao.atualizatransacao.AtualizaTransacaoRequest;
import br.com.welson.controlefincanceiro.application.usecase.transacao.atualizatransacao.AtualizaTransacaoUseCase;
import br.com.welson.controlefincanceiro.application.usecase.transacao.cadastratransacaoconta.CadastraTransacaoContaRequest;
import br.com.welson.controlefincanceiro.application.usecase.transacao.cadastratransacaoconta.CadastraTransacaoContaUseCase;
import br.com.welson.controlefincanceiro.application.usecase.transacao.excluitransacao.ExcluiTransacaoRequest;
import br.com.welson.controlefincanceiro.application.usecase.transacao.excluitransacao.ExcluiTransacaoUseCase;
import br.com.welson.controlefincanceiro.application.usecase.transacao.listatransacoesporconta.ListaTransacaoPorContaRequest;
import br.com.welson.controlefincanceiro.application.usecase.transacao.listatransacoesporconta.ListaTransacaoPorContaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(TransacaoController.TRANSACAO_PATH)
@RequiredArgsConstructor
public class TransacaoController {

    public static final String TRANSACAO_PATH = "v1/transacao";

    private final AtualizaTransacaoUseCase atualizaTransacaoUseCase;

    private final CadastraTransacaoContaUseCase cadastraTransacaoContaUseCase;

    private final ListaTransacaoPorContaUseCase listaTransacaoPorContaUseCase;

    private final ExcluiTransacaoUseCase excluiTransacaoUseCase;

    @PostMapping
    public ResponseEntity<?> cadastraTransacaoConta(@RequestBody CadastraTransacaoContaRequest request) {
        Response<UUID> response = cadastraTransacaoContaUseCase.execute(request);

        return ResponseEntity.created(URI.create(TRANSACAO_PATH + "/" + response.getData())).build();
    }

    @GetMapping
    public ResponseEntity<?> listaTransacao(@ModelAttribute ListaTransacaoPorContaRequest request) {
        Response<List<TransacaoDTO>> response = listaTransacaoPorContaUseCase.execute(request);

        return ResponseEntity.ok(response);
    }

    @PutMapping
    public ResponseEntity<?> atualizaTransacao(@RequestBody AtualizaTransacaoRequest request) {
        Response<TransacaoDTO> execute = atualizaTransacaoUseCase.execute(request);

        return ResponseEntity.ok(execute);
    }

    @DeleteMapping("{codigo}")
    public ResponseEntity<?> excluiTransacao(@PathVariable UUID codigo,
                                             @RequestParam(required = false) ExcluiTransacaoRequest.TipoExclusaoTransacao tipoExclusao) {
        excluiTransacaoUseCase.execute(ExcluiTransacaoRequest.builder()
                .codigo(codigo)
                .tipoExclusao(tipoExclusao)
                .build());

        return ResponseEntity.noContent().build();
    }

}
