import models.Construcao;
import models.EstadoFalido;
import models.Jogador;
import models.Propriedade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.PropriedadeService;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PropriedadeTest {

    private Jogador jogador1;
    private Jogador jogador2;
    private Propriedade propriedade;

    @BeforeEach
    void setUp() {
        jogador1 = new Jogador(
                "Ana", "Gato", new BigDecimal("1500.00")
        );

        jogador2 = new Jogador(
                "Carlos", "Cachorro", new BigDecimal("1500.00")
        );

        propriedade = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("300.00"),
                new BigDecimal("30.00")
        );
    }

    @Test
    void deveCriarPropriedadeDisponivel() {
        assertEquals("Avenida Brasil", propriedade.getNome());
        assertEquals(
                new BigDecimal("300.00"),
                propriedade.getValorCompra()
        );
        assertEquals(
                new BigDecimal("30.00"),
                propriedade.getValorAluguel()
        );

        assertTrue(propriedade.estaDisponivel());
        assertNull(propriedade.getProprietario());
    }

    @Test
    void deveTransferirPropriedadeParaJogador() {
        propriedade.transferirPara(jogador1);

        assertEquals(jogador1, propriedade.getProprietario());
        assertTrue(jogador1.getPropriedades().contains(propriedade));
        assertFalse(propriedade.estaDisponivel());
    }

    @Test
    void deveAtualizarProprietarioAoTransferirPropriedade() {
        propriedade.transferirPara(jogador1);
        propriedade.transferirPara(jogador2);

        assertEquals(jogador2, propriedade.getProprietario());

        assertFalse(jogador1.getPropriedades().contains(propriedade));
        assertTrue(jogador2.getPropriedades().contains(propriedade));
    }

    @Test
    void deveDevolverPropriedadeAoBanco() {
        propriedade.transferirPara(jogador1);

        propriedade.devolverAoBanco();

        assertNull(propriedade.getProprietario());
        assertTrue(propriedade.estaDisponivel());
        assertFalse(jogador1.getPropriedades().contains(propriedade));
    }

    @Test
    void naoDeveTransferirParaProprietarioNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> propriedade.transferirPara(null)
        );
    }

    @Test
    void deveRetornarListaDeConstrucoesVaziaInicialmente() {
        assertTrue(propriedade.getConstrucoes().isEmpty());
    }

    @Test
    void naoDevePermitirAlterarListaDeConstrucoesPeloGetter() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> propriedade.getConstrucoes().clear()
        );
    }
    @Test
    void deveTransferirAluguelParaProprietario() {

        Jogador proprietario = new Jogador(
                "José", "Policial", new BigDecimal("2000")
        );

        Jogador visitante = new Jogador(
                "Rayssa", "Empresaria", new BigDecimal("1000")
        );

        Propriedade propriedade = new Propriedade(
                "Rua das Flores",
                new BigDecimal("1500"),
                new BigDecimal("150")
        );

        propriedade.transferirPara(proprietario);

        PropriedadeService service = new PropriedadeService();

        service.cobrarAluguel(visitante, propriedade);

        assertEquals(
                0,
                visitante.getSaldo().compareTo(new BigDecimal("850"))
        );

        assertEquals(
                0,
                proprietario.getSaldo().compareTo(new BigDecimal("2150"))
        );
    }

    @Test
    void deveAdicionarConstrucaoNaPropriedade() {

        Construcao construcao = new Construcao(
                "Casa",
                new BigDecimal("300.00"),
                new BigDecimal("50.00")
        );

        propriedade.adicionarConstrucao(construcao);

        assertEquals(1, propriedade.getConstrucoes().size());
        assertTrue(propriedade.getConstrucoes().contains(construcao));
    }

    @Test
    void naoDeveAdicionarConstrucaoNula() {

        assertThrows(
                IllegalArgumentException.class,
                () -> propriedade.adicionarConstrucao(null)
        );
    }

    @Test
    void deveAumentarAluguelComConstrucao() {

        Construcao construcao = new Construcao(
                "Casa",
                new BigDecimal("300.00"),
                new BigDecimal("50.00")
        );

        propriedade.adicionarConstrucao(construcao);

        assertEquals(
                0,
                propriedade.calcularAluguel().compareTo(new BigDecimal("80.00"))
        );
    }

    @Test
    void deveSomarAdicionalDeMultiplasConstrucoesNoAluguel() {

        Construcao casa1 = new Construcao(
                "Casa 1",
                new BigDecimal("300.00"),
                new BigDecimal("50.00")
        );

        Construcao casa2 = new Construcao(
                "Casa 2",
                new BigDecimal("300.00"),
                new BigDecimal("50.00")
        );

        propriedade.adicionarConstrucao(casa1);
        propriedade.adicionarConstrucao(casa2);

        assertEquals(
                0,
                propriedade.calcularAluguel().compareTo(new BigDecimal("130.00"))
        );
    }

    //testes sobre se pode construir ou não


    @Test
    void deveConstruirQuandoJogadorEhProprietarioETemSaldo() {

        propriedade.transferirPara(jogador1);

        Construcao construcao = new Construcao(
                "Casa",
                new BigDecimal("300.00"),
                new BigDecimal("50.00")
        );

        PropriedadeService service = new PropriedadeService();

        service.construir(jogador1, propriedade, construcao);

        assertEquals(
                0,
                jogador1.getSaldo().compareTo(new BigDecimal("1200.00"))
        );

        assertEquals(1, propriedade.getConstrucoes().size());

        assertEquals(
                0,
                propriedade.calcularAluguel().compareTo(new BigDecimal("80.00"))
        );
    }

    @Test
    void naoDeveConstruirEmPropriedadeDeOutroJogador() {

        propriedade.transferirPara(jogador1);

        Construcao construcao = new Construcao(
                "Casa",
                new BigDecimal("300.00"),
                new BigDecimal("50.00")
        );

        PropriedadeService service = new PropriedadeService();

        assertThrows(
                IllegalStateException.class,
                () -> service.construir(jogador2, propriedade, construcao)
        );

        assertEquals(
                0,
                jogador2.getSaldo().compareTo(new BigDecimal("1500.00"))
        );

        assertTrue(propriedade.getConstrucoes().isEmpty());
    }

    @Test
    void naoDeveConstruirComSaldoInsuficiente() {

        propriedade.transferirPara(jogador1);

        Construcao construcao = new Construcao(
                "Casa",
                new BigDecimal("2000.00"),
                new BigDecimal("50.00")
        );

        PropriedadeService service = new PropriedadeService();

        assertThrows(
                IllegalStateException.class,
                () -> service.construir(jogador1, propriedade, construcao)
        );

        assertEquals(
                0,
                jogador1.getSaldo().compareTo(new BigDecimal("1500.00"))
        );

        assertTrue(propriedade.getConstrucoes().isEmpty());
    }

    @Test
    void jogadorFalidoNaoDeveConstruir() {

        propriedade.transferirPara(jogador1);
        jogador1.alterarEstado(new EstadoFalido());

        Construcao construcao = new Construcao(
                "Casa",
                new BigDecimal("300.00"),
                new BigDecimal("50.00")
        );

        PropriedadeService service = new PropriedadeService();

        assertThrows(
                IllegalStateException.class,
                () -> service.construir(jogador1, propriedade, construcao)
        );

        assertTrue(propriedade.getConstrucoes().isEmpty());
    }

    @Test
    void naoDeveConstruirComArgumentosNulos() {

        PropriedadeService service = new PropriedadeService();

        Construcao construcao = new Construcao(
                "Casa",
                new BigDecimal("300.00"),
                new BigDecimal("50.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.construir(null, propriedade, construcao)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.construir(jogador1, null, construcao)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.construir(jogador1, propriedade, null)
        );
    }

}