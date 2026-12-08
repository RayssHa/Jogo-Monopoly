package models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Transacao {
    private BigDecimal valor;
    private LocalDateTime data;
    private String descricao;

    public Transacao(BigDecimal valor, String descricao) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor inválido.");
        }

        this.valor = valor;
        this.descricao = descricao;
        this.data = LocalDateTime.now();
    }

    public abstract String getTipo();

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public String getDescricao() {
        return descricao;
    }
}
