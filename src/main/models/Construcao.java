package models;

import java.math.BigDecimal;

public class Construcao {

    private String nome;
    private BigDecimal valor;
    private BigDecimal adicionalAluguel;

    //costrutos

    public Construcao(String nome, BigDecimal valor, BigDecimal adicionalAluguel) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor inválido.");
        }
        if (adicionalAluguel == null ||
                adicionalAluguel.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Adicional inválido.");
        }
        this.nome = nome;
        this.valor = valor;
        this.adicionalAluguel = adicionalAluguel;

    }

    //gets

    public String getNome() {
        return nome;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public BigDecimal getAdicionalAluguel() {
        return adicionalAluguel;
    }
}
