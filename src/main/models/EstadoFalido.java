package models;

public class EstadoFalido implements EstadoJogador{
    @Override
    public void jogar(Jogador jogador) {
        System.out.println(jogador.getNome() + " está falido e não pode jogar:X.");
    }

    @Override
    public boolean podeJogar() {
        return false;
    }

    @Override
    public boolean podeComprarPropriedade() {
        return false;
    }

    @Override
    public boolean podeNegociar() {
        return false;
    }

    @Override
    public String getDescricao() {
        return "Falido";
    }

    @Override
    public boolean podeConstruir() {
        return false;
    }
}
