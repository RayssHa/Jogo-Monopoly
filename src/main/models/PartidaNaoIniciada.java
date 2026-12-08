package models;

public class PartidaNaoIniciada implements RegraPartida{
    @Override
    public void iniciar(Partida partida) {
        if (partida.getJogadores().size() < 2) {
            throw new IllegalStateException(
                    "São necessários pelo menos dois jogadores."
            );
        }

        partida.alterarEstado(new PartidaEmAndamento());
    }

    @Override
    public void encerrar(Partida partida) {
        throw new IllegalStateException("A partida ainda não começou.");
    }

    @Override
    public String getDescricao() {
        return "Não iniciada";
    }
}
