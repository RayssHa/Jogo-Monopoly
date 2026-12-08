package models;

public interface EstadoJogador {

    void jogar(Jogador jogador);
    boolean podeJogar();
    boolean podeComprarPropriedade();
    boolean podeNegociar();
    String getDescricao();
    boolean podeConstruir();
}
