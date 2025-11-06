package padroescomportamentais.chainofresponsability;

public class AprovadorAnalista extends Aprovador {

    public AprovadorAnalista(Aprovador superior) {
        listaDespesas.add(TipoDespesaMaterial.getTipoDespesaMaterial());
        setAprovadorSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "Analista";
    }

}
