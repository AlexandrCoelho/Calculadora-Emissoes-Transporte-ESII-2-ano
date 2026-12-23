package pt.ipp.estg.reports;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import pt.ipp.estg.calculo.ItemResultado;
import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.enums.TipoCalculo;
import pt.ipp.estg.enums.TipoTCE; // Import necessário para o construtor do Gestor

import java.util.List;

public class RelatorioPorCaracteristicaTest {
    private RelatorioGlobal relatorioGlobal;

    private final String CAMINHO_SAIDA_TESTE = "saida_teste.csv";

    @BeforeEach
    void setUp() {
        relatorioGlobal = new RelatorioGlobal();
    }

    /**
     * Helper: Adiciona dados dummy ao relatório para testes de sucesso.
     */
    private void adicionarDadosAoRelatorio() {
        ItemResultado item1 = new ItemResultado(10.0, 5.0, 15.0, 0.5, 100.0, TipoCalculo.PRIMARIO, null);
        ItemResultado item2 = new ItemResultado(20.0, 10.0, 30.0, 0.8, 200.0, TipoCalculo.SECUNDARIO, null);

        relatorioGlobal.adicionarItem(item1);
        relatorioGlobal.adicionarItem(item2);
    }

    //[ECP_RPC_01]
    @Test
    public void gerar_RelatorioPreenchido_ExecutaComSucesso() {
        adicionarDadosAoRelatorio();

        GestorRelatorios gestor = new GestorRelatorios(
                "RelatorioPorCaracteristica",
                relatorioGlobal,
                CAMINHO_SAIDA_TESTE,
                null,
                null
        );

        assertDoesNotThrow(() -> gestor.executar());
    }

    //[ECP_RPC_02]
    @Test
    public void gerar_RelatorioVazio_LancaExcecao() {
        RelatorioGlobal relatorioCorrompido = new RelatorioGlobal() {
            @Override
            public List<ItemResultado> getResultadosDetalhados() {
                return null;
            }
        };

        GestorRelatorios gestor = new GestorRelatorios(
                "RelatorioPorCaracteristica",
                relatorioCorrompido,
                CAMINHO_SAIDA_TESTE,
                null,
                null
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> gestor.executar()
        );

        assertEquals("O relatório não contém dados válidos.", exception.getMessage());
    }
}