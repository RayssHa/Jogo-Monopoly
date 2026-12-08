package models;

public interface RegraNegociacao {

    void aceitar(Negociacao negociacao);
    void recusar(Negociacao negociacao);
    void concluir(Negociacao negociacao);
    String getDescricao();
}
