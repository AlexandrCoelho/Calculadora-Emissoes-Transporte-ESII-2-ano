package pt.ipp.estg.reports;

import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.interfaces.IGeradorRelatorio;

import java.util.List;

/**
 * Gera um relatório de resumo global com as principais métricas
 * da cadeia de transporte (WTW total, intensidade média e atividade total).
 */
public class RelatorioResumoGlobal implements IGeradorRelatorio {

    /**
     * Gera uma tabela que contem um resumo global das métricas principais
     * calculadas no relatório.
     *
     * @param relatorio objeto com dados globais da cadeia de transporte
     * @return tabela com as métricas principais e os seus valores
     */
    @Override
    public TabelaRelatorio gerar(RelatorioGlobal relatorio) {

        if (relatorio == null) {
            throw new NullPointerException("O relatorio global não pode ser null");
        }

        List<String> header = List.of("Metrica", "Valor");

        TabelaRelatorio tabela = new TabelaRelatorio(header);

        tabela.addLinha("WTW Total (kgCO2e)", format(relatorio.getEmissoesTotais()));
        tabela.addLinha("Intensidade Media (kgCO2e/km)", format(relatorio.getIntensidadeMedia()));
        tabela.addLinha("Atividade Total", format(relatorio.getDistanciaTotal()));

        return tabela;
    }

    /**
     * Formata um número para 4 casas decimais para apresentação.
     *
     * @param valor valor numérico a formatar
     * @return valor formatado em string
     */
    private String format(double valor) {
        return String.format("%.4f", valor);
    }
}
