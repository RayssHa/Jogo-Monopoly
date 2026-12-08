package models;

public interface RegraPartida {

    void iniciar(Partida partida);
    void encerrar(Partida partida);
    String getDescricao();
}
