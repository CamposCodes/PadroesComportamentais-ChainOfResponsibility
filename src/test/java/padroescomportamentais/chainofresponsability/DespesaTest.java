package padroescomportamentais.chainofresponsability;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes da Cadeia de Aprovação de Despesas")
class DespesaTest {

    AprovadorCEO ceo;
    AprovadorDiretor diretor;
    AprovadorGerente gerente;
    AprovadorAnalista analista;

    @BeforeEach
    void setUp() {
        ceo = new AprovadorCEO(null);
        diretor = new AprovadorDiretor(ceo);
        gerente = new AprovadorGerente(diretor);
        analista = new AprovadorAnalista(gerente);
    }

    @Test
    @DisplayName("Deve retornar Analista para aprovação de Material")
    void deveRetornarAnalistaParaAprovacaoMaterial() {
        String resultado = analista.aprovarDespesa(new Despesa(TipoDespesaMaterial.getTipoDespesaMaterial()));
        assertEquals("Analista", resultado);
    }

    @Test
    @DisplayName("Deve retornar Gerente para aprovação de Viagem")
    void deveRetornarGerenteParaAprovacaoViagem() {
        String resultado = analista.aprovarDespesa(new Despesa(TipoDespesaViagem.getTipoDespesaViagem()));
        assertEquals("Gerente", resultado);
    }

    @Test
    @DisplayName("Deve retornar Diretor para aprovação de Equipamento")
    void deveRetornarDiretorParaAprovacaoEquipamento() {
        String resultado = analista.aprovarDespesa(new Despesa(TipoDespesaEquipamento.getTipoDespesaEquipamento()));
        assertEquals("Diretor", resultado);
    }

    @Test
    @DisplayName("Deve retornar CEO para aprovação de Investimento")
    void deveRetornarCEOParaAprovacaoInvestimento() {
        String resultado = analista.aprovarDespesa(new Despesa(TipoDespesaInvestimento.getTipoDespesaInvestimento()));
        assertEquals("CEO", resultado);
    }

    @Test
    @DisplayName("Deve retornar Sem aprovacao para aprovação de Consultoria")
    void deveRetornarSemAprovacaoParaAprovacaoConsultoria() {
        String resultado = analista.aprovarDespesa(new Despesa(TipoDespesaConsultoria.getTipoDespesaConsultoria()));
        assertEquals("Sem aprovacao", resultado);
    }

}
