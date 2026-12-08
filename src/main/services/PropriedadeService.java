package services;

import models.Construcao;
import models.Jogador;
import models.Propriedade;

import java.math.BigDecimal;

public class PropriedadeService {

    public void comprar(Jogador comprador, Propriedade propriedade) {

        if (comprador == null || propriedade == null) {
            throw new IllegalArgumentException(
                    "Comprador e propriedade são obrigatórios."
            );
        }

        if (!comprador.podeComprarPropriedade()) {
            throw new IllegalStateException(
                    "Este jogador não pode comprar propriedades."
            );
        }

        if (propriedade.getProprietario() != null) {
            throw new IllegalStateException(
                    "Esta propriedade já possui um dono."
            );
        }

        BigDecimal valor = propriedade.getValorCompra();

        if (comprador.getSaldo().compareTo(valor) < 0) {
            throw new IllegalStateException(
                    "Saldo insuficiente para comprar esta propriedade."
            );
        }

        // Desconta o valor da compra
        comprador.pagarDinheiro(valor);

        // Transfere a propriedade para o comprador
        propriedade.transferirPara(comprador);

        System.out.println(
                comprador.getNome() + " comprou " +
                        propriedade.getNome() + " por R$ " + valor
        );
    }

    public void cobrarAluguel(Jogador visitante,
                              Propriedade propriedade) {

        if (visitante == null || propriedade == null) {
            throw new IllegalArgumentException(
                    "Jogador e propriedade são obrigatórios."
            );
        }

        Jogador proprietario = propriedade.getProprietario();

        // A propriedade ainda não tem dono
        if (proprietario == null) {
            return;
        }

        // O próprio dono chegou à sua propriedade
        if (proprietario == visitante) {
            return;
        }

        BigDecimal aluguel = propriedade.calcularAluguel();

        if (visitante.getSaldo().compareTo(aluguel) < 0) {
            throw new IllegalStateException(
                    "Saldo insuficiente para pagar o aluguel."
            );
        }

        // O visitante paga
        visitante.pagarDinheiro(aluguel);

        // O proprietário recebe
        proprietario.receberDinheiro(aluguel);

        System.out.println(
                visitante.getNome() + " pagou R$ " + aluguel +
                        " de aluguel para " + proprietario.getNome()
        );
    }

    public void construir(Jogador jogador, Propriedade propriedade, Construcao construcao) {

        if (jogador == null || propriedade == null || construcao == null) {
            throw new IllegalArgumentException("Dados da construção inválidos.");
        }

        if (!jogador.podeConstruir()) {
            throw new IllegalStateException("O jogador não pode construir.");
        }

        if (propriedade.getProprietario() != jogador) {
            throw new IllegalStateException("O jogador não é dono da propriedade.");
        }

        if (jogador.getSaldo().compareTo(construcao.getValor()) < 0) {
            throw new IllegalStateException("Saldo insuficiente para construir.");
        }

        jogador.pagarDinheiro(construcao.getValor());

        propriedade.adicionarConstrucao(construcao);

        System.out.println(
                jogador.getNome() + " construiu " + construcao.getNome()
                        + " em " + propriedade.getNome()
        );
    }


}
