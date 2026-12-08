package models;

public class EstadoPreso implements EstadoJogador{
    @Override
    public void jogar(Jogador jogador) {
        System.out.println(jogador.getNome() + " está na prisão##.");
    }

    @Override
    public boolean podeJogar() {
        return true;
    }

    @Override
    public boolean podeComprarPropriedade() {
        return false;
    }

    @Override
    public boolean podeNegociar() {
        return true;
    }

    @Override
    public String getDescricao() {
        return "Preso";
    }

    @Override
    public boolean podeConstruir() {
        return true;
    }
}
