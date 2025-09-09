package br.com.welson.controlefincanceiro.domain.repository;

import br.com.welson.controlefincanceiro.domain.model.Transacao;
import br.com.welson.controlefincanceiro.domain.model.TransacaoParcelada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, UUID>, TransacaoCustomRepository {

    Integer countAllByTransacaoParcelada(TransacaoParcelada transacaoParcelada);

}
