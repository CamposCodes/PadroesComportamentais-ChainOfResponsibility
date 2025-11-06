package padroescomportamentais.chainofresponsability;

public class TipoDespesaConsultoria implements TipoDespesa {

    private static TipoDespesaConsultoria tipoDespesaConsultoria = new TipoDespesaConsultoria();

    private TipoDespesaConsultoria() {
    };

    public static TipoDespesaConsultoria getTipoDespesaConsultoria() {
        return tipoDespesaConsultoria;
    }
}
