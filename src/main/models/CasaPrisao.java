package models;

public class CasaPrisao extends Casa{

    public CasaPrisao(int posicao) {
        super("Prisão", posicao);
    }
    @Override
    public void executarAcao(Jogador jogador, ContextoCasa contexto) {
        System.out.println(jogador.getNome() + " está apenas visitando a prisão.");
    }

    public void enviarJogadorParaPrisao(
            Jogador jogador,ContextoCasa contexto
    ) {
        contexto.enviarParaPrisao(jogador);
    }
}
