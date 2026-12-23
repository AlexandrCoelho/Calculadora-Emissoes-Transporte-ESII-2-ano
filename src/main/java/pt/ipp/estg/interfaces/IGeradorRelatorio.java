package pt.ipp.estg.interfaces;

import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.reports.TabelaRelatorio;

/**
 * Interface base para todos os geradores de relatórios.
 * Cada implementação cria uma tabela com dados específicos.
 */
public interface IGeradorRelatorio {

    /**
     * Gera uma tabela de relatório com base nos dados calculados.
     *
     * @param relatorio dados da cadeia de transporte
     * @return tabela com linhas e colunas para exportação
     */
    TabelaRelatorio gerar(RelatorioGlobal relatorio);
}