package models;

public class PartidaEncerrada implements RegraPartida{
    @Override
    public void iniciar(Partida partida) {
        throw new IllegalStateException("A partida já foi encerrada.");
    }

    @Override
    public void encerrar(Partida partida) {
        throw new IllegalStateException("A partida já foi encerrada.");
    }

    @Override
    public String getDescricao() {
        return "Encerrada";
    }
}
