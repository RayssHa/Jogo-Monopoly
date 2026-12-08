import models.EstadoFalido;
import models.GerenciadorTurno;
import models.Jogador;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class GerenciadorTurnoTest {

    @Test
    void deveRetornarPrimeiroJogador() {
        Jogador ana = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador bruno = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        GerenciadorTurno gerenciador =
                new GerenciadorTurno(Arrays.asList(ana, bruno));

        assertEquals(ana, gerenciador.getJogadorAtual());
    }

    @Test
    void deveAvancarParaProximoJogador() {
        Jogador ana = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador bruno = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        GerenciadorTurno gerenciador =
                new GerenciadorTurno(Arrays.asList(ana, bruno));

        gerenciador.avancarTurno();

        assertEquals(bruno, gerenciador.getJogadorAtual());
    }

    @Test
    void devePularJogadorFalido() {
        Jogador ana = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador bruno = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        Jogador carlos = new Jogador(
                "Carlos", "Personagem 3", new BigDecimal("1000")
        );

        bruno.alterarEstado(new EstadoFalido());

        GerenciadorTurno gerenciador =
                new GerenciadorTurno(
                        Arrays.asList(ana, bruno, carlos)
                );

        gerenciador.avancarTurno();

        assertEquals(carlos, gerenciador.getJogadorAtual());
    }

    @Test
    void naoDeveCriarGerenciadorSemJogadores() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new GerenciadorTurno(Arrays.asList())
        );
    }
}