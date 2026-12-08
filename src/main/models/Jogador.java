package models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private String nome;
    private String personagem;
    private BigDecimal saldo;
    private int posicao;
    private EstadoJogador estado;
    private List<Propriedade> propriedades;


    public Jogador(String nome, String personagem, BigDecimal saldo) {
        this.nome = nome;
        this.personagem = personagem;
        this.saldo = saldo;
        //sempre inicializa na posição 0, estado ativo, e com uma lista vazia onde vai colocar suas propriedades
        this.posicao = 0;
        this.estado = new EstadoAtivo();
        this.propriedades = new ArrayList<>();
    }

    //se mover nas casas
    public void mover(int quantidadeCasas, int totalCasas) {
        if (quantidadeCasas < 0 || totalCasas <= 0) {
            throw new IllegalArgumentException("Movimento inválido.");
        }
        posicao = (posicao + quantidadeCasas) % totalCasas;
    }

     //receber dinheiro
     public void receberDinheiro(BigDecimal valor) {
         if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
             throw new IllegalArgumentException("Valor inválido....");
         }
         saldo = saldo.add(valor);
     }

     //pagar algum valor

    public void pagarDinheiro(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor inválido.");
        }
        if (saldo.compareTo(valor) < 0) {
            throw new IllegalStateException("Saldo insuficiente.");
        }
        saldo = saldo.subtract(valor);
    }

    //adicionar propriedade
    public void adicionarPropriedade(Propriedade propriedade) {
        if (propriedade == null) {
            throw new IllegalArgumentException("Propriedade inválida.");
        }
        if (!propriedades.contains(propriedade)) {
            propriedades.add(propriedade);
        }
    }

    //remover propriedade
    public void removerPropriedade(Propriedade propriedade) {
        propriedades.remove(propriedade);
    }

    //mudar de estado
    public void alterarEstado(EstadoJogador novoEstado) {
        if (novoEstado == null) {
            throw new IllegalArgumentException("Estado inválido.");
        }
        this.estado = novoEstado;
    }
    //jogar
    public void jogar() {
        estado.jogar(this);
    }
    //validações de jogo e propriedade se podem jogar ou comprar propriedade
    public boolean podeJogar() {
        return estado.podeJogar();
    }

    public boolean podeComprarPropriedade() {
        return estado.podeComprarPropriedade();
    }

    public boolean podeNegociar() {
        return estado.podeNegociar();
    }

    //gets e sets


    public String getNome() {
        return nome;
    }

    public List<Propriedade> getPropriedades() {
        return propriedades;
    }

    public EstadoJogador getEstado() {
        return estado;
    }

    public int getPosicao() {
        return posicao;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public String getPersonagem() {
        return personagem;
    }
    public boolean podeConstruir() { return estado.podeConstruir();}
}
