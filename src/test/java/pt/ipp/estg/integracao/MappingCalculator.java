package pt.ipp.estg.integracao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.calculo.CalculadoraEmissoes;
import pt.ipp.estg.calculo.ItemResultado;
import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.datahandler.*;
import pt.ipp.estg.datamapping.Gestao;

import static org.junit.jupiter.api.Assertions.*;

class MappingCalculator {
    private Gestao gestao;

    /**
     * Preparação do ambiente de teste.
     *
     * Antes de cada teste:
     *  - o estado global é limpo
     *  - os ficheiros CSV reais são importados
     *  - o sistema fica num estado consistente e reprodutível
     */
    @BeforeEach
    void setup() throws Exception {
        gestao = Gestao.getInstance();
        gestao.limparEmpresas();
        gestao.limparCadeia();
        gestao.limparFatorEnergetico();

        new EmpresaImporter(gestao).importar("empresas.csv");
        new VeiculoImporter(gestao).importar("veiculos.csv");
        new HubImporter(gestao).importar("hubs.csv");
        new FatorEnergiaImporter(gestao).importar("fatoresEnergeticos.csv");
        new CadeiaImporter(gestao).importar("cadeia.csv");
    }

    /**
     * Teste de integração do cálculo de emissões sobre dados reais.
     *
     * Valida que:
     *  - a cadeia de transporte é corretamente processada
     *  - os cálculos produzem valores numéricos coerentes
     *  - os resultados do primeiro transporte correspondem
     *    aos valores esperados com base nos CSV fornecidos
     *
     * Este teste confirma a correta integração
     * entre Data Mapping e Calculator.
     */
    @Test
    void calcularCadeia_dadosReaisCsv_resultadosCorretosParaPrimeiroTransporte() {
        CalculadoraEmissoes calculadora = new CalculadoraEmissoes();

        RelatorioGlobal relatorio = calculadora.calcularCadeia(gestao.getCadeias().getFirst());

        assertNotNull(relatorio);
        assertEquals(4, relatorio.getResultadosDetalhados().size());

        ItemResultado item = relatorio.getResultadosDetalhados().getFirst();

        assertEquals(173.80, item.getEmissoesTTW(), 0.001);
        assertEquals(20.90, item.getEmissoesWTT(), 0.001);
        assertEquals(194.70, item.getEmissoesTotalWTW(), 0.001);

        assertEquals(5000.0, item.getAtividade(), 0.001);
        assertEquals(0.03894, item.getIntensidade(), 0.0001);

        assertTrue(relatorio.getEmissoesTotais() > 0);
        assertTrue(relatorio.getDistanciaTotal() > 0);
        assertTrue(relatorio.getIntensidadeMedia() > 0);
    }
}
