package models;

public class EfeitoMoverJogador implements EfeitoCarta {

    private int destino;
    private int totalCasas;

    public EfeitoMoverJogador(int destino, int totalCasas) {
        if (destino < 0 || destino >= totalCasas) {
            throw new IllegalArgumentException("Destino inválido.");
        }

        this.destino = destino;
        this.totalCasas = totalCasas;
    }

    @Override
    public void executar(Jogador jogador, ContextoCasa contexto) {
        int distancia = (destino - jogador.getPosicao() + totalCasas)
                % totalCasas;

        jogador.mover(distancia, totalCasas);
    }
}
