package pt.ipp.estg.calculo;

import pt.ipp.estg.datamapping.ElementoTransporte;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.datamapping.OperacaoTransporte;
import pt.ipp.estg.enums.TipoCalculo;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.interfaces.IEstrategiaCalculo;

public class CalculoTransporte implements IEstrategiaCalculo {

    private final Gestao gestao;

    /**
     * Construtor que recebe a instância de Gestao
     * (onde estão carregados os fatores energéticos).
     */
    public CalculoTransporte(Gestao gestao) {
        this.gestao = gestao;
    }

    /**
     * Realiza o cálculo das emissões para o elemento de transporte fornecido.
     * Caso os dados de consumo real estejam disponíveis, utiliza o cálculo primário.
     * Caso contrário, aplica a estimativa com base no consumo médio do veículo
     * (cálculo secundário).
     *
     * @param elemento Operação de transporte a ser analisada
     * @return Objeto ItemResultado contendo os valores calculados
     */
    @Override
    public ItemResultado calcular(ElementoTransporte elemento) {

        OperacaoTransporte op = (OperacaoTransporte) elemento;

        double atividade = atividade(op);

        double consumo = 0;
        TipoCalculo tipo;

        if (op.getConsumoEstimado() > 0) {
            consumo = op.getConsumoEstimado();
            tipo = TipoCalculo.PRIMARIO;
        } else {
            double consumoMedio = op.getVeiculo().getConsumoMedio();

            consumo = (consumoMedio / 100.0) * atividade;

            tipo = TipoCalculo.SECUNDARIO;
        }

        TipoCombustivel tipoCombustivel = op.getVeiculo().getTipoCombustivel();

        double fatorTTW = gestao.getValorTTW(tipoCombustivel);
        double fatorWTT = gestao.getValorWTT(tipoCombustivel);

        double TTW = consumo * fatorTTW;
        double WTT = consumo * fatorWTT;
        double WTW = TTW + WTT;
        double intensidade = (WTW) / atividade;

        return new ItemResultado(TTW, WTT, WTW, intensidade, atividade, tipo, elemento);
    }

    /**
     * Calcula o fator de carga, representando a proporção de carga utilizada
     * em relação à capacidade máxima do veículo.
     *
     * @param carga peso transportado (t)
     * @param capacidade capacidade máxima do veículo (t)
     * @return fator de carga
     */
    private double aplicarFatorCarga(double carga, double capacidade) {
        return (carga/capacidade);
    }

    /**
     * Calcula o fator de retorno em vazio, considerando a distância percorrida
     * sem carga em relação ao total percorrido.
     *
     * @param distanciaVazio km percorridos sem carga
     * @param distancia km percorridos com carga
     * @return fator de retorno em vazio
     */
    private double aplicarFatorER(double distanciaVazio, double distancia) {
        return (distanciaVazio / (distanciaVazio + distancia));
    }

    /**
     * Calcula a distância ajustada com base no retorno em vazio.
     *
     * @param op operação de transporte
     * @return distância ajustada (km)
     */
    private double distanciaAjustada(OperacaoTransporte op) {
        double fatorEr = aplicarFatorER(op.getDistanciaVazio(), op.getDistanciaKm());

        return op.getDistanciaKm() * (1 + fatorEr);
    }

    /**
     * Determina a carga efetiva do transporte considerando a capacidade real utilizada.
     *
     * @param op operação de transporte
     * @return carga efetiva (t)
     */
    private double cargaEfetiva(OperacaoTransporte op) {
        double fatorCarga = aplicarFatorCarga(op.getCargaTonelada(), op.getVeiculo().getCapacidadeTonelada());

        return op.getVeiculo().getCapacidadeTonelada() * fatorCarga;
    }

    /**
     * Calcula a atividade da operação (t.km), multiplicando a carga efetiva
     * pela distância ajustada.
     *
     * @param op operação de transporte
     * @return atividade total (t.km)
     */
    private double atividade(OperacaoTransporte op) {
        double distanciaAjustada = distanciaAjustada(op);
        double cargaEfetiva = cargaEfetiva(op);

        return distanciaAjustada * cargaEfetiva;
    }
}
