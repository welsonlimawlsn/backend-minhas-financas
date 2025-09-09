package br.com.welson.controlefincanceiro.domain.repository;

import br.com.welson.controlefincanceiro.domain.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ContaRepository extends JpaRepository<Conta, UUID>, QuerydslPredicateExecutor<Conta>, ContaCustomRepository {

}
