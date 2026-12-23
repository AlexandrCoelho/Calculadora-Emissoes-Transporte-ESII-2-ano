package pt.ipp.estg.datahandler;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.interfaces.IDataImporter;

import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class FatorEnergiaImporter implements IDataImporter {
    private  final Gestao gestao;

    /**
     * Construtor da classe FatorEnergiaImporter.
     *
     * @param gestao A instância de {@link Gestao} onde os fatores energéticos
     * importados serão armazenados.
     */
    public FatorEnergiaImporter(Gestao gestao) {
        this.gestao = gestao;
    }

    /**
     * Valida o nome do ficheiro antes da leitura.
     * Garante que não é null, vazio e possui extensão .csv.
     *
     * @param resourceName nome do ficheiro CSV
     * @throws IllegalArgumentException caso o nome seja inválido
     */
    private void verificarResouceName(String resourceName) {
        if (resourceName == null) {
            throw new IllegalArgumentException("Nome do ficheiro não pode ser null");
        }

        if (resourceName.isBlank()) {
            throw new IllegalArgumentException("Nome do ficheiro não pode ser vazio");
        }

        if (!resourceName.toLowerCase().endsWith(".csv")) {
            throw new IllegalArgumentException("Formato inválido: deve ser CSV");
        }
    }

    /**
     * Implementa a lógica de importação do ficheiro CSV.
     * O ficheiro é carregado usando o ClassLoader para aceder a recursos
     * dentro do classpath da aplicação.
     *
     * @param resourceName O nome do ficheiro CSV, que deve estar no classpath
     * da aplicação (e.g., na pasta "resources").
     * @throws IllegalArgumentException Se o nome do ficheiro for inválido (ver {@link #verificarResouceName(String)}).
     * @throws FileNotFoundException    Se o recurso com o nome especificado não for encontrado no classpath.
     * @throws Exception                Qualquer outra exceção que possa ocorrer durante a leitura do CSV
     * (e.g., {@code NumberFormatException} se os fatores TTW ou WTT não forem válidos,
     * ou {@code IllegalArgumentException} se o tipo de combustível não for válido).
     */
    @Override
    public void importar(String resourceName) throws Exception {
        verificarResouceName(resourceName);

        var inputStream = this.getClass()
                .getClassLoader()
                .getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new FileNotFoundException("Recurso não encontrado: " + resourceName);
        }

        try (CSVReader reader = new CSVReaderBuilder(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))
                .withCSVParser(new CSVParserBuilder().withSeparator(';').build())
                .build()) {

            String[] linha;
            boolean header = true;

            while ((linha = reader.readNext()) != null) {
                if (header) {
                    header = false;
                    continue;
                }

                TipoCombustivel tipo = TipoCombustivel.valueOf(linha[0].trim());
                double ttw = Double.parseDouble(linha[1].trim());
                double wtt = Double.parseDouble(linha[2].trim());

                gestao.adicionarFatorEnergetico(tipo, ttw, wtt);
            }
        }
    }
}
