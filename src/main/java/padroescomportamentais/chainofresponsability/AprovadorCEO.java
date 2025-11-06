package padroescomportamentais.chainofresponsability;

public class AprovadorCEO extends Aprovador {

    public AprovadorCEO(Aprovador superior) {
        listaDespesas.add(TipoDespesaInvestimento.getTipoDespesaInvestimento());
        setAprovadorSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "CEO";
    }

}
