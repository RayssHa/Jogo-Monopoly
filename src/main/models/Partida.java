package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Partida {
    private List<Jogador> jogadores;
    private Tabuleiro tabuleiro;

    private Dado primeiroDado;
    private Dado segundoDado;

    private GerenciadorTurno gerenciadorTurno;
    private RegraPartida estado;

    public Partida(Tabuleiro tabuleiro) {
        if (tabuleiro == null) {
            throw new IllegalArgumentException("Tabuleiro inválido.");
        }

        this.tabuleiro = tabuleiro;
        this.jogadores = new ArrayList<>();

        this.primeiroDado = new Dado();
        this.segundoDado = new Dado();

        this.estado = new PartidaNaoIniciada();
    }

    public void adicionarJogador(Jogador jogador) {
        if (jogador == null) {
            throw new IllegalArgumentException("Jogador inválido.");
        }

        if (!(estado instanceof PartidaNaoIniciada)) {
            throw new IllegalStateException(
                    "Não é possível adicionar jogadores após o início."
            );
        }

        jogadores.add(jogador);
    }

    public int contarJogadoresAtivos() {
        int quantidade = 0;

        for (Jogador jogador : jogadores) {
            if (jogador.podeJogar()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public void iniciar() {
        gerenciadorTurno = new GerenciadorTurno(jogadores);
        estado.iniciar(this);
    }

    public void encerrar() {
        estado.encerrar(this);
    }

    public int lancarDados() {
        return primeiroDado.lancar() + segundoDado.lancar();
    }

    public void alterarEstado(RegraPartida novoEstado) {
        if (novoEstado == null) {
            throw new IllegalArgumentException("Estado inválido.");
        }

        estado = novoEstado;
    }

    public List<Jogador> getJogadores() {
        return Collections.unmodifiableList(jogadores);
    }

    public Tabuleiro getTabuleiro() {
        return tabuleiro;
    }

    public GerenciadorTurno getGerenciadorTurno() {
        return gerenciadorTurno;
    }

    public RegraPartida getEstado() {
        return estado;
    }

    public Jogador obterVencedor() {
        Jogador vencedor = null;

        for (Jogador jogador : jogadores) {
            if (jogador.podeJogar()) {
                if (vencedor != null) {
                    return null;
                }

                vencedor = jogador;
            }
        }

        return vencedor;
    }
}
