import models.Dado;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DadoTest {

    @Test
    void deveCriarDadoComSeisLados() {

        Dado dado = new Dado();

        assertEquals(6, dado.getQuantidadeLados());
    }

    @Test
    void deveCriarDadoComQuantidadePersonalizadaDeLados() {

        Dado dado = new Dado(10);

        assertEquals(10, dado.getQuantidadeLados());
    }

    @Test
    void naoDeveCriarDadoComMenosDeDoisLados() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Dado(1)
        );
    }

    @Test
    void deveGerarResultadosDentroDosLimites() {

        Dado dado = new Dado();

        for (int i = 0; i < 1000; i++) {

            int resultado = dado.lancar();

            assertTrue(resultado >= 1);
            assertTrue(resultado <= 6);
        }
    }
}