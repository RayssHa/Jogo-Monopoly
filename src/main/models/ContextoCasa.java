package models;

import java.math.BigDecimal;

public interface ContextoCasa {
    void receberRecompensa(Jogador jogador, BigDecimal valor);
    void cobrar(Jogador jogador, BigDecimal valor);
    void oferecerCompra(Jogador jogador, Propriedade propriedade);
    void comprarCarta(Jogador jogador);
    void enviarParaPrisao(Jogador jogador);
    void cobrarAluguel(Jogador visitante, Propriedade propriedade);
}
