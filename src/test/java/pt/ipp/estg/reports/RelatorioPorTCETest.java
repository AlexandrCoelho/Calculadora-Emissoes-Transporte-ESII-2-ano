package pt.ipp.estg.reports;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.calculo.ItemResultado;
import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.enums.TipoCalculo;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes TDD para o gerador de relatórios por TCE.
 * Refatorado de acordo com a nova tabela ECP (sem validação de relatório nulo).
 */
class RelatorioPorTCETest {

    private RelatorioGlobal relatorioValido;
    private final String CAMINHO_SAIDA_TESTE = "teste_saida_tce.csv";

    @BeforeEach
    void setUp() {
        relatorioValido = new RelatorioGlobal();
    }

    /**
     * Helper: Adiciona dados dummy ao relatório para testes de sucesso.
     */
    private void adicionarDadosAoRelatorio() {
        ItemResultado item1 = new ItemResultado(10.0, 5.0, 15.0, 0.5, 100.0, TipoCalculo.PRIMARIO, null);
        ItemResultado item2 = new ItemResultado(20.0, 10.0, 30.0, 0.8, 200.0, TipoCalculo.SECUNDARIO, null);

        relatorioValido.adicionarItem(item1);
        relatorioValido.adicionarItem(item2);
    }

    // [ECP_RPTCE_01]
    @Test
    void gerar_RelatorioVazio_ExecutaComSucesso() {
        GestorRelatorios gestor = new GestorRelatorios(
                "RelatorioPorTCE",
                relatorioValido,
                CAMINHO_SAIDA_TESTE,
                null,
                null
        );

        assertDoesNotThrow(() -> gestor.executar());
    }

    // [ECP_RPTCE_01]
    @Test
    void gerar_RelatorioPreenchido_ExecutaComSucesso() {
        adicionarDadosAoRelatorio();

        GestorRelatorios gestor = new GestorRelatorios(
                "RelatorioPorTCE",
                relatorioValido,
                CAMINHO_SAIDA_TESTE,
                null,
                null
        );

        assertDoesNotThrow(() -> gestor.executar());
    }

    // [ECP_RPTCE_02]
    @Test
    void gerar_RelatorioComListaNula_ThrowsException() {

        RelatorioGlobal relatorioCorrompido = new RelatorioGlobal() {
            @Override
            public List<ItemResultado> getResultadosDetalhados() {
                return null;
            }
        };

        GestorRelatorios gestor = new GestorRelatorios(
                "RelatorioPorTCE",
                relatorioCorrompido,
                CAMINHO_SAIDA_TESTE,
                null,
                null
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> gestor.executar()
        );

        assertEquals("O relatório não contém dados válidos (lista nula).", exception.getMessage());
    }
}