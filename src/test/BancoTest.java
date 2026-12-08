import models.Banco;
import models.Jogador;
import models.Propriedade;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BancoTest {

    @Test
    void deveRecomprarPropriedadePorMetadeDoValor() {

        Jogador jogador = new Jogador(
                "Rayssa",
                "Empresaria",
                new BigDecimal("2000")
        );

        Propriedade propriedade = new Propriedade(
                "Rua das Flores",
                new BigDecimal("2000"),
                new BigDecimal("150")
        );

        propriedade.transferirPara(jogador);

        Banco banco = new Banco();

        BigDecimal valorRecebido =
                banco.recomprarPropriedade(jogador, propriedade);

        assertEquals(
                0,
                valorRecebido.compareTo(new BigDecimal("1000"))
        );

        assertEquals(
                0,
                jogador.getSaldo().compareTo(new BigDecimal("3000"))
        );

        assertTrue(propriedade.estaDisponivel());

        assertFalse(jogador.getPropriedades().contains(propriedade));
    }

    @Test
    void naoDeveRecomprarPropriedadeDeOutroJogador() {

        Jogador proprietario = new Jogador(
                "José",
                "Policial",
                new BigDecimal("2000")
        );

        Jogador outroJogador = new Jogador(
                "Rayssa",
                "Empresaria",
                new BigDecimal("2000")
        );

        Propriedade propriedade = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(proprietario);

        Banco banco = new Banco();

        assertThrows(
                IllegalStateException.class,
                () -> banco.recomprarPropriedade(
                        outroJogador,
                        propriedade
                )
        );

        assertEquals(proprietario, propriedade.getProprietario());

        assertEquals(
                0,
                outroJogador.getSaldo().compareTo(new BigDecimal("2000"))
        );
    }

    @Test
    void naoDeveRecomprarPropriedadeSemProprietario() {

        Jogador jogador = new Jogador(
                "Rayssa",
                "Empresaria",
                new BigDecimal("2000")
        );

        Propriedade propriedade = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        Banco banco = new Banco();

        assertThrows(
                IllegalStateException.class,
                () -> banco.recomprarPropriedade(jogador, propriedade)
        );
    }
}