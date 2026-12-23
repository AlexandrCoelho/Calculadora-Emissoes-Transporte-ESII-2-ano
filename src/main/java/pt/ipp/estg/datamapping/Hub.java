package pt.ipp.estg.datamapping;

import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.enums.UnidadeEnergia;

public class Hub {
    private static int count = 1;
    private int id;
    private String nome;
    private String morada;
    private double consumoEnergiaMedia;
    private UnidadeEnergia unidadeEnergia;
    private TipoCombustivel tipoCombustivel;

    /**
     * Construtor da classe Hub
     *
     * @param nome Nome do hub
     * @param morada Morada do hub
     * @param consumoEnergiaMedia Consumo de energia do hub
     * @param unidadeEnergia Unidade de energia do hub
     */
    public Hub(String nome, String morada, double consumoEnergiaMedia, UnidadeEnergia unidadeEnergia) {
        this.nome = nome;
        this.morada = morada;
        this.consumoEnergiaMedia = consumoEnergiaMedia;
        this.unidadeEnergia = unidadeEnergia;
        this.id = count;
        tipoCombustivel = TipoCombustivel.ELETRICO;
        count++;
    }

    /**
     * Retorna o id do hub
     * @return Id do hub
     */
    public int getId() {
        return id;
    }

    /**
     * Retorna o TipoCombustivel
     * @return o TipoCombustivel
     */
    public TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    /**
     * Retorna o nome do hub
     * @return Nome do hub
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a morada do hub
     * @return Morada do hub
     */
    public String getMorada() {
        return morada;
    }

    /**
     * Retorna o consumo de energia do hub
     * @return Consumo de energia do hub
     */
    public double getConsumoEnergiaMedia() {
        return consumoEnergiaMedia;
    }

    /**
     * Define o consumo de energia do hub
     * @param consumoEnergia Consumo de energia do hub
     */
    public void setConsumoEnergiaMedia(double consumoEnergia) {
        this.consumoEnergiaMedia = consumoEnergia;
    }

    /**
     * Retorna a unidade de energia do hub
     * @return Unidade de energia do hub
     */
    public UnidadeEnergia getUnidadeEnergia() {
        return unidadeEnergia;
    }

    /**
     * Retorna a representação em string do hub
     * @return String formatada com os atributos do hub
     */
    @Override
    public String toString() {
        return "Hub{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", morada='" + morada + '\'' +
                ", consumoEnergia=" + consumoEnergiaMedia +
                ", unidadeEnergia=" + unidadeEnergia +
                '}';
    }

}
