package pt.ipp.estg.datamapping;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("PMD.GodClass")
public class CadeiaTransporte {
    private static int count = 0;
    private int id;
    private String nome;
    private String descricao;
    private List<ElementoTransporte> elementos;

    /**
     * Construtor da classe Cadeia Transporte
     */
    public CadeiaTransporte() {
        this.id = ++count;
        this.nome = "";
        this.descricao = "";
        this.elementos = new ArrayList<>();
    }

    /**
     * Construtor da classe Cadeia Transporte
     *
     * @param nome      O nome da cadeia de transporte
     * @param descricao A descrição da cadeia de transporte
     */
    public CadeiaTransporte(String nome, String descricao) {
        this.id = ++count;
        this.nome = nome;
        this.descricao = descricao;
        this.elementos = new ArrayList<>();
    }

    /**
     * Construtor da classe Cadeia Transporte
     *
     * @param nome      O nome da cadeia de transporte
     * @param descricao A descrição da cadeia de transporte
     * @param elementos Os elementos de transporte da cadeia de transporte
     */
    public CadeiaTransporte(String nome, String descricao, List<ElementoTransporte> elementos) {
        this.id = ++count;
        this.nome = nome;
        this.descricao = descricao;
        if (this.elementos != null) {
            this.elementos = new ArrayList<>(elementos);
        } else {
            this.elementos = new ArrayList<>();
        }
    }

    /**
     * Cria uma nova operação de transporte
     *
     * @param idEmpresa        O id da empresa a que pertence a operação de
     *                         transporte
     * @param distanciaKm      A distância do percurso a fazer
     * @param cargaTonelada    A peso em toneladas da carga a transportar
     * @param consumoEstimado  O consumo estimado para o percurso
     * @param matriculaVeiculo A matrícula do veículo a efetuar a operação de
     *                         transporte
     * @param distanciaVazio   A distância que o veículo faz sem carga
     * @param descricao        A descrição da operação de transporte
     * @return A operação de transporte criada
     */
    public OperacaoTransporte criarOperacaoTransporte(int idEmpresa, double distanciaKm, double cargaTonelada,
            double consumoEstimado, double distanciaVazio, String matriculaVeiculo, String descricao) {
        validarOperacaoTransporte(idEmpresa, cargaTonelada, distanciaKm, consumoEstimado, distanciaVazio, matriculaVeiculo,
                descricao);

        Empresa empresa = Gestao.getInstance().getEmpresaById(idEmpresa);

        if (empresa == null) {
            throw new IllegalArgumentException("A empresa com o id fornecido não existe");
        }

        Veiculo veiculo = null;

        try {
            veiculo = empresa.getVeiculoByMatricula(matriculaVeiculo);
        } catch (Exception e) {
            throw new IllegalArgumentException("A matrícula do veículo não cumpre o padrão ou é inexistente");
        }

        if (veiculo == null) {
            veiculo = new Veiculo(matriculaVeiculo, null, null, null, 0.0, 0.0);
        }

        OperacaoTransporte operacao = new OperacaoTransporte(idEmpresa, descricao, distanciaKm, cargaTonelada,
                consumoEstimado, distanciaVazio, veiculo);

        this.elementos.add(operacao);

        return operacao;
    }

    /**
     * Cria uma nova operação de hub
     * 
     * @param idEmpresa  O id da empresa a que pertence a operação de hub
     * @param idHub      O id do hub
     * @param tempoHoras O tempo em horas da operação de hub
     * @param descricao  A descrição da operação de hub
     * @return A operação de hub criada
     */
    public OperacaoHub criarOperacaoHub(int idEmpresa, int idHub, double tempoHoras, String descricao, double cargaTonelada) {
        validarOperacaoHub(idEmpresa, idHub, tempoHoras, descricao, cargaTonelada);

        if (!Gestao.getInstance().contemEmpresa(idEmpresa)) {
            return null;
        }

        Empresa empresa = Gestao.getInstance().getEmpresaById(idEmpresa);
        Hub hub = empresa.getHubsById(idHub);

        if (hub == null) {
            return null;
        }

        double consumoEstimado = 0.0;

        OperacaoHub operacao = new OperacaoHub(idEmpresa, descricao, tempoHoras, hub, consumoEstimado, cargaTonelada);

        this.elementos.add(operacao);

        return operacao;
    }

    /**
     * Remove um elemento da cadeia de transporte
     * 
     * @param idElemento O id do elemento a remover
     * @return True se o elemento foi removido, false caso contrário
     */
    public boolean removerElemento(int idElemento) {
        if (idElemento <= 0) {
            throw new IllegalArgumentException("O id do elemento deve ser positivo");
        }

        for (ElementoTransporte elemento : elementos) {
            if (elemento.getId() == idElemento) {
                elementos.remove(elemento);
                return true;
            }
        }

        return false;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    /**
     * Obtém a lista de elementos da cadeia de transporte
     * 
     * @return A lista de elementos da cadeia de transporte
     */
    public List<ElementoTransporte> getElementos() {
        return elementos;
    }

    /**
     * Obtém os elementos de transporte por empresa
     * 
     * @param idEmpresa O id da empresa
     * @return A lista de elementos de transporte da empresa
     */
    public List<ElementoTransporte> getElementosPorEmpresa(int idEmpresa) {
        List<ElementoTransporte> elementosPorEmpresa = new ArrayList<>();
        for (ElementoTransporte elemento : elementos) {
            if (elemento.getIdEmpresa() == idEmpresa) {
                elementosPorEmpresa.add(elemento);
            }
        }
        return elementosPorEmpresa;
    }

    /**
     * Obtém um elemento de transporte pelo seu id
     * 
     * @param idElemento O id do elemento de transporte
     * @return O elemento de transporte com o id especificado, ou null se não
     *         existir
     */
    public ElementoTransporte getElementoPorId(int idElemento) {
        for (ElementoTransporte elemento : elementos) {
            if (elemento.getId() == idElemento) {
                return elemento;
            }
        }
        return null;
    }

    /**
     * Valida os parâmetros para criar uma operação de transporte
     * 
     * @param idEmpresa        O id da empresa
     * @param cargaTonelada    A carga em toneladas
     * @param distanciaKm      A distância em quilômetros
     * @param consumoEstimado  O consumo estimado
     * @param distanciaVazio   A distância em vaazio
     * @param matriculaVeiculo A matrícula do veículo
     * @param descricao        A descrição
     */
    private void validarOperacaoTransporte(int idEmpresa, double cargaTonelada, double distanciaKm,
            double consumoEstimado, double distanciaVazio, String matriculaVeiculo, String descricao) {

        validarPositivo("idEmpresa", idEmpresa);

        validarNaoNegativo("DistanciaVazio", distanciaVazio);

        validarPositivo("Carga", cargaTonelada);

        validarPositivo("Distancia", distanciaKm);

        validarNaoNegativo("Consumo", consumoEstimado);

        validarNaoVazio("matrícula", matriculaVeiculo);
        validarComprimentoMaximo("matrícula", matriculaVeiculo, 10);

        validarNaoVazio("Descrição", descricao);
    }

    private void validarNaoNegativo(String nome, Double valor) {
        if (valor < 0.0) {
            throw new IllegalArgumentException(nome + " não pode ser negativo");
        }
    }

    private void validarPositivo(String nome, Double valor) {
        if (valor <= 0.0) {
            throw new IllegalArgumentException(nome + " deve ser positivo");
        }

    }

    private void validarPositivo(String nome, int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException(nome + " deve ser positivo");
        }

    }

    private void validarOperacaoHub(int idEmpresa, int idHub, double tempoHoras, String descricao, double cargaTonelada) {

        validarPositivo("idEmpresa", idEmpresa);

        validarPositivo("idHub", idHub);

        validarPositivo("tempoHoras", tempoHoras);

        validarNaoVazio("Descrição", descricao);

        if (cargaTonelada < 0.0) {
            throw new IllegalArgumentException("CargaTonelada deve ser >= 0");
        }
    }

    /**
     * Valida que uma string não seja nula nem vazia (após trim).
     * Valida
     * 
     * @param nome  nome do campo (ex.: "matrícula", "descrição")
     * @param valor valor a verificar
     */
    private static void validarNaoVazio(String nome, String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("O campo '" + nome + "' não pode ser nulo ou vazio");
        }
    }

    /**
     * Valida que uma string não ultrapasse um comprimento máximo.
     *
     * @param nome  nome do campo
     * @param valor valor a verificar
     * @param max   comprimento máximo permitido (número de caracteres)
     */
    private static void validarComprimentoMaximo(String nome, String valor, int max) {
        if (valor != null && valor.length() > max) {
            throw new IllegalArgumentException(
                    "O campo '" + nome + "' excede o comprimento máximo de " + max + " caracteres");
        }
    }

}
