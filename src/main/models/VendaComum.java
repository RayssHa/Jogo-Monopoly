package models;

import java.math.BigDecimal;

public class VendaComum implements RegraVenda{

    @Override
    public BigDecimal calcularValorVenda(Propriedade propriedade) {
        if (propriedade == null) {
            throw new IllegalArgumentException(
                    "A propriedade não pode ser nula."
            );
        }
        //vou criar regra aletaoria só para teste
        return propriedade.getValorCompra().multiply(new BigDecimal("0.50"));
    }
}
