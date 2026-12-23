package pt.ipp.estg.calculo;

import pt.ipp.estg.datamapping.ElementoTransporte;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.datamapping.OperacaoHub;
import pt.ipp.estg.enums.TipoCalculo;
import pt.ipp.estg.interfaces.IEstrategiaCalculo;

public class CalculoHub implements IEstrategiaCalculo {
    private Gestao gestao;

    public CalculoHub() {
        this.gestao = Gestao.getInstance();
    }

    /**
     * Realiza o cálculo das emissões para a operação de Hub fornecida.
     * Caso os dados de consumo real estejam disponíveis, utiliza o cálculo primário.
     * Caso contrário, aplica a estimativa com base no consumo médio do Hub
     * (cálculo secundário).
     *
     * A atividade corresponde à carga processada (em toneladas) e a intensidade
     * é calculada como emissões WTW por tonelada.
     *
     * @param elementoTransporte Operação de Hub a ser analisada
     * @return Objeto ItemResultado contendo os valores calculados
     * @throws IllegalArgumentException se o elemento fornecido for null
     */
    public ItemResultado calcular(ElementoTransporte elementoTransporte){
        if (elementoTransporte == null) {
            throw new IllegalArgumentException("Parametro Null!!");
        }

        OperacaoHub hubOp = (OperacaoHub) elementoTransporte;

        double atividade = hubOp.getCargaTonelada();

        double consumo;

        TipoCalculo tipo;

        if (hubOp.getConsumo() > 0) {
            tipo = TipoCalculo.PRIMARIO;
            consumo = hubOp.getConsumo();
        } else {
            tipo = TipoCalculo.SECUNDARIO;
            consumo = hubOp.getTempoHoras() * hubOp.getHub().getConsumoEnergiaMedia();
        }

        double wtt = gestao.getValorWTT(hubOp.getHub().getTipoCombustivel());
        double WTT = consumo * wtt;
        double WTW = WTT + 0;
        double intensidade = (WTW) / atividade;

        return new ItemResultado(0, WTT, WTW, intensidade, atividade, tipo, elementoTransporte);
    }
}
