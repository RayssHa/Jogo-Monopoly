import models.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class JogadorTest {
    private Jogador jogador;

    @BeforeEach
    void setUp() {
        jogador = new Jogador(
                "Rayssa",
                "Gato",
                new BigDecimal("1500.00")
        );
    }

    @Test
    void deveCriarJogadorComDadosCorretos() {
        assertEquals("Rayssa", jogador.getNome());
        assertEquals("Gato", jogador.getPersonagem());
        assertEquals(
                new BigDecimal("1500.00"),
                jogador.getSaldo()
        );
        assertEquals(0, jogador.getPosicao());

        assertTrue(jogador.getEstado() instanceof EstadoAtivo);
    }

    @Test
    void deveReceberDinheiro() {
        jogador.receberDinheiro(new BigDecimal("200.00"));

        assertEquals(
                new BigDecimal("1700.00"),
                jogador.getSaldo()
        );
    }

    @Test
    void devePagarDinheiro() {
        jogador.pagarDinheiro(new BigDecimal("300.00"));

        assertEquals(
                new BigDecimal("1200.00"),
                jogador.getSaldo()
        );
    }

    @Test
    void naoDevePagarQuandoNaoPossuiSaldoSuficiente() {
        assertThrows(
                IllegalStateException.class,
                () -> jogador.pagarDinheiro(
                        new BigDecimal("2000.00")
                )
        );

        assertEquals(
                new BigDecimal("1500.00"),
                jogador.getSaldo()
        );
    }

    @Test
    void naoDeveReceberValorNegativo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> jogador.receberDinheiro(
                        new BigDecimal("-100.00")
                )
        );
    }

    @Test
    void naoDevePagarValorNegativo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> jogador.pagarDinheiro(
                        new BigDecimal("-100.00")
                )
        );
    }

    @Test
    void deveMoverJogadorNoTabuleiro() {
        jogador.mover(5, 40);

        assertEquals(5, jogador.getPosicao());
    }

    @Test
    void deveVoltarAoInicioAoCompletarUmaVolta() {
        jogador.mover(42, 40);

        assertEquals(2, jogador.getPosicao());
    }

    @Test
    void deveAdicionarPropriedadeAoJogador() {
        Propriedade propriedade = new Propriedade(
                "Rua A",
                new BigDecimal("200.00"),
                new BigDecimal("20.00")
        );

        jogador.adicionarPropriedade(propriedade);

        assertTrue(jogador.getPropriedades().contains(propriedade));
    }

    @Test
    void naoDeveAdicionarPropriedadeDuplicada() {
        Propriedade propriedade = new Propriedade(
                "Rua A",
                new BigDecimal("200.00"),
                new BigDecimal("20.00")
        );

        jogador.adicionarPropriedade(propriedade);
        jogador.adicionarPropriedade(propriedade);

        assertEquals(1, jogador.getPropriedades().size());
    }

    @Test
    void deveRemoverPropriedade() {
        Propriedade propriedade = new Propriedade(
                "Rua A",
                new BigDecimal("200.00"),
                new BigDecimal("20.00")
        );

        jogador.adicionarPropriedade(propriedade);
        jogador.removerPropriedade(propriedade);

        assertTrue(jogador.getPropriedades().isEmpty());
    }

    @Test
    void deveAlterarEstadoParaPreso() {
        jogador.alterarEstado(new EstadoPreso());

        assertTrue(jogador.getEstado() instanceof EstadoPreso);
        assertTrue(jogador.podeJogar());
        assertFalse(jogador.podeComprarPropriedade());
        assertTrue(jogador.podeNegociar());
    }

    @Test
    void deveAlterarEstadoParaFalido() {
        jogador.alterarEstado(new EstadoFalido());

        assertTrue(jogador.getEstado() instanceof EstadoFalido);
        assertFalse(jogador.podeJogar());
        assertFalse(jogador.podeComprarPropriedade());
        assertFalse(jogador.podeNegociar());
    }

    @Test
    void jogadorAtivoPodeExecutarSuasAcoes() {
        assertTrue(jogador.podeJogar());
        assertTrue(jogador.podeComprarPropriedade());
        assertTrue(jogador.podeNegociar());
    }


    @Test
    void naoDevePermitirPagamentoMaiorQueOSaldo() {
        Jogador jogador = new Jogador(
                "Ana",
                "Personagem 1",
                new BigDecimal("100")
        );

        assertThrows(
                IllegalStateException.class,
                () -> jogador.pagarDinheiro(new BigDecimal("200"))
        );

        assertEquals(
                0,
                new BigDecimal("100").compareTo(jogador.getSaldo())
        );
    }

    @Test
    void jogadorAtivoPodeConstruir() {
        Jogador jogador = new Jogador(
                "Ana", "Gato", new BigDecimal("1500")
        );

        assertTrue(jogador.podeConstruir());
    }

    @Test
    void jogadorPresoPodeConstruir() {
        Jogador jogador = new Jogador(
                "Ana", "Gato", new BigDecimal("1500")
        );

        jogador.alterarEstado(new EstadoPreso());

        assertTrue(jogador.podeConstruir());
    }

    @Test
    void jogadorFalidoNaoPodeConstruir() {
        Jogador jogador = new Jogador(
                "Ana", "Gato", new BigDecimal("1500")
        );

        jogador.alterarEstado(new EstadoFalido());

        assertFalse(jogador.podeConstruir());
    }

}