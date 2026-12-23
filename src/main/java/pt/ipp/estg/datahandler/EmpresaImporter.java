package pt.ipp.estg.datahandler;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;

import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.interfaces.IDataImporter;

import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Classe responsável pela importação de empresas através de ficheiros CSV
 * localizados no classpath. Cada linha do ficheiro representa uma empresa,
 * sendo a primeira coluna o nome da mesma.
 */
public class EmpresaImporter implements IDataImporter {

    private final Gestao gestao;

    /**
     * Cria um importador de empresas associado à instância de gestão fornecida.
     *
     * @param gestao gestor de entidades onde serão adicionadas as empresas importadas
     */
    public EmpresaImporter(Gestao gestao) {
        this.gestao = gestao;
    }

    /**
     * Importa empresas de um ficheiro CSV existente no classpath.
     *
     * @param resourceName nome do ficheiro dentro de resources
     * @throws IllegalArgumentException caso o nome do ficheiro seja inválido  (null, vazio ou não seja .csv)
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     * @throws Exception caso ocorra erro ao ler o ficheiro
     */
    @Override
    public void importar(String resourceName) throws Exception {
        verificarResouceName(resourceName);

        try (CSVReader csvReader = criarCsvReader(resourceName)) {
            importarEmpresas(csvReader);
        }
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
     * Cria um leitor CSV validando previamente que o recurso existe.
     *
     * @param resourceName nome do recurso CSV
     * @return leitor configurado para leitura em UTF-8
     * @throws FileNotFoundException caso o ficheiro não seja encontrado no classpath
     */
    private CSVReader criarCsvReader(String resourceName) throws Exception {
        var inputStream = this.getClass()
                .getClassLoader()
                .getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new FileNotFoundException("Recurso não encontrado: " + resourceName);
        }

        return new CSVReaderBuilder(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))
                .withCSVParser(new CSVParserBuilder().withSeparator(';').build())
                .build();
    }

    /**
     * Percorre o ficheiro CSV e adiciona empresas existentes nas respetivas linhas.
     *
     * @param csvReader leitor do ficheiro CSV já validado e inicializado
     * @throws Exception caso ocorra erro ao ler do CSV
     */
    private void importarEmpresas(CSVReader csvReader) throws Exception {
        boolean header = true;
        String[] linha;

        while ((linha = csvReader.readNext()) != null) {
            if (header) {
                header = false;
                continue;
            }

            if (linha.length == 0) {
                continue;
            }

            adicionarEmpresa(linha);
        }
    }

    /**
     * Extrai os dados da linha e regista a empresa no sistema.
     *
     * @param linha colunas da linha do CSV
     */
    private void adicionarEmpresa(String[] linha) {
        String nomeEmpresa = linha[0].trim();

        gestao.adicionarEmpresa(nomeEmpresa);
    }
}
