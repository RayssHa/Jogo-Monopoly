package models;

import java.math.BigDecimal;

public class CasaImposto extends Casa{
    private BigDecimal valorImposto;

    public CasaImposto(String nome, int posicao,
                       BigDecimal valorImposto) {

        super(nome, posicao);

        if (valorImposto == null ||
                valorImposto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Valor do imposto inválido."
            );
        }

        this.valorImposto = valorImposto;
    }

    @Override
    public void executarAcao(Jogador jogador,
                             ContextoCasa contexto) {

        System.out.println(
                jogador.getNome() + " caiu em uma casa de imposto."
        );

        contexto.cobrar(jogador, valorImposto);
    }
}
