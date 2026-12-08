
import models.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartaTest {

    private ContextoCasa criarContextoDeTeste() {
        return new ContextoCasa() {

            @Override
            public void receberRecompensa(Jogador jogador, BigDecimal valor) {
                jogador.receberDinheiro(valor);
            }

            @Override
            public void cobrar(Jogador jogador, BigDecimal valor) {
                jogador.pagarDinheiro(valor);
            }

            @Override
            public void oferecerCompra(Jogador jogador, Propriedade propriedade) {
            }

            @Override
            public void comprarCarta(Jogador jogador) {
            }

            @Override
            public void enviarParaPrisao(Jogador jogador) {
            }

            @Override
            public void cobrarAluguel(Jogador visitante, Propriedade propriedade) {
            }
        };
    }

    @Test
    void deveReceberDinheiroAoExecutarCarta() {
        Jogador jogador = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Carta carta = new Carta(
                "Receba R$ 500,00.",
                new EfeitoReceberDinheiro(new BigDecimal("500"))
        );

        ContextoCasa contexto = criarContextoDeTeste();

        carta.executar(jogador, contexto);

        assertEquals(
                0,
                new BigDecimal("1500").compareTo(jogador.getSaldo())
        );
    }

    @Test
    void devePagarDinheiroAoExecutarCarta() {
        Jogador jogador = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Carta carta = new Carta(
                "Pague R$ 200,00.",
                new EfeitoPagarDinheiro(new BigDecimal("200"))
        );

        ContextoCasa contexto = criarContextoDeTeste();

        carta.executar(jogador, contexto);

        assertEquals(
                0,
                new BigDecimal("800").compareTo(jogador.getSaldo())
        );
    }

    @Test
    void deveMoverJogadorAoExecutarCarta() {
        Jogador jogador = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        // Jogador começa na posição 3.
        jogador.mover(0, 20);
        jogador.mover(3, 20);

        Carta carta = new Carta(
                "Avance até a posição 9.",
                new EfeitoMoverJogador(9, 20)
        );

        ContextoCasa contexto = criarContextoDeTeste();

        carta.executar(jogador, contexto);

        assertEquals(9, jogador.getPosicao());
    }
}
