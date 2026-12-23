package pt.ipp.estg.datahandler;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.enums.ModoTransporte;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.enums.TipoVeiculo;
import pt.ipp.estg.interfaces.IDataImporter;

import javax.management.InstanceNotFoundException;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Classe responsável pela importação de veículos através de ficheiros CSV
 * localizados no classpath. Associa cada veículo a uma empresa existente
 * com base no nome fornecido na primeira coluna.
 */
public class VeiculoImporter implements IDataImporter {

    private final Gestao gestao;

    /**
     * Cria um importador de veículos associado à instância de gestão fornecida.
     *
     * @param gestao gestor de entidades onde serão adicionados os veículos às respetivas empresas
     */
    public VeiculoImporter(Gestao gestao) {
        this.gestao = gestao;
    }

    /**
     * Importa veículos de um ficheiro CSV existente no classpath.
     * O ficheiro deve conter colunas para: NomeEmpresa, Matrícula, TipoVeículo,
     * TipoCombustível, ModoTransporte,Capacidade e ConsumoMédio.
     *
     * @param resourceName nome do ficheiro dentro de resources
     * @throws IllegalArgumentException caso o nome do ficheiro seja inválido (null, vazio ou não seja .csv)
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     * @throws InstanceNotFoundException caso a empresa indicada no CSV não exista no sistema
     * @throws Exception caso ocorra erro ao ler o ficheiro ou converter dados
     */
    @Override
    public void importar(String resourceName) throws Exception {
        verificarResourceName(resourceName);

        try (CSVReader csvReader = criarCsvReader(resourceName)) {
            importarVeiculos(csvReader);
        }
    }

    /**
     * Valida o nome do ficheiro antes da leitura.
     * Garante que não é null, vazio e possui extensão .csv.
     *
     * @param resourceName nome do ficheiro CSV
     * @throws IllegalArgumentException caso o nome seja inválido
     */
    private void verificarResourceName(String resourceName) {
        if (resourceName == null) {
            throw new IllegalArgumentException("O nome do recurso não pode ser nulo.");
        }

        if (resourceName.isBlank()) {
            throw new IllegalArgumentException("O nome do recurso não pode ser vazio.");
        }

        if (!resourceName.toLowerCase().endsWith(".csv")) {
            throw new IllegalArgumentException("Formato inválido: deve ser CSV");
        }
    }

    /**
     * Cria um leitor CSV validando previamente que o recurso existe.
     * Configura o separador como ponto e vírgula (;).
     *
     * @param resourceName nome do recurso CSV
     * @return leitor configurado para leitura em UTF-8
     * @throws FileNotFoundException caso o ficheiro não seja encontrado no classpath
     */
    private CSVReader criarCsvReader(String resourceName) throws FileNotFoundException {
        var inputStream = this.getClass()
                .getClassLoader()
                .getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new FileNotFoundException("Ficheiro não encontrado: " + resourceName);
        }

        return new CSVReaderBuilder(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))
                .withCSVParser(new CSVParserBuilder().withSeparator(';').build())
                .build();
    }

    /**
     * Percorre o ficheiro CSV e processa cada linha válida para adicionar veículos.
     * Ignora a primeira linha (cabeçalho).
     *
     * @param csvReader leitor do ficheiro CSV já validado e inicializado
     * @throws Exception caso ocorra erro ao ler do CSV, converter tipos ou encontrar a empresa
     */
    private void importarVeiculos(CSVReader csvReader) throws Exception {
        String[] linha;
        boolean header = true;

        while ((linha = csvReader.readNext()) != null) {
            if (header) {
                header = false;
                continue;
            }

            if (linha.length < 7) {
                continue;
            }

            processarLinha(linha);
        }
    }

    /**
     * Extrai os dados da linha, converte os tipos necessários e adiciona o veículo à empresa.
     *
     * @param linha array de Strings contendo os dados de uma linha do CSV
     * @throws InstanceNotFoundException se a empresa associada não for encontrada
     */
    private void processarLinha(String[] linha) throws Exception {
        String nomeEmpresa = linha[0].trim();
        String matricula = linha[1].trim();
        TipoVeiculo tipoVeiculo = TipoVeiculo.valueOf(linha[2].trim());
        TipoCombustivel tipoCombustivel = TipoCombustivel.valueOf(linha[3].trim());
        ModoTransporte modoTransporte = ModoTransporte.valueOf(linha[4].trim());
        double capacidade = Double.parseDouble(linha[5].trim());
        double consumoMedio = Double.parseDouble(linha[6].trim());

        Empresa empresa = gestao.getEmpresaByNome(nomeEmpresa);

        if (empresa == null) {
            throw new InstanceNotFoundException("Empresa não foi encontrada: " + nomeEmpresa);
        }

        empresa.adicionarVeiculo(matricula, tipoVeiculo,
                tipoCombustivel, modoTransporte, capacidade, consumoMedio);
    }
}