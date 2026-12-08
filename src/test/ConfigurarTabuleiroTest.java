import models.Tabuleiro;
import org.junit.jupiter.api.Test;
import services.ConfigurarTabuleiro;

import static org.junit.jupiter.api.Assertions.*;

class ConfigurarTabuleiroTest {

    @Test
    void deveCriarTabuleiroComDozeCasas() {

        Tabuleiro tabuleiro = ConfigurarTabuleiro.criarTabuleiro();

        assertNotNull(tabuleiro);
        assertEquals(12, tabuleiro.getCasas().size());
    }
}