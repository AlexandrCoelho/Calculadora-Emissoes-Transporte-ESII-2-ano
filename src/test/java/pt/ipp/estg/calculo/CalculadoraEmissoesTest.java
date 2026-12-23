package pt.ipp.estg.calculo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.*;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.enums.UnidadeEnergia;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraEmissoesTest {

    private CalculadoraEmissoes calculadora;
    private CadeiaTransporte cadeia;

    @BeforeEach
    void setUp() {
        Gestao gestao = Gestao.getInstance();
        gestao.limparFatorEnergetico();

        gestao.adicionarFatorEnergetico(TipoCombustivel.DIESEL, 3.16, 0.38);
        gestao.adicionarFatorEnergetico(TipoCombustivel.ELETRICO, 0, 0.38);

        calculadora = new CalculadoraEmissoes();

        cadeia = new CadeiaTransporte("Cadeia Teste", "", new ArrayList<>());
    }


    /**
     * Método auxiliar para adicionar uma Operação de Transporte à cadeia.
     */

    private void adicionarTransporte() {

        Veiculo veiculo = new Veiculo("AA-00-00", null, TipoCombustivel.DIESEL, null, 0.0, 0.0);


        OperacaoTransporte op = new OperacaoTransporte(1, "Transporte Teste", 100.0, 50.0, 10.0, 10.0, veiculo);

        cadeia.getElementos().add(op);
    }

    /**
     * Método auxiliar para adicionar uma Operação de Hub à cadeia.
     * Corrigido de acordo com as classes Hub e OperacaoHub fornecidas.
     */
    private void adicionarHub() {
        Hub hub = new Hub("Hub Teste", "Rua X", 0.0, UnidadeEnergia.KWH);

        OperacaoHub op = new OperacaoHub(1, "Operacao Hub", 24.0, hub, 5.0, 10.0);

        cadeia.getElementos().add(op);
    }

    @Test
    void calcularCadeia_cadeiaNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                calculadora.calcularCadeia(null)
        );
    }

    @Test
    void calcularCadeia_listaVazia_retornaRelatorioVazio() {
        RelatorioGlobal relatorio = calculadora.calcularCadeia(cadeia);

        assertNotNull(relatorio);
        assertEquals(0.0, relatorio.getEmissoesTotais(), 0.001);
        assertTrue(relatorio.getResultadosDetalhados().isEmpty());
    }

    @Test
    void calcularCadeia_umElemento_retornaRelatorioUnico() {
        adicionarTransporte();

        RelatorioGlobal relatorio = calculadora.calcularCadeia(cadeia);

        assertNotNull(relatorio);
        assertEquals(1, relatorio.getResultadosDetalhados().size());
        assertTrue(relatorio.getEmissoesTotais() >= 0);
    }

    @Test
    void calcularCadeia_variosElementosMistos_retornaSomaCorreta() {
        adicionarTransporte();
        adicionarHub();

        RelatorioGlobal relatorio = calculadora.calcularCadeia(cadeia);

        assertNotNull(relatorio);
        assertEquals(2, relatorio.getResultadosDetalhados().size());

        double somaIndividual = relatorio.getResultadosDetalhados().stream()
                .mapToDouble(ItemResultado::getEmissoesTotalWTW)
                .sum();

        assertEquals(somaIndividual, relatorio.getEmissoesTotais(), 0.001);
    }



    @Test
    void calcularCadeia_apenasTransportes_sucesso() {
        adicionarTransporte();
        adicionarTransporte();

        RelatorioGlobal relatorio = calculadora.calcularCadeia(cadeia);

        assertNotNull(relatorio);
        assertEquals(2, relatorio.getResultadosDetalhados().size());
    }

    @Test
    void calcularCadeia_apenasHubs_sucesso() {
        adicionarHub();
        adicionarHub();

        RelatorioGlobal relatorio = calculadora.calcularCadeia(cadeia);

        assertNotNull(relatorio);
        assertEquals(2, relatorio.getResultadosDetalhados().size());
    }
}
