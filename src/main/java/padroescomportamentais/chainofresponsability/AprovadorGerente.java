package padroescomportamentais.chainofresponsability;

public class AprovadorGerente extends Aprovador {

    public AprovadorGerente(Aprovador superior) {
        listaDespesas.add(TipoDespesaViagem.getTipoDespesaViagem());
        setAprovadorSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "Gerente";
    }
}
