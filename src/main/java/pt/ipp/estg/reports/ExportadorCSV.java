package pt.ipp.estg.reports;

import com.opencsv.CSVWriter;
import com.opencsv.ICSVWriter;
import pt.ipp.estg.interfaces.IExporterRelatorio;

import java.io.FileWriter;

/**
 * Implementação de IExporterRelatorio que exporta uma TabelaRelatorio
 * para um ficheiro CSV utilizando a biblioteca OpenCSV.
 */
public class ExportadorCSV implements IExporterRelatorio {

    /**
     * Exporta a tabela recebida para um ficheiro CSV.
     *
     * @param tabela  tabela contendo cabeçalhos e linhas do relatório
     * @param caminho caminho e nome do ficheiro CSV a criar
     * @throws Exception se ocorrer erro ao escrever o ficheiro
     */
    @Override
    public void exporter(TabelaRelatorio tabela, String caminho) throws Exception {

        try (CSVWriter writer = new CSVWriter(
                new FileWriter(caminho),
                ';',
                ICSVWriter.NO_QUOTE_CHARACTER,
                ICSVWriter.DEFAULT_ESCAPE_CHARACTER,
                ICSVWriter.DEFAULT_LINE_END
        )) {

            writer.writeNext(tabela.getCabecalhos().toArray(new String[0]));

            for (var linha : tabela.getLinhas()) {
                writer.writeNext(linha.toArray(new String[0]));
            }
        }

    }
}
