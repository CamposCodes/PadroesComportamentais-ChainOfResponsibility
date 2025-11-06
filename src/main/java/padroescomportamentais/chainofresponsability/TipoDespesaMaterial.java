package padroescomportamentais.chainofresponsability;

public class TipoDespesaMaterial implements TipoDespesa {

    private static TipoDespesaMaterial tipoDespesaMaterial = new TipoDespesaMaterial();

    private TipoDespesaMaterial() {
    };

    public static TipoDespesaMaterial getTipoDespesaMaterial() {
        return tipoDespesaMaterial;
    }

}
