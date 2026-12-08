package models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Propriedade {

    private String nome;
    private BigDecimal valorCompra;
    private BigDecimal valorAluguel;
    private Jogador proprietario;
    private List<Construcao> construcoes;
    private RegraAluguel regraAluguel;
    private RegraVenda regraVenda;

    public Propriedade(String nome, BigDecimal valorCompra, BigDecimal valorAluguel) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }
        if (valorCompra == null ||valorCompra.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor de compra inválido.");
        }
        if (valorAluguel == null || valorAluguel.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor de aluguel inválido.");
        }
        this.nome = nome;
        this.valorCompra = valorCompra;
        this.valorAluguel = valorAluguel;
        this.construcoes = new ArrayList<>();
        this.regraAluguel = new AluguelComum();
        this.regraVenda = new VendaComum();
    }

    //esta disponivel
    public boolean estaDisponivel() {
        return proprietario == null;
    }
    //transferir para algum outro jogador
    public void transferirPara(Jogador novoProprietario) {
        if (novoProprietario == null) {
            throw new IllegalArgumentException("Proprietário inválido.");
        }

        if (proprietario != null) {
            proprietario.removerPropriedade(this);
        }

        proprietario = novoProprietario;
        novoProprietario.adicionarPropriedade(this);
    }
    //devolver ao banco
    public void devolverAoBanco() {
        if (proprietario != null) {
            proprietario.removerPropriedade(this);
            proprietario = null;
        }
    }

    //calculos de aluguel ou venda
    public BigDecimal calcularAluguel() {
        return regraAluguel.calcularAluguel(this);
    }

    public BigDecimal calcularValorVenda() {
        return regraVenda.calcularValorVenda(this);
    }

    public void adicionarConstrucao(Construcao construcao) {
        if (construcao == null) {
            throw new IllegalArgumentException("Construção inválida.");
        }
        construcoes.add(construcao);
    }
    //definições de regras tanto de aluguel como de venda
    public void definirPoliticaAluguel(RegraAluguel politica) {
        if (politica == null) {
            throw new IllegalArgumentException("Política inválida.");
        }
        this.regraAluguel = politica;
    }
    public void definirPoliticaVenda(RegraVenda politica) {
        if (politica == null) {
            throw new IllegalArgumentException("Política inválida.");
        }
        this.regraVenda = politica;
    }

    //gets sets
    public String getNome() {
        return nome;
    }

    public BigDecimal getValorCompra() {
        return valorCompra;
    }

    public BigDecimal getValorAluguel() {
        return valorAluguel;
    }

    public Jogador getProprietario() {
        return proprietario;
    }

    public List<Construcao> getConstrucoes() {
        return Collections.unmodifiableList(construcoes);
    }
}
