package br.com.welson.controlefincanceiro.domain.repository;

import br.com.welson.controlefincanceiro.domain.model.QConta;
import br.com.welson.controlefincanceiro.domain.model.QTransacao;
import br.com.welson.controlefincanceiro.domain.model.TipoTransacao;
import br.com.welson.controlefincanceiro.domain.repository.ContaCustomRepository;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

public class ContaCustomRepositoryImpl implements ContaCustomRepository {

    private final JPAQueryFactory queryFactory;

    private final EntityManager entityManager;

    private final QConta c = QConta.conta;

    private final QTransacao t = QTransacao.transacao;

    public ContaCustomRepositoryImpl(JPAQueryFactory queryFactory, EntityManager entityManager) {
        this.queryFactory = queryFactory;
        this.entityManager = entityManager;
    }

    @Override
    public Map<UUID, BigDecimal> getSaldoPrevistoPorConta(LocalDate dataFim) {
        Query query = entityManager.createQuery("select t.conta.id, sum(" +
                "case " +
                "when t.tipo = br.com.welson.controlefincanceiro.domain.model.TipoTransacao.RECEITA then t.valor " +
                "when t.tipo = br.com.welson.controlefincanceiro.domain.model.TipoTransacao.DESPESA then t.valor * -1 end) " +
                "from Transacao t " +
                "where t.dataVencimento <= :dataFim and t.efetivada = false " +
                "group by t.conta.id");

        query.setParameter("dataFim", dataFim);

        List<Object[]> resultList = query.getResultList();

        Map<UUID, BigDecimal> resultMap = new HashMap<>();

        for (Object[] row : resultList) {
            UUID contaId = (UUID) row[0];
            BigDecimal soma = (BigDecimal) row[1];
            resultMap.put(contaId, soma);
        }

        return resultMap;
    }

    @Override
    public BigDecimal getSaldoPrevistoConta(UUID codigo, LocalDate dataFim) {
        TypedQuery<BigDecimal> query = entityManager.createQuery("select sum(" +
                " case" +
                " when t.tipo = br.com.welson.controlefincanceiro.domain.model.TipoTransacao.RECEITA then t.valor" +
                " when t.tipo = br.com.welson.controlefincanceiro.domain.model.TipoTransacao.DESPESA then t.valor * -1 end)" +
                " from Transacao t where t.conta.codigo = :codigo and t.dataVencimento <= :dataFim", BigDecimal.class);

        query.setParameter("codigo", codigo);
        query.setParameter("dataFim", dataFim);

        return query.getSingleResult();
    }

}
