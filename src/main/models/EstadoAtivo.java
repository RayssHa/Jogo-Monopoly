package models;

public class EstadoAtivo implements EstadoJogador{
    @Override
    public void jogar(Jogador jogador) {
        System.out.println(jogador.getNome() + " está jogando......");
    }

    @Override
    public boolean podeJogar() {
        return true;
    }

    @Override
    public boolean podeComprarPropriedade() {
        return true;
    }

    @Override
    public boolean podeNegociar() {
        return true;
    }

    @Override
    public String getDescricao() {
        return "Ativo";
    }

    @Override
    public boolean podeConstruir() {
        return true;
    }
}
