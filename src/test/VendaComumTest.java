import models.Propriedade;
import models.RegraVenda;
import models.VendaComum;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class VendaComumTest {
    @Test
    void deveCalcularVendaPorCinquentaPorCentoDoValorDeCompra() {

        Propriedade propriedade = new Propriedade(
                "Rua Central",
                new BigDecimal("400.00"),
                new BigDecimal("40.00")
        );

        RegraVenda politica = new VendaComum();

        BigDecimal valorVenda =
                politica.calcularValorVenda(propriedade);

        assertEquals(
                new BigDecimal("200.0000"),
                valorVenda
        );
    }

    @Test
    void deveCalcularVendaDeValorComCentavos() {

        Propriedade propriedade = new Propriedade(
                "Rua das Flores",
                new BigDecimal("125.00"),
                new BigDecimal("15.00")
        );

        RegraVenda politica = new VendaComum();

        BigDecimal valorVenda =
                politica.calcularValorVenda(propriedade);

        assertEquals(
                new BigDecimal("62.5000"),
                valorVenda
        );
    }

    @Test
    void naoDeveCalcularVendaComPropriedadeNula() {

        VendaComum regra = new VendaComum();

        assertThrows(
                IllegalArgumentException.class,
                () -> regra.calcularValorVenda(null)
        );
    }
}