package pt.ipp.estg.reports;

import org.junit.jupiter.api.Test;
import pt.ipp.estg.calculo.RelatorioGlobal;

import static org.junit.jupiter.api.Assertions.*;

class RelatorioGlobalTestes {

    // [ECP_RG_01]
    @Test
    void gerar_relatorioValido_naoDeveFalhar() {
        RelatorioGlobal r = new RelatorioGlobal();
        RelatorioResumoGlobal gerador = new RelatorioResumoGlobal();

        TabelaRelatorio tabela = gerador.gerar(r);

        assertNotNull(tabela);
        assertEquals(3, tabela.getLinhas().size());
    }

    // [ECP_RG_02]
    @Test
    void gerar_relatorioNulo_deveLancarExcecao() {
        RelatorioResumoGlobal gerador = new RelatorioResumoGlobal();

        assertThrows(NullPointerException.class, () -> gerador.gerar(null));
    }

}
