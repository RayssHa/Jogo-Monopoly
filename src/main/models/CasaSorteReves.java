package models;

public class CasaSorteReves extends Casa{
    public CasaSorteReves(int posicao) {
        super("Sorte ou Revés", posicao);
    }

    @Override
    public void executarAcao(Jogador jogador, ContextoCasa contexto) {
        contexto.comprarCarta(jogador);
    }
}
