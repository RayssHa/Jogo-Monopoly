package models;

import java.math.BigDecimal;

public class Banco {
    public void pagarJogador(Jogador jogador, BigDecimal valor) {
        jogador.receberDinheiro(valor);
    }

    public void receberJogador(Jogador jogador, BigDecimal valor) {
        jogador.pagarDinheiro(valor);
    }

    public BigDecimal recomprarPropriedade(
            Jogador jogador,
            Propriedade propriedade
    ) {
        if (jogador == null || propriedade == null) {
            throw new IllegalArgumentException(
                    "Jogador e propriedade são obrigatórios."
            );
        }

        if (propriedade.getProprietario() != jogador) {
            throw new IllegalStateException(
                    "O jogador não é proprietário desse imóvel."
            );
        }

        BigDecimal valor = propriedade.calcularValorVenda();

        propriedade.devolverAoBanco();
        jogador.receberDinheiro(valor);

        return valor;
    }
}
