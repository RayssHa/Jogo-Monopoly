import models.*;
import org.junit.jupiter.api.Test;
import services.ContextoCasaTerminal;
import services.PropriedadeService;

import java.io.StringReader;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class ContextoCasaTerminalTest {

    @Test
    void deveEntregarRecompensaAoJogador() {
        Jogador jogador = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new Scanner("")
        );

        contexto.receberRecompensa(jogador, new BigDecimal("200"));

        assertEquals(
                0,
                new BigDecimal("1200").compareTo(jogador.getSaldo())
        );
    }

    @Test
    void deveCobrarImpostoDoJogador() {
        Jogador jogador = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new Scanner("")
        );

        contexto.cobrar(jogador, new BigDecimal("200"));

        assertEquals(
                0,
                new BigDecimal("800").compareTo(jogador.getSaldo())
        );
    }

    @Test
    void deveTransferirAluguelParaOProprietario() {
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

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new Scanner("")
        );

        contexto.cobrarAluguel(visitante, propriedade);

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
    void naoDeveCobrarImpostoQuandoJogadorNaoTemSaldo() {
        Jogador ana = new Jogador(
                "Ana",
                "Personagem 1",
                new BigDecimal("100")
        );

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new Scanner("")
        );

        contexto.cobrar(ana, new BigDecimal("200"));

        // O saldo não foi alterado.
        assertEquals(
                0,
                new BigDecimal("100").compareTo(ana.getSaldo())
        );

        // Como não existem propriedades para vender,
        // Ana foi declarada falida.
        assertInstanceOf(
                EstadoFalido.class,
                ana.getEstado()
        );
    }

    @Test
    void deveComprarCartaEExecutarEfeitoAoCairEmSorteOuReves() {
        // Arrange: prepara o jogador
        Jogador jogador = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        // Cria uma carta que concede R$ 250
        Carta carta = new Carta(
                "Receba R$ 250,00.",
                new EfeitoReceberDinheiro(new BigDecimal("250"))
        );

        // Cria um baralho com apenas essa carta
        Baralho baralho = new Baralho(
                Collections.singletonList(carta)
        );

        // Cria o contexto conectado ao baralho
        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                baralho,
                new Scanner("")
        );

        // Cria a casa Sorte ou Revés
        CasaSorteReves casa = new CasaSorteReves(4);

        // Act: executa a ação da casa
        casa.executarAcao(jogador, contexto);

        // Assert: verifica se o efeito da carta foi aplicado
        assertEquals(
                0,
                new BigDecimal("1250").compareTo(jogador.getSaldo())
        );

        // Verifica se a carta continua no baralho
        assertEquals(1, baralho.getQuantidadeCartas());
    }

    @Test
    void deveVenderPropriedadeEQuitarImposto() {

        Jogador ana = new Jogador(
                "Ana",
                "Personagem 1",
                new BigDecimal("300")
        );

        Propriedade propriedade = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(ana);

        // Ana escolhe a opção 1 para vender o terreno.
        Scanner scanner = new Scanner(
                new StringReader("1\n")
        );

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                scanner
        );

        contexto.cobrar(ana, new BigDecimal("700"));

        // Recebeu R$ 500,00 e pagou R$ 700,00.
        assertEquals(
                0,
                new BigDecimal("100").compareTo(ana.getSaldo())
        );

        // A propriedade voltou ao banco.
        assertNull(propriedade.getProprietario());

        // O jogador não foi declarado falido.
        assertFalse(ana.getEstado() instanceof EstadoFalido);
    }

    @Test
    void deveDeclararFalenciaQuandoVendaNaoForSuficienteParaImposto() {

        Jogador ana = new Jogador(
                "Ana",
                "Personagem 1",
                new BigDecimal("100")
        );

        Propriedade propriedade = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(ana);

        // Ana escolhe vender a única propriedade disponível.
        Scanner scanner = new Scanner(
                new StringReader("1\n")
        );

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                scanner
        );

        contexto.cobrar(ana, new BigDecimal("1000"));

        // Ana tinha R$ 100 e recebeu R$ 500 pela venda.
        assertEquals(
                0,
                new BigDecimal("600").compareTo(ana.getSaldo())
        );

        assertNull(propriedade.getProprietario());

        assertInstanceOf(
                EstadoFalido.class,
                ana.getEstado()
        );
    }

    @Test
    void deveCobrarAluguelQuandoVisitanteTemSaldoSuficiente() {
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

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new Scanner("")
        );

        contexto.cobrarAluguel(visitante, propriedade);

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
    void deveVenderPropriedadeEQuitarAluguel() {
        Jogador proprietario = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador visitante = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("300")
        );

        Propriedade propriedadeAlugada = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("1000"),
                new BigDecimal("700")
        );

        propriedadeAlugada.transferirPara(proprietario);

        Propriedade propriedadeParaVenda = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedadeParaVenda.transferirPara(visitante);

        Scanner scanner = new Scanner(new StringReader("1\n"));

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                scanner
        );

        contexto.cobrarAluguel(visitante, propriedadeAlugada);

        // Recebeu R$ 500 pela venda e pagou R$ 700 de aluguel.
        assertEquals(
                0,
                new BigDecimal("100").compareTo(visitante.getSaldo())
        );

        assertEquals(
                0,
                new BigDecimal("1700").compareTo(proprietario.getSaldo())
        );

        assertNull(propriedadeParaVenda.getProprietario());

        assertFalse(visitante.getEstado() instanceof EstadoFalido);
    }

    @Test
    void deveDeclararFalenciaQuandoVendaNaoForSuficienteParaAluguel() {
        Jogador proprietario = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador visitante = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("100")
        );

        Propriedade propriedadeAlugada = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("1000"),
                new BigDecimal("1000")
        );

        propriedadeAlugada.transferirPara(proprietario);

        Propriedade propriedadeParaVenda = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedadeParaVenda.transferirPara(visitante);

        Scanner scanner = new Scanner(new StringReader("1\n"));

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                scanner
        );

        contexto.cobrarAluguel(visitante, propriedadeAlugada);

        // O visitante tinha R$ 100 e recebeu R$ 500 pela venda.
        assertEquals(
                0,
                new BigDecimal("600").compareTo(visitante.getSaldo())
        );

        assertNull(propriedadeParaVenda.getProprietario());

        assertInstanceOf(
                EstadoFalido.class,
                visitante.getEstado()
        );

        // O proprietário ainda não recebeu o aluguel.
        assertEquals(
                0,
                new BigDecimal("1000").compareTo(proprietario.getSaldo())
        );
    }

    @Test
    void naoDeveCobrarAluguelDoProprioProprietario() {
        Jogador proprietario = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Propriedade propriedade = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(proprietario);

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                null,
                new Scanner("")
        );

        contexto.cobrarAluguel(proprietario, propriedade);

        assertEquals(
                0,
                new BigDecimal("1000").compareTo(proprietario.getSaldo())
        );
    }

    @Test
    void devePagarCobrancaDeCartaQuandoTemSaldoSuficiente() {

        Jogador ana = new Jogador(
                "Ana",
                "Personagem 1",
                new BigDecimal("1000")
        );

        Carta carta = new Carta(
                "Pague R$ 200,00.",
                new EfeitoPagarDinheiro(new BigDecimal("200"))
        );

        Baralho baralho = new Baralho(
                Collections.singletonList(carta)
        );

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                baralho,
                new Scanner("")
        );

        contexto.comprarCarta(ana);

        assertEquals(
                0,
                new BigDecimal("800").compareTo(ana.getSaldo())
        );

        assertFalse(ana.getEstado() instanceof EstadoFalido);
    }

    @Test
    void deveVenderPropriedadeParaPagarCobrancaDeCarta() {

        Jogador ana = new Jogador(
                "Ana",
                "Personagem 1",
                new BigDecimal("100")
        );

        Propriedade propriedade = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(ana);

        Carta carta = new Carta(
                "Pague R$ 400,00.",
                new EfeitoPagarDinheiro(new BigDecimal("400"))
        );

        Baralho baralho = new Baralho(
                Collections.singletonList(carta)
        );

        // Ana escolhe vender a propriedade.
        Scanner scanner = new Scanner(
                new StringReader("1\n")
        );

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                baralho,
                scanner
        );

        contexto.comprarCarta(ana);

        // Ana tinha R$ 100, recebeu R$ 500 e pagou R$ 400.
        assertEquals(
                0,
                new BigDecimal("200").compareTo(ana.getSaldo())
        );

        assertNull(propriedade.getProprietario());

        assertFalse(ana.getEstado() instanceof EstadoFalido);
    }

    @Test
    void deveDeclararFalenciaQuandoNaoConseguePagarCobrancaDeCarta() {

        Jogador ana = new Jogador(
                "Ana",
                "Personagem 1",
                new BigDecimal("100")
        );

        Propriedade propriedade = new Propriedade(
                "Terreno Azul",
                new BigDecimal("1000"),
                new BigDecimal("100")
        );

        propriedade.transferirPara(ana);

        Carta carta = new Carta(
                "Pague R$ 1000,00.",
                new EfeitoPagarDinheiro(new BigDecimal("1000"))
        );

        Baralho baralho = new Baralho(
                Collections.singletonList(carta)
        );

        // Ana escolhe vender sua única propriedade.
        Scanner scanner = new Scanner(
                new StringReader("1\n")
        );

        ContextoCasaTerminal contexto = new ContextoCasaTerminal(
                new Banco(),
                new PropriedadeService(),
                baralho,
                scanner
        );

        contexto.comprarCarta(ana);

        // Ana tinha R$ 100 e recebeu R$ 500 pela venda.
        assertEquals(
                0,
                new BigDecimal("600").compareTo(ana.getSaldo())
        );

        assertNull(propriedade.getProprietario());

        assertInstanceOf(
                EstadoFalido.class,
                ana.getEstado()
        );
    }

}