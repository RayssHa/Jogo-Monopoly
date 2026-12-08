package services;

import models.*;

public class PartidaService {

    private final ContextoCasa contextoCasa;

    public PartidaService(ContextoCasa contextoCasa) {
        if (contextoCasa == null) {
            throw new IllegalArgumentException("O contexto da casa não pode ser nulo.");
        }
        this.contextoCasa = contextoCasa;
    }

    public void executarTurno(Partida partida) {

        if (partida == null) {
            throw new IllegalArgumentException( "A partida não pode ser nula."
            );
        }
        if (!(partida.getEstado() instanceof PartidaEmAndamento)) {
            throw new IllegalStateException(
                    "Não é possível executar um turno: a partida não está em andamento."
            );
        }
        if (verificarEncerramento(partida)) {
            return;
        }

        Jogador jogador = partida.getGerenciadorTurno().getJogadorAtual();

        if (!jogador.podeJogar()) {
            System.out.println(
                    jogador.getNome() + " não pode jogar neste turno."
            );

            partida.getGerenciadorTurno().avancarTurno();
            return;
        }

        System.out.println("\n-----------------------------------");
        System.out.println("Vez de: " + jogador.getNome());
        System.out.println("Saldo: R$ " + jogador.getSaldo());

        // Lançar os dois dados
        int total = partida.lancarDados();

        System.out.println("Resultado dos dois dados: " + total);

        // Guardar a posição anterior
        int posicaoAnterior = jogador.getPosicao();

        // Movimentar o jogador
        Tabuleiro tabuleiro = partida.getTabuleiro();

        jogador.mover(total, tabuleiro.getCasas().size());

        System.out.println(jogador.getNome() + " avançou para a posição "+ jogador.getPosicao()
        );

        // Verificar se passou pelo início
        if (total > 0 && jogador.getPosicao() <= posicaoAnterior && jogador.getPosicao() != 0) {

            System.out.println(
                    jogador.getNome() + " passou pelo início!"
            );

            Casa casaInicial = tabuleiro.obterCasa(0);

            if (casaInicial instanceof CasaInicial) {

                CasaInicial inicio = (CasaInicial) casaInicial;

                contextoCasa.receberRecompensa(
                        jogador,
                        inicio.getRecompensa()
                );
            }
        }

        // Identificar a casa de destino
        Casa casa = tabuleiro.obterCasa(jogador.getPosicao());

        System.out.println("Casa: " + casa.getNome());

        casa.executarAcao(jogador, contextoCasa);

        // Verificar se a partida terminou por falência
        if (verificarEncerramento(partida)) {
            return;
        }

        // Passar para o próximo jogador
        partida.getGerenciadorTurno().avancarTurno();

        System.out.println("Fim do turno de " + jogador.getNome());
    }

    private boolean verificarEncerramento(Partida partida) {
        if (partida.contarJogadoresAtivos() > 1) {
            return false;
        }
        partida.encerrar();
        System.out.println("\n==================================");
        System.out.println("        FIM DA PARTIDA");

        Jogador vencedor = partida.obterVencedor();

        if (vencedor != null) {
            System.out.println("Vencedor: " + vencedor.getNome());
            System.out.println("Saldo final: R$ " + vencedor.getSaldo());
        } else {
            System.out.println("A partida terminou sem vencedor.");
            System.out.println("Todos os jogadores faliram.");
        }

        return true;
    }
}
