import models.*;
import org.junit.jupiter.api.Test;
import services.FalenciaService;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FalenciaServiceTest {

    @Test
    void deveQuitarDividaQuandoJogadorPossuiSaldoSuficiente() {

        Jogador ana = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Divida divida = new Divida(
                ana, null, new BigDecimal("700")
        );

        FalenciaService service = new FalenciaService(new Banco());

        boolean resultado = service.resolver(
                divida, Collections.emptyList()
        );

        assertTrue(resultado);
        assertTrue(divida.estaQuitada());

        assertEquals(
                0,
                new BigDecimal("300").compareTo(ana.getSaldo())
        );
    }

    @Test
    void deveVenderPropriedadeEQuitarDivida() {

        Jogador ana = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("300")
        );

        Propriedade propriedade = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(ana);

        Divida divida = new Divida(
                ana, null, new BigDecimal("700")
        );

        FalenciaService service = new FalenciaService(new Banco());

        boolean resultado = service.resolver(
                divida, List.of(propriedade)
        );

        assertTrue(resultado);
        assertTrue(divida.estaQuitada());

        // Recebeu R$ 500,00 pela venda e pagou R$ 700,00.
        assertEquals(
                0,
                new BigDecimal("100").compareTo(ana.getSaldo())
        );

        // A propriedade voltou para o banco.
        assertNull(propriedade.getProprietario());
    }

    @Test
    void deveDeclararFalenciaQuandoVendaNaoForSuficiente() {

        Jogador ana = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("100")
        );

        Propriedade propriedade = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(ana);

        Divida divida = new Divida(
                ana, null, new BigDecimal("1000")
        );

        FalenciaService service = new FalenciaService(new Banco());

        boolean resultado = service.resolver(
                divida, List.of(propriedade)
        );

        assertFalse(resultado);
        assertFalse(divida.estaQuitada());

        assertInstanceOf(EstadoFalido.class, ana.getEstado());

        // O saldo aumentou com a venda, mas não foi suficiente.
        assertEquals(
                0,
                new BigDecimal("600").compareTo(ana.getSaldo())
        );
    }

    @Test
    void naoDeveVenderPropriedadeDeOutroJogador() {

        Jogador ana = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("100")
        );

        Jogador bruno = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        Propriedade propriedade = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(bruno);

        Divida divida = new Divida(
                ana, null, new BigDecimal("700")
        );

        FalenciaService service = new FalenciaService(new Banco());

        assertThrows(
                IllegalStateException.class,
                () -> service.resolver(divida, List.of(propriedade))
        );

        // A propriedade continua pertencendo a Bruno.
        assertSame(bruno, propriedade.getProprietario());

        // Ana não teve seu saldo alterado.
        assertEquals(
                0,
                new BigDecimal("100").compareTo(ana.getSaldo())
        );
    }
}