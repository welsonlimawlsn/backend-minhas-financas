package br.com.welson.controlefincanceiro.domain.model;

import br.com.welson.controlefincanceiro.domain.exception.NegocioException;
import jakarta.persistence.AttributeConverter;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public enum TipoTransacao {

    RECEITA(1, "Receita"),
    DESPESA(2, "Despesa");

    private Integer codigo;

    private String descricao;

    private static final Map<Integer, TipoTransacao> TIPO_TRANSACAO_MAP;

    static {
        TIPO_TRANSACAO_MAP = Arrays.stream(TipoTransacao.values())
                .collect(Collectors.toMap(TipoTransacao::getCodigo, tipoTransacao -> tipoTransacao));
    }

    TipoTransacao(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static TipoTransacao getTipoTransacaoPorCodigo(Integer codigo) {
        TipoTransacao tipoTransacao = TIPO_TRANSACAO_MAP.get(codigo);

        if (Objects.isNull(tipoTransacao)) {
            throw new NegocioException("Código do tipo de transação é invalido");
        }
        return tipoTransacao;
    }

    static class TipoTransacaoConverter implements AttributeConverter<TipoTransacao, Integer> {

        @Override
        public Integer convertToDatabaseColumn(TipoTransacao attribute) {
            return attribute.getCodigo();
        }

        @Override
        public TipoTransacao convertToEntityAttribute(Integer dbData) {
            return TipoTransacao.getTipoTransacaoPorCodigo(dbData);
        }

    }

}
