package models;

import java.math.BigDecimal;

public class Divida {

    private Jogador devedor;
    private Jogador credor;
    private BigDecimal valor;
    private boolean quitada;

    public Divida(Jogador devedor, Jogador credor, BigDecimal valor) {
        if (devedor == null || valor == null ||
                valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Dados da dívida inválidos.");
        }
        this.devedor = devedor;
        this.credor = credor;
        this.valor = valor;
        this.quitada = false;
    }

    public void quitar() {
        if (quitada) {
            throw new IllegalStateException("A dívida já foi quitada.");
        }

        devedor.pagarDinheiro(valor);

        if (credor != null) {
            credor.receberDinheiro(valor);
        }

        quitada = true;
    }

    public boolean estaQuitada() {
        return quitada;
    }

    public Jogador getDevedor() {
        return devedor;
    }

    public Jogador getCredor() {
        return credor;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
