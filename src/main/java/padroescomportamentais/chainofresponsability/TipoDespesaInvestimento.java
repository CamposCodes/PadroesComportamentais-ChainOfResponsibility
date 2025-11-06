package padroescomportamentais.chainofresponsability;

public class TipoDespesaInvestimento implements TipoDespesa {

    private static TipoDespesaInvestimento tipoDespesaInvestimento = new TipoDespesaInvestimento();

    private TipoDespesaInvestimento() {
    };

    public static TipoDespesaInvestimento getTipoDespesaInvestimento() {
        return tipoDespesaInvestimento;
    }
}
