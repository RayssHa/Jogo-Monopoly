package services;

import models.Jogador;
import models.Negociacao;
import models.NegociacaoAceita;
import models.Propriedade;

import java.math.BigDecimal;

public class NegociacaoService {

    public void concluir(Negociacao negociacao) {

        if (negociacao == null) {
            throw new IllegalArgumentException(
                    "Negociação inválida."
            );
        }

        if (!(negociacao.getEstado() instanceof NegociacaoAceita)) {
            throw new IllegalStateException(
                    "Somente negociações aceitas podem ser concluídas."
            );
        }

        Jogador proponente = negociacao.getProponente();
        Jogador destinatario = negociacao.getDestinatario();

        if (!proponente.podeNegociar() ||
                !destinatario.podeNegociar()) {
            throw new IllegalStateException(
                    "Um dos jogadores não pode negociar."
            );
        }

        BigDecimal oferecido = negociacao.getDinheiroOferecido();
        BigDecimal solicitado = negociacao.getDinheiroSolicitado();

        if (oferecido == null || solicitado == null ||
                oferecido.compareTo(BigDecimal.ZERO) < 0 ||
                solicitado.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Valores da negociação inválidos."
            );
        }

        // Verifica se os dois jogadores possuem dinheiro suficiente
        if (proponente.getSaldo().compareTo(oferecido) < 0) {
            throw new IllegalStateException(
                    "O proponente não possui saldo suficiente."
            );
        }

        if (destinatario.getSaldo().compareTo(solicitado) < 0) {
            throw new IllegalStateException(
                    "O destinatário não possui saldo suficiente."
            );
        }

        // Confere novamente os proprietários das propriedades
        for (Propriedade propriedade :
                negociacao.getPropriedadesOferecidas()) {

            if (propriedade.getProprietario() != proponente) {
                throw new IllegalStateException(
                        "O proponente não possui todas as propriedades oferecidas."
                );
            }
        }

        for (Propriedade propriedade :
                negociacao.getPropriedadesSolicitadas()) {

            if (propriedade.getProprietario() != destinatario) {
                throw new IllegalStateException(
                        "O destinatário não possui todas as propriedades solicitadas."
                );
            }
        }

        // Transfere o dinheiro oferecido pelo proponente
        proponente.pagarDinheiro(oferecido);
        destinatario.receberDinheiro(oferecido);

        // Transfere o dinheiro solicitado pelo destinatário
        destinatario.pagarDinheiro(solicitado);
        proponente.receberDinheiro(solicitado);

        // Transfere as propriedades oferecidas
        for (Propriedade propriedade :
                negociacao.getPropriedadesOferecidas()) {
            propriedade.transferirPara(destinatario);
        }

        // Transfere as propriedades solicitadas
        for (Propriedade propriedade :
                negociacao.getPropriedadesSolicitadas()) {
            propriedade.transferirPara(proponente);
        }

        // Atualiza o estado para Concluída
        negociacao.concluir();
    }
}
