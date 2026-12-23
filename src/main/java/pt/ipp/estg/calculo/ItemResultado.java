package pt.ipp.estg.calculo;

import pt.ipp.estg.datamapping.ElementoTransporte;
import pt.ipp.estg.enums.TipoCalculo;

/**
 * Representa o resultado do cálculo de emissões associado a uma operação de transporte.
 * Esta classe agrupa os valores obtidos a partir da estratégia de cálculo aplicada
 * (primária ou secundária), permitindo o acesso estruturado aos indicadores de emissões.
 */
public class ItemResultado {
    private double emissoesTTW;
    private double emissoesWTT;
    private double emissoesTotalWTW;
    private double intensidade;
    private double atividade;
    private TipoCalculo metodoUsado;
    private ElementoTransporte elementoTransporte;

    /**
     * Construtor para armazenar os valores resultantes do cálculo das emissões.
     *
     * @param emissoesTTW emissões Tank-to-Wheel
     * @param emissoesWTT emissões Well-to-Tank
     * @param emissoesTotalWTW emissões totais Well-to-Wheel
     * @param intensidade intensidade de emissões
     * @param atividade atividade do transporte
     * @param metodoUsado tipo de cálculo aplicado
     * @param elementoTransporte o elemento transporte no qual esta a ser feito as contas
     */
    public ItemResultado(double emissoesTTW, double emissoesWTT, double emissoesTotalWTW,
                         double intensidade, double atividade,
                         TipoCalculo metodoUsado, ElementoTransporte elementoTransporte) {
        this.emissoesTTW = emissoesTTW;
        this.emissoesWTT = emissoesWTT;
        this.emissoesTotalWTW = emissoesTotalWTW;
        this.intensidade = intensidade;
        this.atividade = atividade;
        this.metodoUsado = metodoUsado;
        this.elementoTransporte = elementoTransporte;
    }

    /**
     * Obtém o valor de emissões diretas geradas pelo veículo.
     *
     * @return Emissão TTW.
     */
    public double getEmissoesTTW() {
        return emissoesTTW;
    }

    /**
     * Obtém o valor de emissões indiretas, resultantes da
     * exploração, refinação, transporte e distribuição
     * do combustível utilizado.
     *
     * @return Emissão WTT
     */
    public double getEmissoesWTT() {
        return emissoesWTT;
    }

    /**
     * Obtém o valor total das emissões geradas pela operação,
     * considerando tanto o uso do combustível no veículo (TTW)
     * como o processo de produção do mesmo (WTT).
     *
     * @return emissões totais WTW.
     */
    public double getEmissoesTotalWTW() {
        return emissoesTotalWTW;
    }

    /**
     * Obtém o indicador de eficiência ambiental da operação,
     * relacionando as emissões totais com a atividade realizada.
     *
     * @return intensidade das emissões.
     */
    public double getIntensidade() {
        return intensidade;
    }

    /**
     * Obtém a atividade da operação de transporte,
     * definida como o produto entre a carga transportada
     * (em toneladas) e a distância percorrida (em km).
     *
     * @return atividade em t.km
     */
    public double getAtividade() {
        return atividade;
    }

    /**
     * Obtém o tipo de cálculo de emissões utilizado
     * para gerar os resultados do item.
     *
     * @return método de calculo utilizado.
     */
    public TipoCalculo getMetodoUsado() {
        return metodoUsado;
    }

    /**
     * Obtém o elemento de transporte
     * que foi usado para os calculos
     *
     * @return o elemento de transporte
     */
    public ElementoTransporte getElementoTransporte() {
        return elementoTransporte;
    }

    /**
     * Representa o resultado do cálculo em formato textual estruturado,
     * facilitando a leitura.
     *
     * @return descrição legível do ItemResultado com todos os indicadores.
     */
    @Override
    public String toString() {
        return "ItemResultado {" +
                "TTW=" + emissoesTTW +
                ", WTT=" + emissoesWTT +
                ", TotalWTW=" + emissoesTotalWTW +
                ", Intensidade=" + intensidade +
                ", Atividade=" + atividade +
                ", Metodo=" + metodoUsado +
                '}';
    }
}
