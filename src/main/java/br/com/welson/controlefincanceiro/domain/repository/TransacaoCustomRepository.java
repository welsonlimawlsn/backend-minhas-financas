package br.com.welson.controlefincanceiro.domain.repository;

import br.com.welson.controlefincanceiro.domain.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Repository
public interface TransacaoCustomRepository {

    List<Transacao> lista(Map<String, Object> filtros);

}
