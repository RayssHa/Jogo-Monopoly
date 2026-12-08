import models.Jogador;
import models.Negociacao;
import models.NegociacaoConcluida;
import models.Propriedade;
import org.junit.jupiter.api.Test;
import services.NegociacaoService;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class NegociacaoServiceTest {


    private final NegociacaoService service = new NegociacaoService();

    @Test
    void deveTransferirDinheiroAoConcluirNegociacao() {
        Jogador proponente = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador destinatario = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("800")
        );

        Negociacao negociacao = new Negociacao(
                proponente,
                destinatario,
                new BigDecimal("200"),
                new BigDecimal("100")
        );

        negociacao.aceitar();

        service.concluir(negociacao);

        assertEquals(0, new BigDecimal("900").compareTo(proponente.getSaldo()));
        assertEquals(0, new BigDecimal("900").compareTo(destinatario.getSaldo()));
        assertInstanceOf(NegociacaoConcluida.class, negociacao.getEstado());
    }

    @Test
    void deveTransferirPropriedadesAoConcluirNegociacao() {
        Jogador proponente = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador destinatario = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        Propriedade propriedadeAna = new Propriedade(
                "Rua A", new BigDecimal("300"), new BigDecimal("50")
        );

        Propriedade propriedadeBruno = new Propriedade(
                "Rua B", new BigDecimal("400"), new BigDecimal("70")
        );

        propriedadeAna.transferirPara(proponente);
        propriedadeBruno.transferirPara(destinatario);

        Negociacao negociacao = new Negociacao(
                proponente,
                destinatario,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        negociacao.adicionarPropriedadeOferecida(propriedadeAna);
        negociacao.adicionarPropriedadeSolicitada(propriedadeBruno);

        negociacao.aceitar();

        service.concluir(negociacao);

        assertSame(destinatario, propriedadeAna.getProprietario());
        assertSame(proponente, propriedadeBruno.getProprietario());

        assertFalse(proponente.getPropriedades().contains(propriedadeAna));
        assertTrue(proponente.getPropriedades().contains(propriedadeBruno));

        assertFalse(destinatario.getPropriedades().contains(propriedadeBruno));
        assertTrue(destinatario.getPropriedades().contains(propriedadeAna));
    }

    @Test
    void naoDeveConcluirQuandoProponenteNaoPossuiSaldoSuficiente() {
        Jogador proponente = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("100")
        );

        Jogador destinatario = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        Negociacao negociacao = new Negociacao(
                proponente,
                destinatario,
                new BigDecimal("200"),
                BigDecimal.ZERO
        );

        negociacao.aceitar();

        assertThrows(
                IllegalStateException.class,
                () -> service.concluir(negociacao)
        );

        assertEquals(0, new BigDecimal("100").compareTo(proponente.getSaldo()));
        assertEquals(0, new BigDecimal("1000").compareTo(destinatario.getSaldo()));
    }

    @Test
    void naoDeveConcluirNegociacaoPendente() {
        Jogador proponente = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador destinatario = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        Negociacao negociacao = new Negociacao(
                proponente,
                destinatario,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        assertThrows(
                IllegalStateException.class,
                () -> service.concluir(negociacao)
        );
    }

    @Test
    void naoDeveConcluirNegociacaoRecusada() {
        Jogador proponente = new Jogador(
                "Ana", "Personagem 1", new BigDecimal("1000")
        );

        Jogador destinatario = new Jogador(
                "Bruno", "Personagem 2", new BigDecimal("1000")
        );

        Negociacao negociacao = new Negociacao(
                proponente,
                destinatario,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        negociacao.recusar();

        assertThrows(
                IllegalStateException.class,
                () -> service.concluir(negociacao)
        );
    }

}