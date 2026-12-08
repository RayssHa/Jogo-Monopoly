package models;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTurno {

    private List<Jogador> jogadores;
    private int indiceAtual;

    public GerenciadorTurno(List<Jogador> jogadores) {
        if (jogadores == null || jogadores.isEmpty()) {
            throw new IllegalArgumentException(
                    "A partida precisa ter pelo menos um jogador."
            );
        }

        if (jogadores.contains(null)) {
            throw new IllegalArgumentException(
                    "A lista não pode conter jogadores nulos."
            );
        }

        this.jogadores = new ArrayList<>(jogadores);
        this.indiceAtual = 0;
    }

    public Jogador getJogadorAtual() {
        if (jogadores.isEmpty()) {
            return null;
        }

        return jogadores.get(indiceAtual);
    }

    public void avancarTurno() {
        if (jogadores.isEmpty()) {
            throw new IllegalStateException("Não existem jogadores.");
        }

        for (int i = 0; i < jogadores.size(); i++) {
            indiceAtual = (indiceAtual + 1) % jogadores.size();

            if (getJogadorAtual().podeJogar()) {
                return;
            }
        }

        throw new IllegalStateException(
                "Não existe jogador ativo para jogar."
        );
    }
}
