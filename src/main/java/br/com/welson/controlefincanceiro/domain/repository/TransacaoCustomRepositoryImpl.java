package br.com.welson.controlefincanceiro.domain.repository;

import br.com.welson.controlefincanceiro.domain.model.QTransacao;
import br.com.welson.controlefincanceiro.domain.model.Transacao;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

public class TransacaoCustomRepositoryImpl implements TransacaoCustomRepository {

    private final JPAQueryFactory jpaQueryFactory;

    private final QTransacao t = QTransacao.transacao;

    private final Map<String, Function<Object, BooleanExpression>> STRING_EXPRESSION_MAP;

    {
        STRING_EXPRESSION_MAP = new HashMap<>();

        STRING_EXPRESSION_MAP.put("codigoConta", obj -> t.conta.codigo.eq((UUID) obj));
        STRING_EXPRESSION_MAP.put("dataInicio", obj -> t.dataVencimento.goe((LocalDate) obj));
        STRING_EXPRESSION_MAP.put("dataFim", obj -> t.dataVencimento.loe((LocalDate) obj));
    }

    public TransacaoCustomRepositoryImpl(JPAQueryFactory jpaQueryFactory) {
        this.jpaQueryFactory = jpaQueryFactory;
    }

    @Override
    public List<Transacao> lista(Map<String, Object> filtros) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();

        filtros.forEach((s, o) -> {
            booleanBuilder.and(STRING_EXPRESSION_MAP.get(s).apply(o));
        });

        return jpaQueryFactory.selectFrom(t)
                .where(booleanBuilder)
                .orderBy(t.dataVencimento.asc(), t.nome.asc())
                .fetch();
    }

}
