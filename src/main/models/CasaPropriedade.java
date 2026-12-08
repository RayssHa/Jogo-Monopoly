package models;

import java.math.BigDecimal;

public class CasaPropriedade extends Casa{
    private Propriedade propriedade;

    public CasaPropriedade(String nome, int posicao, Propriedade propriedade) {

        super(nome, posicao);
        if (propriedade == null) {
            throw new IllegalArgumentException("A propriedade não pode ser nula."
            );
        }
        this.propriedade = propriedade;
    }

    @Override
    public void executarAcao(Jogador jogador, ContextoCasa contexto) {
        if (propriedade.estaDisponivel()) {

            contexto.oferecerCompra(jogador, propriedade);

        } else if (propriedade.getProprietario() != jogador) {

            contexto.cobrarAluguel(jogador, propriedade);
        }
    }
}
