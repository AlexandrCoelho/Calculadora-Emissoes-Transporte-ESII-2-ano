package pt.ipp.estg.datamapping;

import pt.ipp.estg.enums.ModoTransporte;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.enums.TipoVeiculo;
import pt.ipp.estg.enums.UnidadeEnergia;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("PMD.GodClass")
public class Empresa {
    private static int count = 1;
    private int id;
    private String nome;
    private List<Veiculo> veiculos;
    private List<Hub> hubs;

    /**
     * Cria uma nova empresa com o nome indicado.
     *
     * @param nome nome da empresa
     */
    public Empresa(String nome) {
        this.id = count;
        this.nome = nome;
        veiculos = new ArrayList<>();
        hubs = new ArrayList<>();
        count++;
    }

    /**
     * Retorna o id da empresa.
     *
     * @return id da empresa
     */
    public int getId() {
        return id;
    }

    /**
     * Retorna o nome da empresa.
     *
     * @return nome da empresa
     */
    public String getNome() {
        return nome;
    }

    /**
     * Valida a matrícula recebida.
     *
     * @param matricula matrícula a validar
     * @throws IllegalArgumentException se a matrícula for inválida
     */
    private void validarMatricula(String matricula) {
        if (matricula == null || matricula.isEmpty() || matricula.length() > 10) {
            throw new IllegalArgumentException("Erro ao inserir matricula!!");
        }
    }

    /**
     * Valida a capacidade em toneladas.
     *
     * @param capacidadeTonelada capacidade em toneladas
     * @throws IllegalArgumentException se a capacidade for inválida (<= 0)
     */
    private void validarCapacidade(double capacidadeTonelada) {
        if (capacidadeTonelada <= 0) {
            throw new IllegalArgumentException("Erro ao inserir capacidade!!");
        }
    }

    /**
     * Valida o consumo médio.
     *
     * @param consumoMedio consumo médio do veículo
     * @throws IllegalArgumentException se o consumo for inválido (<= 0)
     */
    private void validarConsumo(double consumoMedio) {
        if (consumoMedio <= 0) {
            throw new IllegalArgumentException("Erro ao inserir consumo!!");
        }
    }

    /**
     * Valida os enums associados ao veículo.
     *
     * @param tipoVeiculo     tipo de veículo
     * @param tipoCombustivel tipo de combustível
     * @param modoTransporte  modo de transporte
     * @throws IllegalArgumentException se algum dos parâmetros for null
     */
    private void validarEnums(TipoVeiculo tipoVeiculo, TipoCombustivel tipoCombustivel, ModoTransporte modoTransporte) {
        if (tipoVeiculo == null) {
            throw new IllegalArgumentException("Erro ao inserir tipoVeiculo!!");
        }
        if (tipoCombustivel == null) {
            throw new IllegalArgumentException("Erro ao inserir tipoCombustivel!!");
        }
        if (modoTransporte == null) {
            throw new IllegalArgumentException("Erro ao inserir modoTransporte!!");
        }
    }

    /**
     * Cria e adiciona um veículo à empresa.
     *
     * @param matricula          matrícula do veículo
     * @param tipoVeiculo        tipo de veículo
     * @param tipoCombustivel    tipo de combustível
     * @param modoTransporte     modo de transporte
     * @param capacidadeTonelada capacidade em toneladas
     * @param consumoMedio       consumo médio do veículo
     * @return veículo criado
     * @throws Exception se algum dos valores for inválido
     */
    public Veiculo adicionarVeiculo(String matricula, TipoVeiculo tipoVeiculo, TipoCombustivel tipoCombustivel,
            ModoTransporte modoTransporte, double capacidadeTonelada, double consumoMedio) throws Exception {
        validarMatricula(matricula);
        validarEnums(tipoVeiculo, tipoCombustivel, modoTransporte);
        validarCapacidade(capacidadeTonelada);
        validarConsumo(consumoMedio);

        Veiculo v = new Veiculo(matricula, tipoVeiculo, tipoCombustivel, modoTransporte, capacidadeTonelada,
                consumoMedio);

        veiculos.add(v);

        return v;
    }

    /**
     * Remove um veículo existente pela matrícula.
     *
     * @param matricula matrícula do veículo a remover
     * @return true se o veículo foi removido com sucesso
     * @throws Exception se a matrícula for inválida ou o veículo não existir
     */
    public boolean removerVeiculo(String matricula) throws Exception {
        Veiculo veiculo = getVeiculoByMatricula(matricula);

        if (veiculo == null) {
            throw new IllegalArgumentException("Não existe nenhum veículo com essa matrícula");
        }

        veiculos.remove(veiculo);

        return true;
    }

    /**
     * Edita a capacidade de um veículo existente.
     *
     * @param matricula          matrícula do veículo
     * @param capacidadeTonelada nova capacidade em toneladas
     * @return true se a capacidade foi atualizada com sucesso
     * @throws Exception se os dados forem inválidos ou o veículo não existir
     */
    public boolean editarVeiculoCapacidade(String matricula, double capacidadeTonelada) throws Exception {
        Veiculo v = getVeiculoByMatricula(matricula);

        if (v == null) {
            throw new IllegalArgumentException("Não existe veiculo com essa matrícula");
        }

        validarCapacidade(capacidadeTonelada);

        v.setCapacidadeTonelada(capacidadeTonelada);

        return true;
    }

    /**
     * Edita o consumo médio de um veículo existente.
     *
     * @param matricula    matrícula do veículo
     * @param consumoMedio novo consumo médio
     * @return true se o consumo foi atualizado com sucesso
     * @throws Exception se os dados forem inválidos ou o veículo não existir
     */
    public boolean editarVeiculoConsumo(String matricula, double consumoMedio) throws Exception {
        Veiculo v = getVeiculoByMatricula(matricula);

        if (v == null) {
            throw new IllegalArgumentException("Não existe veiculo com essa matrícula");
        }

        validarConsumo(consumoMedio);

        v.setConsumoMedio(consumoMedio);

        return true;
    }

    /**
     * Retorna a lista de veículos da empresa.
     *
     * @return lista de veículos
     */
    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    /**
     * Obtém um veículo pela matrícula.
     *
     * @param matricula matrícula do veículo
     * @return veículo com a matrícula indicada
     * @throws Exception se a matrícula for inválida ou o veículo não existir
     */
    public Veiculo getVeiculoByMatricula(String matricula) throws Exception {
        validarMatricula(matricula);

        for (Veiculo veiculo : veiculos) {
            if (veiculo.getMatricula().equals(matricula)) {
                return veiculo;
            }
        }

        return null;
    }

    /**
     * Valida o nome de um hub.
     *
     * @param nome nome a validar
     * @throws IllegalArgumentException se o nome for inválido ou já existir num hub
     */
    private void validarNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Erro ao inserir nome!!");
        }

        for (Hub hub : hubs) {
            if (hub.getNome().equals(nome)) {
                throw new IllegalArgumentException("Erro ao inserir nome!!");
            }
        }
    }

    /**
     * Valida a morada de um hub.
     *
     * @param morada morada a validar
     * @throws IllegalArgumentException se a morada for inválida
     */
    private void validarMorada(String morada) {
        if (morada == null || morada.isEmpty()) {
            throw new IllegalArgumentException("Erro ao inserir morada!!");
        }
    }

    /**
     * Valida o consumo de energia.
     *
     * @param consumoEnergia consumo de energia médio
     * @throws IllegalArgumentException se o consumo for inválido (<= 0)
     */
    private void validarConsumoEnergia(double consumoEnergia) {
        if (consumoEnergia <= 0) {
            throw new IllegalArgumentException("Erro ao inserir consumoEnergia!!");
        }
    }

    /**
     * Valida a unidade de energia.
     *
     * @param unidadeEnergia unidade de energia a validar
     * @throws IllegalArgumentException se a unidade de energia for null
     */
    private void validarUnidadeEnergia(UnidadeEnergia unidadeEnergia) {
        if (unidadeEnergia == null) {
            throw new IllegalArgumentException("Erro ao inserir unidadeEnergia!!");
        }
    }

    /**
     * Cria e adiciona um hub à empresa.
     *
     * @param nome           nome do hub
     * @param morada         morada do hub
     * @param consumoEnergia consumo médio de energia
     * @param unidadeEnergia unidade de energia usada
     * @return hub criado
     * @throws IllegalArgumentException se algum dos parâmetros for inválido
     */
    public Hub adicionarHub(String nome, String morada, double consumoEnergia, UnidadeEnergia unidadeEnergia) {
        validarNome(nome);
        validarMorada(morada);
        validarConsumoEnergia(consumoEnergia);
        validarUnidadeEnergia(unidadeEnergia);

        Hub hub = new Hub(nome, morada, consumoEnergia, unidadeEnergia);
        hubs.add(hub);
        return hub;
    }

    /**
     * Remove um hub pelo id.
     *
     * @param id id do hub a remover
     * @return true se o hub foi removido com sucesso
     * @throws IllegalArgumentException se o hub não existir
     */
    public boolean removerHub(int id) {
        Hub hub = getHubsById(id);

        if (hub == null) {
            throw new IllegalArgumentException("Não existe nenhum hub com esse id");
        }

        return hubs.remove(hub);
    }

    /**
     * Edita o consumo médio de energia de um hub.
     *
     * @param id                 id do hub
     * @param novoConsumoEnergia novo consumo de energia
     * @return true se a alteração foi aplicada com sucesso
     * @throws IllegalArgumentException se o hub não existir ou o consumo for
     *                                  inválido
     */
    public boolean editarHub(int id, double novoConsumoEnergia) {
        Hub hub = getHubsById(id);

        if (hub == null) {
            throw new IllegalArgumentException("Não existe nenhum hub com esse id");
        }

        validarConsumoEnergia(novoConsumoEnergia);
        hub.setConsumoEnergiaMedia(novoConsumoEnergia);

        if (hub.getConsumoEnergiaMedia() == novoConsumoEnergia) {
            return true;
        }
        return false;
    }

    /**
     * Retorna a lista de hubs da empresa.
     *
     * @return lista de hubs
     */
    public List<Hub> getHubs() {
        return hubs;
    }

    /**
     * Obtém um hub pelo id.
     *
     * @param id id do hub
     * @return hub com o id indicado
     */
    public Hub getHubsById(int id) {
        for (Hub hub : hubs) {
            if (hub.getId() == id) {
                return hub;
            }
        }

        return null;
    }

    /**
     * Constrói a representação em texto da empresa,
     * incluindo veículos e hubs associados.
     *
     * @return string com informação da empresa
     */
    private String stringToReturn() {
        String retorno = "Empresa: " + this.nome + "\n";

        for (Veiculo veiculo : veiculos) {
            retorno = retorno.concat(veiculo.toString()).concat("\n");
        }

        for (Hub hub : hubs) {
            retorno = retorno.concat(hub.toString()).concat("\n");
        }

        return retorno;
    }

    /**
     * Retorna uma representação textual da empresa.
     *
     * @return string com o resumo da empresa
     */
    @Override
    public String toString() {
        return stringToReturn();
    }
}
