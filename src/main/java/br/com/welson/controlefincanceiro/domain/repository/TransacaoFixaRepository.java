package br.com.welson.controlefincanceiro.domain.repository;

import br.com.welson.controlefincanceiro.domain.model.TransacaoFixa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TransacaoFixaRepository extends JpaRepository<TransacaoFixa, UUID> {

}
