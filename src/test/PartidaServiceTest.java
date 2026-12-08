import models.*;
import org.junit.jupiter.api.Test;
import services.ConfigurarTabuleiro;
import services.PartidaService;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PartidaServiceTest {

    private ContextoCasa criarContextoDeTeste() {
        return new ContextoCasa() {

            @Override
            public void receberRecompensa(Jogador jogador, BigDecimal valor) {
            }

            @Override
            public void cobrar(Jogador jogador, BigDecimal valor) {
            }

            @Override
            public void oferecerCompra(Jogador jogador, Propriedade propriedade) {
            }

            @Override
            public void comprarCarta(Jogador jogador) {
            }

            @Override
            public void enviarParaPrisao(Jogador jogador) {
            }

            @Override
            public void cobrarAluguel(Jogador visitante, Propriedade propriedade) {
            }
        };
    }
    @Test
    void deveContarJogadoresAtivos() {
        Tabuleiro tabuleiro = ConfigurarTabuleiro.criarTabuleiro();
        Partida partida = new Partida(tabuleiro);

        Jogador jogador1 = new Jogador(
                "Ana", "Gato", new BigDecimal("5000")
        );

        Jogador jogador2 = new Jogador(
                "Carlos", "Cachorro", new BigDecimal("5000")
        );

        partida.adicionarJogador(jogador1);
        partida.adicionarJogador(jogador2);

        assertEquals(2, partida.contarJogadoresAtivos());
    }

    @Test
    void deveIdentificarUnicoJogadorAtivoComoVencedor() {
        Tabuleiro tabuleiro = ConfigurarTabuleiro.criarTabuleiro();
        Partida partida = new Partida(tabuleiro);

        Jogador jogador1 = new Jogador(
                "Ana", "Gato", new BigDecimal("5000")
        );

        Jogador jogador2 = new Jogador(
                "Carlos", "Cachorro", new BigDecimal("5000")
        );

        jogador2.alterarEstado(new EstadoFalido());

        partida.adicionarJogador(jogador1);
        partida.adicionarJogador(jogador2);

        assertEquals(jogador1, partida.obterVencedor());
    }

    @Test
    void naoDeveExistirVencedorComDoisJogadoresAtivos() {
        Tabuleiro tabuleiro = ConfigurarTabuleiro.criarTabuleiro();
        Partida partida = new Partida(tabuleiro);

        Jogador jogador1 = new Jogador(
                "Ana", "Gato", new BigDecimal("5000")
        );

        Jogador jogador2 = new Jogador(
                "Carlos", "Cachorro", new BigDecimal("5000")
        );

        partida.adicionarJogador(jogador1);
        partida.adicionarJogador(jogador2);

        assertNull(partida.obterVencedor());
    }

    @Test
    void deveEncerrarPartidaQuandoRestarApenasUmJogadorAtivo() {

        Tabuleiro tabuleiro = ConfigurarTabuleiro.criarTabuleiro();
        Partida partida = new Partida(tabuleiro);

        Jogador jogador1 = new Jogador(
                "Ana", "Gato", new BigDecimal("5000")
        );

        Jogador jogador2 = new Jogador(
                "Carlos", "Cachorro", new BigDecimal("5000")
        );

        partida.adicionarJogador(jogador1);
        partida.adicionarJogador(jogador2);

        partida.iniciar();

        jogador2.alterarEstado(new EstadoFalido());

        PartidaService service = new PartidaService(
                criarContextoDeTeste()
        );

        service.executarTurno(partida);

        assertInstanceOf(PartidaEncerrada.class, partida.getEstado());
        assertEquals(jogador1, partida.obterVencedor());
    }


    @Test
    void deveEncerrarPartidaSemVencedorQuandoTodosEstiveremFalidos() {
        Tabuleiro tabuleiro = ConfigurarTabuleiro.criarTabuleiro();
        Partida partida = new Partida(tabuleiro);

        Jogador jogador1 = new Jogador(
                "Ana", "Gato", new BigDecimal("5000")
        );

        Jogador jogador2 = new Jogador(
                "Carlos", "Cachorro", new BigDecimal("5000")
        );

        partida.adicionarJogador(jogador1);
        partida.adicionarJogador(jogador2);

        partida.iniciar();

        jogador1.alterarEstado(new EstadoFalido());
        jogador2.alterarEstado(new EstadoFalido());

        PartidaService service = new PartidaService(
                criarContextoDeTeste()
        );

        service.executarTurno(partida);

        assertInstanceOf(PartidaEncerrada.class, partida.getEstado());
        assertNull(partida.obterVencedor());
    }
}