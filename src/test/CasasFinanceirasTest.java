import models.*;
import org.junit.jupiter.api.Test;
import services.ContextoCasaTerminal;
import services.PropriedadeService;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CasasFinanceirasTest {

    @Test
    void casaInicialDeveEntregarRecompensa() {
        Jogador jogador = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        ContextoCasa contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new java.util.Scanner("")
        );

        CasaInicial casa = new CasaInicial(
                0, new BigDecimal("200")
        );

        casa.executarAcao(jogador, contexto);

        assertEquals(
                0,
                new BigDecimal("1200").compareTo(jogador.getSaldo())
        );
    }

    @Test
    void casaImpostoDeveCobrarValorConfigurado() {
        Jogador jogador = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        ContextoCasa contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new java.util.Scanner("")
        );

        CasaImposto casa = new CasaImposto(
                "Imposto", 3, new BigDecimal("200")
        );

        casa.executarAcao(jogador, contexto);

        assertEquals(
                0,
                new BigDecimal("800").compareTo(jogador.getSaldo())
        );
    }

    @Test
    void casaPropriedadeDeveCobrarAluguelDoOutroJogador() {
        Jogador proprietario = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador visitante = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        Propriedade propriedade = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(proprietario);

        ContextoCasa contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new java.util.Scanner("")
        );

        CasaPropriedade casa = new CasaPropriedade(
                "Avenida Brasil", 1, propriedade
        );

        casa.executarAcao(visitante, contexto);

        assertEquals(
                0,
                new BigDecimal("900").compareTo(visitante.getSaldo())
        );

        assertEquals(
                0,
                new BigDecimal("1100").compareTo(proprietario.getSaldo())
        );
    }

    @Test
    void jogadorNaoDevePagarAluguelDaPropriaPropriedade() {
        Jogador proprietario = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Propriedade propriedade = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(proprietario);

        ContextoCasa contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new java.util.Scanner("")
        );

        CasaPropriedade casa = new CasaPropriedade(
                "Avenida Brasil", 1, propriedade
        );

        casa.executarAcao(proprietario, contexto);

        assertEquals(
                0,
                new BigDecimal("1000").compareTo(proprietario.getSaldo())
        );
    }
}
