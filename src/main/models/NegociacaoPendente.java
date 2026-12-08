package models;

public class NegociacaoPendente implements RegraNegociacao{
    @Override
    public void aceitar(Negociacao negociacao) {
        negociacao.alterarEstado(new NegociacaoAceita());
    }

    @Override
    public void recusar(Negociacao negociacao) {
        negociacao.alterarEstado(new NegociacaoRecusada());
    }

    @Override
    public void concluir(Negociacao negociacao) {
        throw new IllegalStateException("Uma negociação pendente não pode ser concluída.");
    }
    @Override
    public String getDescricao() {
        return "Pendente";
    }
}
