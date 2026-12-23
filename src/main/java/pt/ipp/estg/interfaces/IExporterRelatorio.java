package pt.ipp.estg.interfaces;


import pt.ipp.estg.reports.TabelaRelatorio;

/**
 * Interface responsável pela exportação de uma TabelaRelatorio
 * para um formato externo.
 *
 * Cada implementação define como os dados devem ser gravados
 * no ficheiro indicado.
 */
public interface IExporterRelatorio {

    /**
     * Exporta a tabela de relatório para o caminho especificado.
     *
     * @param tabela  estrutura tabular contendo cabeçalhos e linhas já preparadas
     * @param caminho caminho (incluindo nome do ficheiro) onde o relatório será gravado
     *
     * @throws Exception se ocorrer qualquer erro durante a escrita do ficheiro
     */
    void exporter(TabelaRelatorio tabela, String caminho) throws Exception;

}
