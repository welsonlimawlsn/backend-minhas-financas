package br.com.welson.controlefincanceiro.application.usecase;

import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
public abstract class AbstractUseCase<REQ extends Request, RESP extends Response<?>> {

    @Transactional
    public RESP execute(REQ requisicao) {
        return processaUseCase(requisicao);
    }

    protected abstract RESP processaUseCase(REQ requisicao);

}
