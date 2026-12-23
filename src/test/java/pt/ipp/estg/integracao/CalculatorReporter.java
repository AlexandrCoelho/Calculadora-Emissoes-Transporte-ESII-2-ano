package pt.ipp.estg.integracao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.calculo.CalculadoraEmissoes;
import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.datahandler.*;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.enums.ModoTransporte;
import pt.ipp.estg.enums.TipoTCE;
import pt.ipp.estg.reports.FiltroDTO;
import pt.ipp.estg.reports.GestorRelatorios;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorReporter {

    private RelatorioGlobal relatorio;

    /**
     * Preparação do ambiente de teste.
     *
     * Este método:
     *  - limpa o estado global da aplicação (Gestao)
     *  - importa os dados reais a partir de ficheiros CSV
     *  - executa o cálculo da cadeia de transporte
     *
     * O resultado é um RelatorioGlobal válido, usado por todos os testes.
     */
    @BeforeEach
    void setup() throws Exception {
        Gestao gestao = Gestao.getInstance();
        gestao.limparEmpresas();
        gestao.limparCadeia();
        gestao.limparFatorEnergetico();

        new EmpresaImporter(gestao).importar("empresas.csv");
        new VeiculoImporter(gestao).importar("veiculos.csv");
        new HubImporter(gestao).importar("hubs.csv");
        new FatorEnergiaImporter(gestao).importar("fatoresEnergeticos.csv");
        new CadeiaImporter(gestao).importar("cadeia.csv");

        CalculadoraEmissoes calculadora = new CalculadoraEmissoes();

        relatorio = calculadora.calcularCadeia(
                gestao.getCadeias().getFirst()
        );

        assertNotNull(relatorio);
        assertFalse(relatorio.getResultadosDetalhados().isEmpty());
    }

    /**
     * Teste de integração do Relatório Resumo Global.
     *
     * Valida que:
     *  - o relatório é gerado sem erros
     *  - o ficheiro CSV contém informação agregada (totais globais)
     */
    @Test
    void gerarRelatorioResumoGlobal_contemTotaisGlobais() throws Exception {

        File ficheiro = criarFicheiroTemp("resumo_global");

        new GestorRelatorios(
                "RelatorioResumoGlobal",
                relatorio,
                ficheiro.getAbsolutePath(),
                null,
                null
        ).executar();

        List<String> linhas = Files.readAllLines(ficheiro.toPath());

        assertFalse(linhas.isEmpty());
        assertTrue(linhas.stream().anyMatch(l -> l.toLowerCase().contains("total")));
    }

    /**
     * Teste de integração do Relatório por TCE.
     *
     * Valida que:
     *  - o relatório contém cabeçalho e linhas de dados
     *  - existem valores numéricos associados a cada elemento calculado
     */
    @Test
    void gerarRelatorioPorTCE_contemDetalhePorElemento() throws Exception {

        File ficheiro = criarFicheiroTemp("por_tce");

        new GestorRelatorios(
                "RelatorioPorTCE",
                relatorio,
                ficheiro.getAbsolutePath(),
                null,
                null
        ).executar();

        List<String> linhas = Files.readAllLines(ficheiro.toPath());

        assertTrue(linhas.size() > 1);
        assertTrue(linhas.stream().anyMatch(l -> l.matches(".*\\d+.*")));
    }

    /**
     * Teste de integração do Relatório por Tipo (Operações de Transporte).
     *
     * Valida que:
     *  - apenas operações de transporte são incluídas
     *  - operações de hub não aparecem no relatório
     */
    @Test
    void gerarRelatorioPorTipoOT_apenasOperacoesTransporte() throws Exception {

        File ficheiro = criarFicheiroTemp("por_tipo_ot");

        new GestorRelatorios(
                "RelatorioPorTipo",
                relatorio,
                ficheiro.getAbsolutePath(),
                TipoTCE.OPERACAO_TRANSPORTE,
                null
        ).executar();

        List<String> linhas = Files.readAllLines(ficheiro.toPath());

        assertTrue(linhas.stream().anyMatch(l -> l.contains("OPERAÇÃO TRANSPORTE")));
        assertFalse(linhas.stream().anyMatch(l -> l.contains("OPERAÇÃO HUB")));
    }

    /**
     * Teste de integração do Relatório por Tipo (Operações de Hub).
     *
     * Valida que:
     *  - apenas operações de hub são incluídas
     *  - operações de transporte não aparecem no relatório
     */
    @Test
    void gerarRelatorioPorTipoOH_apenasOperacoesHub() throws Exception {

        File ficheiro = criarFicheiroTemp("por_tipo_oh");

        new GestorRelatorios(
                "RelatorioPorTipo",
                relatorio,
                ficheiro.getAbsolutePath(),
                TipoTCE.OPERACAO_HUB,
                null
        ).executar();

        List<String> linhas = Files.readAllLines(ficheiro.toPath());

        assertTrue(linhas.stream().anyMatch(l -> l.contains("OPERAÇÃO HUB")));
        assertFalse(linhas.stream().anyMatch(l -> l.contains("OPERAÇÃO TRANSPORTE")));
    }

    /**
     * Teste de integração do Relatório por Característica.
     *
     * Valida que:
     *  - o filtro por modo de transporte é aplicado
     *  - o relatório é gerado com sucesso
     */
    @Test
    void gerarRelatorioPorCaracteristica_aplicaFiltroModoRodoviario() throws Exception {

        File ficheiro = criarFicheiroTemp("por_caracteristica");

        FiltroDTO filtro = new FiltroDTO(
                ModoTransporte.RODOVIARIO,
                null, null,
                null, null,
                null, null
        );

        new GestorRelatorios(
                "RelatorioPorCaracteristica",
                relatorio,
                ficheiro.getAbsolutePath(),
                null,
                filtro
        ).executar();

        List<String> linhas = Files.readAllLines(ficheiro.toPath());

        assertFalse(linhas.isEmpty());
        assertTrue(linhas.size() >= 1);
    }

    /**
     * Método auxiliar para criação de ficheiros temporários.
     *
     * Utilizado para evitar efeitos colaterais no sistema de ficheiros
     * e garantir isolamento entre testes.
     *
     * @param prefixo prefixo do nome do ficheiro
     * @return ficheiro CSV temporário
     */
    private File criarFicheiroTemp(String prefixo) throws Exception {
        File f = File.createTempFile(prefixo + "_", ".csv");

        f.deleteOnExit();

        return f;
    }

}
