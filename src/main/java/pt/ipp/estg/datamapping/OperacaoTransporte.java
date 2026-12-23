package pt.ipp.estg.datamapping;

public class OperacaoTransporte extends ElementoTransporte {
    private double distanciaKm;
    private double cargaTonelada;
    private double consumoEstimado;
    private double distanciaVazio;
    private Veiculo veiculo;

    /**
     * Construtor de Operação Transporte
     * @param distanciaKm a distância total da operação
     * @param cargaTonelada a peso da carga da operação
     * @param consumoEstimado o consumo estimado da operação
     * @param distanciaVazio distância que o veículo fez sem carga
     * @param veiculo o veículo utilizado para a operação
     */
    public OperacaoTransporte(int idEmpresa, String descricao, double distanciaKm, double cargaTonelada, double consumoEstimado, double distanciaVazio, Veiculo veiculo) {
        super(idEmpresa, descricao);
        this.distanciaKm = distanciaKm;
        this.cargaTonelada = cargaTonelada;
        this.consumoEstimado = consumoEstimado;
        this.distanciaVazio = distanciaVazio;
        this.veiculo = veiculo;
    }

    /**
     * Obtém a distância que o veículo fez sem carga
     *
     * @return a distância em vazio
     */
    public double getDistanciaVazio() { return distanciaVazio; }

    /**
     * Obtém a carga em toneladas
     * @return a carga em toneladas
     */
    public double getCargaTonelada() {
        return cargaTonelada;
    }

    /**
     * Obtém o consumo estimado da operação
     * @return o consumo estimado da operação
     */
    public double getConsumoEstimado() {
        return consumoEstimado;
    }

    /**
     * Obtem a distância em Kms
     * @return a distância em Kms
     */
    public double  getDistanciaKm() {
        return distanciaKm;
    }

    /**
     * Retorna o veículo da operação
     * @return o veículo da operação
     */
    public Veiculo getVeiculo() {
        return veiculo;
    }

    @Override
    public String toString() {
        return "OperacaoTransporte{" +
                "distanciaKm=" + distanciaKm +
                ", cargaTonelada=" + cargaTonelada +
                ", consumoEstimado=" + consumoEstimado +
                ", veiculo=" + veiculo +
                '}';
    }
}
