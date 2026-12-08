package models;

public class PartidaEmAndamento implements RegraPartida{

    @Override
    public void iniciar(Partida partida) {
        throw new IllegalStateException("A partida já foi iniciada.");
    }

    @Override
    public void encerrar(Partida partida) {
        partida.alterarEstado(new PartidaEncerrada());
    }

    @Override
    public String getDescricao() {
        return "Em andamento";
    }
}
