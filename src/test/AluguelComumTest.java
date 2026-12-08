import models.AluguelComum;
import models.Construcao;
import models.Propriedade;
import models.RegraAluguel;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class AluguelComumTest {

    @Test
    void deveCalcularAluguelSemConstrucoes() {

        Propriedade propriedade = new Propriedade(
                "Rua A",
                new BigDecimal("300.00"),
                new BigDecimal("30.00")
        );

        RegraAluguel politica = new AluguelComum();

        assertEquals(
                new BigDecimal("30.00"),
                politica.calcularAluguel(propriedade)
        );
    }

    @Test
    void deveSomarAdicionalDasConstrucoesAoAluguel() {

        Propriedade propriedade = new Propriedade(
                "Rua B",
                new BigDecimal("500.00"),
                new BigDecimal("50.00")
        );

        Construcao casa1 = new Construcao(
                "Casa",
                new BigDecimal("100.00"),
                new BigDecimal("20.00")
        );

        Construcao casa2 = new Construcao(
                "Casa",
                new BigDecimal("100.00"),
                new BigDecimal("20.00")
        );

        propriedade.adicionarConstrucao(casa1);
        propriedade.adicionarConstrucao(casa2);

       RegraAluguel politica = new AluguelComum();

        assertEquals(
                new BigDecimal("90.00"),
                politica.calcularAluguel(propriedade)
        );
    }

    @Test
    void devePermitirTrocarPoliticaDeAluguel() {

        Propriedade propriedade = new Propriedade(
                "Rua C",
                new BigDecimal("500.00"),
                new BigDecimal("50.00")
        );

        RegraAluguel politicaAlternativa = p ->
                p.getValorAluguel().multiply(new BigDecimal("2"));

        propriedade.definirPoliticaAluguel(politicaAlternativa);

        assertEquals(
                new BigDecimal("100.00"),
                propriedade.calcularAluguel()
        );
    }

}