import models.Casa;
import models.CasaDescanso;
import models.CasaPrisao;
import models.Tabuleiro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TabuleiroTest {

    private Tabuleiro tabuleiro;

    @BeforeEach
    void setUp() {
        tabuleiro = new Tabuleiro();
    }

    @Test
    void deveIniciarSemCasas() {
        assertEquals(0, tabuleiro.quantidadeCasas());
    }

    @Test
    void deveAdicionarCasa() {

        Casa casa = new CasaDescanso(0);

        tabuleiro.adicionarCasa(casa);

        assertEquals(1, tabuleiro.quantidadeCasas());
    }

    @Test
    void deveObterCasaPelaPosicao() {

        Casa casa = new CasaDescanso(0);

        tabuleiro.adicionarCasa(casa);

        assertEquals(casa, tabuleiro.obterCasa(0));
    }

    @Test
    void deveAdicionarCasasEmOrdem() {

        Casa casa1 = new CasaDescanso(0);
        Casa casa2 = new CasaPrisao(1);

        tabuleiro.adicionarCasa(casa1);
        tabuleiro.adicionarCasa(casa2);

        assertEquals(2, tabuleiro.quantidadeCasas());
        assertEquals(casa1, tabuleiro.obterCasa(0));
        assertEquals(casa2, tabuleiro.obterCasa(1));
    }

    @Test
    void naoDeveAdicionarCasaForaDaOrdem() {

        Casa casa = new CasaDescanso(2);

        assertThrows(
                IllegalArgumentException.class,
                () -> tabuleiro.adicionarCasa(casa)
        );
    }

    @Test
    void naoDeveObterPosicaoInexistente() {

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> tabuleiro.obterCasa(0)
        );
    }

    @Test
    void naoDevePermitirAlterarListaDeCasasPeloGetter() {

        tabuleiro.adicionarCasa(new CasaDescanso(0));

        assertThrows(
                UnsupportedOperationException.class,
                () -> tabuleiro.getCasas().clear()
        );
    }
}