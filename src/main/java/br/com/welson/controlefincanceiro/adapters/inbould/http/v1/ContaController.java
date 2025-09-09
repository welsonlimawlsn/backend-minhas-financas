package br.com.welson.controlefincanceiro.adapters.inbould.http.v1;

import br.com.welson.controlefincanceiro.application.usecase.Response;
import br.com.welson.controlefincanceiro.application.usecase.conta.ContaDTO;
import br.com.welson.controlefincanceiro.application.usecase.conta.ajustasaldoconta.AjustaSaldoAtualContaRequest;
import br.com.welson.controlefincanceiro.application.usecase.conta.ajustasaldoconta.AjustaSaldoAtualContaUseCase;
import br.com.welson.controlefincanceiro.application.usecase.conta.buscaporcodigo.BuscaContaPorCodigoRequest;
import br.com.welson.controlefincanceiro.application.usecase.conta.buscaporcodigo.BuscaContaPorCodigoUserCase;
import br.com.welson.controlefincanceiro.application.usecase.conta.cadastranovaconta.CadastraNovaContaRequest;
import br.com.welson.controlefincanceiro.application.usecase.conta.cadastranovaconta.CadastraNovaContaUseCase;
import br.com.welson.controlefincanceiro.application.usecase.conta.listacontas.ListaContasRequest;
import br.com.welson.controlefincanceiro.application.usecase.conta.listacontas.ListaContasUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(ContaController.CONTA_PATH)
@RequiredArgsConstructor
public class ContaController {

    public static final String CONTA_PATH = "v1/conta";

    private final CadastraNovaContaUseCase cadastraNovaContaUseCase;

    private final ListaContasUseCase listaContasUseCase;

    private final BuscaContaPorCodigoUserCase buscaContaPorCodigoUserCase;

    private final AjustaSaldoAtualContaUseCase ajustaSaldoAtualContaUseCase;

    @PostMapping
    public ResponseEntity<?> cadastraNovaConta(@RequestBody CadastraNovaContaRequest request) {
        Response<UUID> response = this.cadastraNovaContaUseCase.execute(request);

        return ResponseEntity.created(URI.create(CONTA_PATH + "/" + response.getData())).build();
    }

    @GetMapping
    public ResponseEntity<?> listaContas(@ModelAttribute ListaContasRequest listaContasRequest) {
        Response<List<ContaDTO>> response = this.listaContasUseCase.execute(listaContasRequest);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<?> buscaContaPorCodigo(@PathVariable UUID codigo, @RequestParam LocalDate dataFim) {
        Response<ContaDTO> response = this.buscaContaPorCodigoUserCase.execute(BuscaContaPorCodigoRequest.builder()
                .codigo(codigo)
                .dataFim(dataFim)
                .build());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/saldo")
    public ResponseEntity<Void> ajustaSaldoConta(@RequestBody AjustaSaldoAtualContaRequest request) {
        Response<UUID> response = this.ajustaSaldoAtualContaUseCase.execute(request);

        return ResponseEntity.ok().build();
    }

}
