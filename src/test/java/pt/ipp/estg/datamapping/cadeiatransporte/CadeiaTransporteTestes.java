package pt.ipp.estg.datamapping.cadeiatransporte;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.CadeiaTransporte;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.datamapping.Hub;
import pt.ipp.estg.enums.UnidadeEnergia;

import static org.junit.jupiter.api.Assertions.*;

class CadeiaTransporteTestes {

    private CadeiaTransporte cadeia;

    // IDs constantes para controlo dos testes
    private int ID_EMPRESA_VALIDO = 1;
    private final int ID_NAO_EXISTENTE = 990000;
    private int ID_HUB_VALIDO = 2;

    @BeforeEach
    void setUp() {
        cadeia = new CadeiaTransporte();
        Gestao.getInstance().limparEmpresas();
        Gestao.getInstance().adicionarEmpresa("Empresa Testes");
        Empresa empresaCriada = Gestao.getInstance().getEmpresas().get(0);
        ID_EMPRESA_VALIDO = empresaCriada.getId();

        Hub hubCriado = empresaCriada.adicionarHub("Hub Testes", "Descrição do Hub Testes", 1000.0, UnidadeEnergia.KWH);
        ID_HUB_VALIDO = hubCriado.getId();
    }

    private void criarOperacaoHubBase() throws Exception {
        cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "Desc", 10);
    }

    /**
     * Secção dos testes para criarOperacaoTransporte
     */

    // --- Campo: idEmpresa ---

    // BVA_I1 (ECP_OT_2)
    @Test
    void criarOperacaoTransporte_idEmpresaZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(0, 10.0, 10.0, 10.0, 20, "AA-00-AA", "Desc"));
    }

    // BVA_I2 (ECP_OT_3)
    @Test
    void criarOperacaoTransporte_idEmpresaNaoExiste_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_NAO_EXISTENTE, 10.0, 10.0, 10.0, 20,"AA-00-AA", "Desc"));
    }

    // BVA_I3 (ECP_OT_1)
    @Test
    void criarOperacaoTransporte_idEmpresaExiste_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20, "AA-00-AA", "Desc");
        assertNotNull(resultado);

        assertEquals(ID_EMPRESA_VALIDO, resultado.getIdEmpresa());
    }

    // --- Campo: distanciaVazia ---

    @Test
    void criarOperacaoTransporte_distanciaVazioNegativo_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(
                        ID_EMPRESA_VALIDO,
                        10.0,
                        10.0,
                        10.0,
                        -1.0,
                        "AA-00-AA",
                        "Desc"
                ));
    }

    @Test
    void criarOperacaoTransporte_distanciaVazioMinimaValida_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(
                ID_EMPRESA_VALIDO,
                10.0,
                10.0,
                10.0,
                0.1,
                "AA-00-AA",
                "Desc"
        );

        assertNotNull(resultado);
        assertEquals(0.1, resultado.getDistanciaVazio());
    }

    // --- Campo: distanciaKm ---

    // BVA_K1 (ECP_OT_8)
    @Test
    void criarOperacaoTransporte_distanciaNegativa_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, -0.1, 10.0, 10.0, 20, "AA-00-AA", "Desc"));
    }

    // BVA_K2 (ECP_OT_8)
    @Test
    void criarOperacaoTransporte_distanciaZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 0.0, 10.0, 10.0, 20, "AA-00-AA", "Desc"));
    }

    // BVA_K3 (ECP_OT_7)
    @Test
    void criarOperacaoTransporte_distanciaMinimaValida_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 0.1, 10.0, 10.0, 20, "AA-00-AA", "Desc");
        assertNotNull(resultado);

        assertEquals(0.1, resultado.getDistanciaKm());
    }

    // --- Campo: cargaTonelada ---

    // BVA_C1 (ECP_OT_10)
    @Test
    void criarOperacaoTransporte_cargaNegativa_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, -0.1, 10.0, 20, "AA-00-AA", "Desc"));
    }

    // BVA_C2 (ECP_OT_10)
    @Test
    void criarOperacaoTransporte_cargaZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 0.0, 10.0, 20, "AA-00-AA", "Desc"));
    }

    // BVA_C3 (ECP_OT_9)
    @Test
    void criarOperacaoTransporte_cargaMinimaValida_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 0.1, 10.0, 20,"AA-00-AA", "Desc");
        assertNotNull(resultado);

        assertEquals(0.1, resultado.getCargaTonelada());
    }

    // --- Campo: consumoEstimado ---

    // BVA_E1 (ECP_OT_12)
    @Test
    void criarOperacaoTransporte_consumoNegativo_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, -0.1, 20,"AA-00-AA", "Desc"));
    }

    // BVA_E3 (ECP_OT_11)
    @Test
    void criarOperacaoTransporte_consumoMinimoValido_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 0.1, 20, "AA-00-AA", "Desc");
        assertNotNull(resultado);

        assertEquals(0.1, resultado.getConsumoEstimado());
    }

    // --- Campo: matricula ---

    // BVA_M_1
    @Test
    void criarOperacaoTransporte_matriculaNull_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20,null, "Desc"));
    }

    // BVA_M_2 (ECP_OT_14)
    @Test
    void criarOperacaoTransporte_matriculaVazia_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20,"", "Desc"));
    }

    // BVA_M_3 (ECP_OT_13)
    @Test
    void criarOperacaoTransporte_matriculaMinima_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20,"A", "Desc");
        assertNotNull(resultado);

        assertEquals("A", resultado.getVeiculo().getMatricula());

    }

    // BVA_M_4
    @Test
    void criarOperacaoTransporte_matriculaNormal_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0,20, "ABCD1", "Desc");
        assertNotNull(resultado);

        assertEquals("ABCD1", resultado.getVeiculo().getMatricula());
    }

    // BVA_M_5
    @Test
    void criarOperacaoTransporte_matriculaLimiteSuperior_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20,"ABCDEFTGDE", "Desc");
        assertNotNull(resultado);

        assertEquals("ABCDEFTGDE", resultado.getVeiculo().getMatricula());
    }

    // BVA_M_6 (ECP_OT_15)
    @Test
    void criarOperacaoTransporte_matriculaAcimaLimite_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20,"ABCDEFTGDET", "Desc"));
    }

    // --- Campo: descricao ---

    // BVA_D1 (ECP_OT_17)
    @Test
    void criarOperacaoTransporte_descricaoNull_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20,"AA", null));
    }

    // BVA_D2 (ECP_OT_18)
    @Test
    void criarOperacaoTransporte_descricaoVazia_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20,"AA", ""));
    }

    // BVA_D3 (ECP_OT_16)
    @Test
    void criarOperacaoTransporte_descricaoValida_sucesso() {
        var resultado = this.cadeia.criarOperacaoTransporte(ID_EMPRESA_VALIDO, 10.0, 10.0, 10.0, 20,"AA",
                "Odeio tabelas no GitLab");
        assertNotNull(resultado);

        assertEquals("Odeio tabelas no GitLab", resultado.getDescricao());
    }

    /**
     * Secção dos testes para criarOperacaoHub
     */

    // --- Campo: idEmpresa (Operação Hub) ---

    // BVA_IE1 (ECP_OH_2)
    @Test
    void criarOperacaoHub_idEmpresaZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoHub(0, ID_HUB_VALIDO, 10.0, "Desc", 10));
    }

    // BVA_IE2 (ECP_OH_3)
    @Test
    void criarOperacaoHub_idEmpresaNaoExiste_retornaFalse() {
        var resultado = this.cadeia.criarOperacaoHub(ID_NAO_EXISTENTE, ID_HUB_VALIDO, 10.0, "Desc", 10);
        assertNull(resultado);
    }

    // BVA_IE3 (ECP_OH_1)
    @Test
    void criarOperacaoHub_idEmpresaExiste_sucesso() {
        var resultado = this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "Desc", 10);
        assertNotNull(resultado);

        assertEquals(ID_EMPRESA_VALIDO, resultado.getIdEmpresa());
    }

    // --- Campo: idHub (Operação Hub) ---

    // BVA_IH1 (ECP_OH_5)
    @Test
    void criarOperacaoHub_idHubZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, 0, 10.0, "Desc", 10));
    }

    // BVA_IH2 (ECP_OH_6)
    @Test
    void criarOperacaoHub_idHubNaoExiste_retornaFalse() {
        var resultado = this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_NAO_EXISTENTE, 10.0, "Desc", 10);
        assertNull(resultado);
    }

    // BVA_IH3 (ECP_OH_4)
    @Test
    void criarOperacaoHub_idHubExiste_sucesso() {
        var resultado = this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "Desc", 10);
        assertNotNull(resultado);

        assertEquals(ID_EMPRESA_VALIDO, resultado.getIdEmpresa());
    }

    // --- Campo: tempoHoras (Operação Hub) ---

    // BVA_TH1 (ECP_OH_8)
    @Test
    void criarOperacaoHub_tempoNegativo_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, -0.1, "Desc", 10));
    }

    // BVA_TH2 (ECP_OH_8)
    @Test
    void criarOperacaoHub_tempoZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 0.0, "Desc", 10));
    }

    // BVA_TH3 (ECP_OH_7)
    @Test
    void criarOperacaoHub_tempoMinimoValido_sucesso() {
        var resultado = this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 0.1, "Desc", 10);
        assertNotNull(resultado);

        assertEquals(0.1, resultado.getTempoHoras());
    }

    // --- Campo: descricao (Operação Hub) ---

    // BVA_DH1 (ECP_OH_10)
    @Test
    void criarOperacaoHub_descricaoNull_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, null, 10));
    }

    // BVA_DH2 (ECP_OH_11)
    @Test
    void criarOperacaoHub_descricaoVazia_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "", 10));
    }

    // BVA_DH3 (ECP_OH_9)
    @Test
    void criarOperacaoHub_descricaoValida_sucesso() {
        var resultado = this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "Odeio tabelas no GitLab", 10);
        assertNotNull(resultado);

        assertEquals("Odeio tabelas no GitLab", resultado.getDescricao());
    }

    // BVA_CH1
    @Test
    void criarOperacaoHub_cargaNegativa_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "Desc", -0.1));
    }

    // BVA_CH2
    @Test
    void criarOperacaoHub_cargaZero_sucesso() {
        var resultado = this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "Desc", 0);
        assertNotNull(resultado);
        assertEquals(0, resultado.getCargaTonelada());
    }

    // BVA_CH3
    @Test
    void criarOperacaoHub_cargaValida_sucesso() {
        var resultado = this.cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "Desc", 0.1);
        assertNotNull(resultado);

        assertEquals(0.1, resultado.getCargaTonelada());
    }

    /**
     * Secção dos testes para removerElemento
     */

    // BVA_RE1 (ECP_RE_2)
    @Test
    void removerElemento_idZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> this.cadeia.removerElemento(0));
    }

    // BVA_RE2 (ECP_RE_3)
    @Test
    void removerElemento_idNaoExiste_throwsException() {
        assertFalse(cadeia.removerElemento(ID_NAO_EXISTENTE));
    }

    // BVA_RE3 (ECP_RE_1)
    @Test
    void removerElemento_idExiste_sucesso() throws Exception {
        var operacao = cadeia.criarOperacaoHub(ID_EMPRESA_VALIDO, ID_HUB_VALIDO, 10.0, "Desc", 10);

        assertTrue(cadeia.removerElemento(operacao.getId()));
    }

}