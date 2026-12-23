package pt.ipp.estg.datahandler;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import pt.ipp.estg.datamapping.CadeiaTransporte;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.datamapping.Hub;
import pt.ipp.estg.interfaces.IDataImporter;

import javax.management.InstanceNotFoundException;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Classe responsável pela importação de dados de Operações de Cadeia de Transporte a partir de ficheiros CSV.
 * <p>
 * Esta classe implementa a interface {@link IDataImporter} e utiliza a biblioteca OpenCSV
 * para processar ficheiros. O ficheiro CSV pode conter linhas de definição da cadeia ("CAD"),
 * operações de transporte ("TO") e operações de Hub ("HO").
 * </p>
 */
public class CadeiaImporter implements IDataImporter {

    /**
     * Instância única (Singleton) da classe de Gestão onde os dados serão persistidos.
     */
    private Gestao gestao;

    /**
     * Referência para a cadeia de transporte que está a ser processada no momento.
     */
    private CadeiaTransporte cadeiaAtual;

    /**
     * Construtor padrão.
     */
    public CadeiaImporter() {
        this.gestao = Gestao.getInstance();
        this.cadeiaAtual = null;
    }

    /**
     * Construtor que permite injeção de dependência da Gestão.
     * <p>
     * Útil para testes unitários onde se pretende usar um Mock da classe Gestão.
     * </p>
     *
     * @param gestao A instância de Gestão a utilizar.
     */
    public CadeiaImporter(Gestao gestao) {
        this.gestao = gestao;
        this.cadeiaAtual = null;
    }

    /**
     * Executa a importação de dados a partir de um recurso (ficheiro no classpath).
     *
     * @param resourceName Nome do ficheiro localizado na pasta de resources (ex: "dados.csv").
     * @throws Exception Se o ficheiro não for encontrado, ocorrer erro de leitura ou erro de parsing.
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

                if (linha.length == 0 || linha[0].trim().isEmpty()) {
                    continue;
                }

                String tipo = linha[0].trim().toUpperCase();
                processarCadeia(tipo, linha);
            }
        }
    }

    /**
     * Processa uma linha do CSV e direciona para o método de criação específico
     * com base no tipo de operação.
     *
     * @param tipo  O tipo de registo (coluna 0 do CSV).
     * @param linha O array de Strings contendo os dados completos da linha atual.
     */
    private void processarCadeia(String tipo, String[] linha) {
        try {
            if ("CAD".equalsIgnoreCase(tipo)) {
                importarCadeia(linha);
            } else if ("TO".equalsIgnoreCase(tipo)) {
                if (cadeiaAtual == null) throw new IllegalStateException("TO encontrado sem definição de CAD anterior.");
                importarTransporte(linha);
            } else if ("HO".equalsIgnoreCase(tipo)) {
                if (cadeiaAtual == null) throw new IllegalStateException("HO encontrado sem definição de CAD anterior.");
                importarHub(linha);
            }
        } catch (Exception ex) {
            System.err.println("Erro ao processar linha (" + tipo + "): " + ex.getMessage());
        }
    }

    /**
     * Importa os metadados da Cadeia de Transporte ("CAD").
     *
     * @param linha Array com os dados da linha do CSV.
     */
    private void importarCadeia(String[] linha) {
        String nomeCadeia = linha[1].trim();
        String descricao = (linha.length > 7) ? linha[7].trim() : "";

        this.gestao.adicionarCadeia(nomeCadeia, descricao);

        List<CadeiaTransporte> lista = this.gestao.getCadeias();
        if (!lista.isEmpty()) {
            this.cadeiaAtual = lista.get(lista.size() - 1);
        }
    }

    /**
     * Importa e instancia uma operação de Transporte ("TO").
     *
     * @param linha Array com os dados da linha do CSV.
     * @throws InstanceNotFoundException Se a empresa especificada pelo nome não existir na gestão.
     */
    private void importarTransporte(String[] linha) throws InstanceNotFoundException {
        if (linha.length < 8) return;

        String nomeEmpresa = linha[1].trim();
        String matricula = linha[2].trim();
        double distancia = Double.parseDouble(linha[3].trim().replace(",", "."));
        double carga = Double.parseDouble(linha[4].trim().replace(",", "."));
        double consumo = Double.parseDouble(linha[5].trim().replace(",", "."));
        double distanciaVazio = Double.parseDouble(linha[6].trim().replace(",", "."));
        String descricao = linha[7].trim();

        Empresa empresa = gestao.getEmpresaByNome(nomeEmpresa);

        if (empresa == null) {
            throw new InstanceNotFoundException("Empresa não encontrada: " + nomeEmpresa);
        }

        cadeiaAtual.criarOperacaoTransporte(
                empresa.getId(),
                distancia,
                carga,
                consumo,
                distanciaVazio,
                matricula,
                descricao
        );
    }

    /**
     * Importa a instancia uma Operação de Hub ("HO").
     *
     * @param linha Array com os dados da linha do CSV.
     * @throws InstanceNotFoundException Se a empresa ou o Hub (dentro dessa empresa) não forem encontrados.
     */
    private void importarHub(String[] linha) throws InstanceNotFoundException {
        if (linha.length < 10) return;

        String nomeEmpresa = linha[1].trim();
        String descricao = linha[7].trim();
        String hubNome = linha[8].trim();
        double tempoHoras = Double.parseDouble(linha[9].trim().replace(",", "."));

        Empresa empresa = gestao.getEmpresaByNome(nomeEmpresa);

        if (empresa == null)
            throw new InstanceNotFoundException("Empresa não encontrada: " + nomeEmpresa);

        Hub hub = empresa.getHubs().stream()
                .filter(h -> h.getNome().equalsIgnoreCase(hubNome))
                .findFirst()
                .orElseThrow(() ->
                        new InstanceNotFoundException("Hub '" + hubNome +
                                "' não encontrado para empresa '" + nomeEmpresa + "'"));

        cadeiaAtual.criarOperacaoHub(
                empresa.getId(),
                hub.getId(),
                tempoHoras,
                descricao,
                0.0
        );
    }

    /**
     * Valida o nome do ficheiro antes da tentativa de leitura.
     *
     * @param resourceName Nome do ficheiro a validar.
     * @throws IllegalArgumentException Caso alguma das condições de validação falhe.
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
}