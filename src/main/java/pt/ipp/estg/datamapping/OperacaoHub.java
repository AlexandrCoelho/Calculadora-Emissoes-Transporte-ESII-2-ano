package pt.ipp.estg.datamapping;

public class OperacaoHub extends ElementoTransporte {

    private double tempoHoras;
    private Hub hub;
    private double consumo;
    private double cargaTonelada;


    /**
     * Construtor para a classe OperacaoHub.
     * * @param idEmpresa ID da empresa (necessário para a classe pai ElementoTransporte)
     * @param descricao Descrição da operação (necessário para a classe pai ElementoTransporte)
     * @param tempoHoras Tempo em horas da operação.
     * @param hub Hub associado à operação.
     * @param consumo Consumo associado à operação.
     */
    public OperacaoHub(int idEmpresa, String descricao, double tempoHoras, Hub hub, double consumo, double cargaTonelada) {
        super(idEmpresa, descricao);
        this.tempoHoras = tempoHoras;
        this.hub = hub;
        this.consumo = consumo;
        this.cargaTonelada = cargaTonelada;
    }

    /**
     * @return cargaTonelada
     */
    public double getCargaTonelada() {
        return this.cargaTonelada;
    }

    /**
     * Define o consumo associado à operação.
     * @param consumo Consumo da operação.
     */
    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }

    /**
     * Retorna o tempo em horas da operação.
     * @return Tempo em horas.
     */
    public double getTempoHoras() {
        return tempoHoras;
    }

    /**
     * Retorna o hub associado à operação.
     * @return Hub da operação.
     */
    public Hub getHub() {
        return hub;
    }


    /**
     * Retorna o consumo associado à operação.
     * @return Consumo da operação.
     */
    public double getConsumo() {
        return consumo;
    }

    /**
     * Representação em String da operação no hub.
     * @return String com detalhes da operação.
     */
    @Override
    public String toString() {
        return "OperacaoHub{" +
                "id=" + getId() +
                ", descricao='" + getDescricao() + '\'' +
                ", tempoHoras=" + tempoHoras +
                ", consumo=" + consumo +
                ", hub=" + (hub != null ? hub.getNome() : "null") +
                "} " + super.toString();
    }
}
