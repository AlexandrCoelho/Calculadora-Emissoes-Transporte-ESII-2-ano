package pt.ipp.estg.datahandler;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.enums.UnidadeEnergia;
import pt.ipp.estg.interfaces.IDataImporter;

import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Classe responsável pela importação de Hubs através de ficheiros CSV.
 * Espera-se um formato CSV onde cada linha contém os dados do Hub
 * e o nome da Empresa à qual pertence.
 */
public class HubImporter implements IDataImporter {

    private final Gestao gestao;

    /**
     * Cria um importador de hubs associado à instância de gestão fornecida.
     *
     * @param gestao gestor de entidades onde serão adicionados os hubs importados
     */
    public HubImporter(Gestao gestao) {
        this.gestao = gestao;
    }

    /**
     * Importa hubs de um ficheiro CSV existente no classpath.
     *
     * @param resourceName nome do ficheiro dentro de resources
     * @throws IllegalArgumentException caso o nome do ficheiro seja inválido
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     * @throws Exception caso ocorra erro ao ler o ficheiro ou processar dados
     */
    @Override
    public void importar(String resourceName) throws Exception {
        verificarResouceName(resourceName);

        try (CSVReader csvReader = criarCsvReader(resourceName)) {
            importarHubs(csvReader);
        }
    }

    /**
     * Valida o nome do ficheiro antes da leitura.
     * Garante que não é null, vazio e possui extensão .csv.
     *
     * @param resourceName nome do ficheiro CSV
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
     * Percorre o ficheiro CSV e processa cada linha para adicionar Hubs.
     *
     * @param csvReader leitor do ficheiro CSV já validado e inicializado
     * @throws Exception caso ocorra erro ao ler do CSV
     */
    private void importarHubs(CSVReader csvReader) throws Exception {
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

            adicionarHub(linha);
        }
    }

    /**
     * Extrai os dados da linha e adiciona o Hub à Empresa correspondente.
     * Estrutura esperada: NomeEmpresa;NomeHub;Morada;Consumo;Unidade
     *
     * @param linha array com as colunas do CSV
     */
    private void adicionarHub(String[] linha) {
        if (linha.length < 5) {
            return;
        }

        String nomeEmpresa = linha[0].trim();
        String nomeHub = linha[1].trim();
        String morada = linha[2].trim();

        try {
            double consumo = Double.parseDouble(linha[3].trim().replace(",", "."));
            UnidadeEnergia unidade = UnidadeEnergia.valueOf(linha[4].trim().toUpperCase());

            Empresa empresa = gestao.getEmpresaByNome(nomeEmpresa);

            if (empresa != null) {
                empresa.adicionarHub(nomeHub, morada, consumo, unidade);
            } else {
                System.err.println("Empresa não encontrada: " + nomeEmpresa);
            }

        } catch (IllegalArgumentException e) {
            System.err.println("Erro ao processar linha do Hub: " + e.getMessage());
        }
    }
}