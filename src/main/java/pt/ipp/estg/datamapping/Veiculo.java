package pt.ipp.estg.datamapping;

import pt.ipp.estg.enums.ModoTransporte;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.enums.TipoVeiculo;

public class Veiculo {
    private String matricula;
    private TipoVeiculo tipoVeiculo;
    private TipoCombustivel tipoCombustivel;
    private ModoTransporte modoTransporte;
    private double capacidadeTonelada;
    private double consumoMedio;

    /**
     * Construtor para a classe Veiculo.
     *
     * @param matricula matricula do veículo.
     * @param tipoVeiculo Tipo de veículo.
     * @param tipoCombustivel Tipo de combustivel.
     * @param modoTransporte Tipo de transporte.
     * @param capacidadeTonelada Capacidade em toneladas que o veiculo consegue levar.
     * @param consumoMedio consumo médio feito pelo veiculo.
     */
    public Veiculo(String matricula, TipoVeiculo tipoVeiculo, TipoCombustivel tipoCombustivel,
                   ModoTransporte modoTransporte, double capacidadeTonelada,double consumoMedio) {
        this.matricula = matricula;
        this.tipoVeiculo = tipoVeiculo;
        this.tipoCombustivel = tipoCombustivel;
        this.modoTransporte = modoTransporte;
        this.capacidadeTonelada = capacidadeTonelada;
        this.consumoMedio = consumoMedio;
    }

    /**
     * Retornar a matricula do veículo
     *
     * @return Matricula do veiculo
     */
    public String getMatricula() {
        return matricula;
    }

    /**
     * Retorna o tipo de veículo.
     *
     * @return Tipo de veículo.
     */
    public TipoVeiculo getTipoVeiculo() {
        return tipoVeiculo;
    }

    /**
     * Retorna o tipo de combustível.
     *
     * @return Tipo de combustível.
     */
    public TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    /**
     * Retorna o modo de transporte.
     *
     * @return Modo de transporte.
     */
    public ModoTransporte getModoTransporte() {
        return modoTransporte;
    }

    /**
     * Define a capacidade máxima do veículo em toneladas.
     *
     * @param capacidadeTonelada Valor de capacidade.
     */
    public void setCapacidadeTonelada(double capacidadeTonelada) {
        this.capacidadeTonelada = capacidadeTonelada;
    }

    /**
     * Retorna a capacidade do veículo em toneladas.
     *
     * @return Capacidade em toneladas.
     */
    public double getCapacidadeTonelada() {
        return capacidadeTonelada;
    }

    /**
     * Define o consumo médio do veículo.
     *
     * @param consumoMedio Consumo médio.
     */
    public void setConsumoMedio(double consumoMedio) {
        this.consumoMedio = consumoMedio;
    }

    /**
     * Retorna o consumo médio do veículo.
     *
     * @return Consumo médio.
     */
    public double getConsumoMedio() {
        return consumoMedio;
    }

    /**
     * Retorna uma representação textual do veículo.
     *
     * @return String formatada com todos os atributos do veículo.
     */
    @Override
    public String toString() {
        return "Veiculo{" +
                "Matricula ='" + matricula + '\'' +
                ", Tipo Veículo =" + tipoVeiculo +
                ", Tipo Combustível =" + tipoCombustivel +
                ", Modo de transporte =" + modoTransporte +
                ", Capacidade em toneladas =" + capacidadeTonelada +
                ", Consumo Médio =" + consumoMedio +
                '}';
    }
}
