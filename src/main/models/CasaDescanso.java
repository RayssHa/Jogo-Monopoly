package models;

public class CasaDescanso extends Casa {
    public CasaDescanso(int posicao) {
        super("Descanso", posicao);
    }
    @Override
    public void executarAcao(Jogador jogador, ContextoCasa contexto) {
        System.out.println(jogador.getNome() + " está na casa de descanso.");
    }
}
