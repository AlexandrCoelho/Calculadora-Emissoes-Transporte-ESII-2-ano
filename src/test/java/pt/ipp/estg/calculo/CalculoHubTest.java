package pt.ipp.estg.calculo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.datamapping.Hub;
import pt.ipp.estg.datamapping.OperacaoHub;
import pt.ipp.estg.enums.TipoCalculo;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.enums.UnidadeEnergia;

class CalculoHubTest {

    private CalculoHub calculoHub;
    private Gestao gestao;
    private static final double FATOR_WTT_ELETRICO = 0.38;
    private static final double CARGA_ATIVIDADE = 20.0;

    private Hub criarHubEletrico(double consumoMedio) {
        return new Hub("Hub Teste", "Rua X", consumoMedio, UnidadeEnergia.KWH);
    }

    private OperacaoHub criarOperacao(double consumoReal, double tempo, double consumoMedioHub) {
        Hub h = criarHubEletrico(consumoMedioHub);
        return new OperacaoHub(1, "Op Teste", tempo, h, consumoReal, CARGA_ATIVIDADE);
    }

    @BeforeEach
    void setUp() {
        gestao = Gestao.getInstance();
        gestao.limparFatorEnergetico();

        gestao.adicionarFatorEnergetico(TipoCombustivel.ELETRICO, 0.0, FATOR_WTT_ELETRICO);

        calculoHub = new CalculoHub();
    }

    @Test
    void calcularEmissoesHub_ElementoTransporteNull_Exception() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> calculoHub.calcular(null));
    }

    @Test
    void calcularEmissoesHub_ConsumoMedioASerUsado_Sucesso() {
        OperacaoHub operacao = criarOperacao(0, 10, 10);
        ItemResultado resultado = calculoHub.calcular(operacao);

        double wttEsperado = 10 * 10 * gestao.getValorWTT(TipoCombustivel.ELETRICO);
        double intensidadeEsperada = wttEsperado / CARGA_ATIVIDADE;

        Assertions.assertEquals(0.0, resultado.getEmissoesTTW());
        Assertions.assertEquals(wttEsperado, resultado.getEmissoesWTT());
        Assertions.assertEquals(wttEsperado, resultado.getEmissoesTotalWTW());
        Assertions.assertEquals(CARGA_ATIVIDADE, resultado.getAtividade());
        Assertions.assertEquals(intensidadeEsperada, resultado.getIntensidade());
        Assertions.assertEquals(TipoCalculo.SECUNDARIO, resultado.getMetodoUsado());
    }

    @Test
    void calcularEmissoesHub_ConsumoFornecido_Sucesso() {
        OperacaoHub operacao = criarOperacao(10, 10, 10);
        ItemResultado resultado = calculoHub.calcular(operacao);

        double wttEsperado = 10 * gestao.getValorWTT(TipoCombustivel.ELETRICO);
        double intensidadeEsperada = wttEsperado / CARGA_ATIVIDADE;

        Assertions.assertEquals(0.0, resultado.getEmissoesTTW());
        Assertions.assertEquals(wttEsperado, resultado.getEmissoesWTT());
        Assertions.assertEquals(wttEsperado, resultado.getEmissoesTotalWTW());
        Assertions.assertEquals(CARGA_ATIVIDADE, resultado.getAtividade());
        Assertions.assertEquals(intensidadeEsperada, resultado.getIntensidade());
        Assertions.assertEquals(TipoCalculo.PRIMARIO, resultado.getMetodoUsado());
    }
}