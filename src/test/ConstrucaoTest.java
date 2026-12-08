import models.Construcao;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ConstrucaoTest {

    @Test
    void deveCriarConstrucaoComDadosCorretos() {

        Construcao construcao = new Construcao(
                "Casa",
                new BigDecimal("150.00"),
                new BigDecimal("25.00")
        );

        assertEquals("Casa", construcao.getNome());

        assertEquals(
                new BigDecimal("150.00"),
                construcao.getValor()
        );

        assertEquals(
                new BigDecimal("25.00"),
                construcao.getAdicionalAluguel()
        );
    }

    @Test
    void naoDeveCriarConstrucaoComNomeVazio() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Construcao(
                        "",
                        new BigDecimal("150.00"),
                        new BigDecimal("25.00")
                )
        );
    }

    @Test
    void naoDeveCriarConstrucaoComValorNegativo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Construcao(
                        "Casa",
                        new BigDecimal("-150.00"),
                        new BigDecimal("25.00")
                )
        );
    }

    @Test
    void naoDeveCriarConstrucaoComAdicionalNegativo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Construcao(
                        "Casa",
                        new BigDecimal("150.00"),
                        new BigDecimal("-25.00")
                )
        );
    }
}