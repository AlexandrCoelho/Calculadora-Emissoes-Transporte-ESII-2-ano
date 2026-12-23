package pt.ipp.estg.datamapping.empresa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.enums.ModoTransporte;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.enums.TipoVeiculo;

import static org.junit.jupiter.api.Assertions.*;

class VeiculoTestes {
    private Empresa empresa;
    private final String MATRICULA_BASE = "EDIT1";

    @BeforeEach
    void setUp() {
        empresa = new Empresa("Empresa Teste");
    }

    private void criarVeiculoBase() throws Exception {
        empresa.adicionarVeiculo(MATRICULA_BASE, TipoVeiculo.CARRO,
                TipoCombustivel.GASOLINA, ModoTransporte.RODOVIARIO,
                1.0, 1.0);
    }

    /**
     * Secção dos testes para adicionar veiculo
     */

    // BVA_AV_1
    @Test
    void adicionarVeiculo_matriculaNull_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo(null, TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                        ModoTransporte.RODOVIARIO, 1.0, 1.0));
    }

    // BVA_AV_2
    @Test
    void adicionarVeiculo_matriculaVazia_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo("", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                        ModoTransporte.RODOVIARIO, 1.0, 1.0));
    }

    // BVA_AV_3
    @Test
    void adicionarVeiculo_matriculaMinValida_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("A", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, 1.0);

        assertNotNull(v);

        assertEquals("A", v.getMatricula());
    }

    // BVA_AV_4
    @Test
    void adicionarVeiculo_matriculaNormalValida_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("ABCD1", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, 1.0);

        assertNotNull(v);

        assertEquals("ABCD1", v.getMatricula());
    }

    // BVA_AV_5
    @Test
    void adicionarVeiculo_matriculaMaxValida_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("ABCDEFTGDE", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, 1.0);

        assertNotNull(v);

        assertEquals("ABCDEFTGDE", v.getMatricula());
    }

    // BVA_AV_6
    @Test
    void adicionarVeiculo_matriculaMuitoLonga_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo("ABCDEFTGDET", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                        ModoTransporte.RODOVIARIO, 1.0, 1.0));
    }

    // BVA_AV_7
    @Test
    void adicionarVeiculo_capacidadeNegativa_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo("AA1", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                        ModoTransporte.RODOVIARIO, -10, 1.0));
    }

    // BVA_AV_8
    @Test
    void adicionarVeiculo_capacidadeZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo("AA2", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                        ModoTransporte.RODOVIARIO, 0, 1.0));
    }

    // BVA_AV_9
    @Test
    void adicionarVeiculo_capacidadeMinValida_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("AA3", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 0.1, 1.0);

        assertNotNull(v);
        assertEquals(0.1, v.getCapacidadeTonelada());
    }

    // BVA_AV_10
    @Test
    void adicionarVeiculo_capacidadeMediaValida_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("AA4", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 500, 1.0);

        assertNotNull(v);
        assertEquals(500, v.getCapacidadeTonelada());
    }

    // BVA_AV_11
    @Test
    void adicionarVeiculo_capacidadeMaxValida_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("AA5", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, Double.MAX_VALUE, 1.0);

        assertNotNull(v);
    }

    // BVA_AV_12
    @Test
    void adicionarVeiculo_consumoNegativo_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo("AA6", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                        ModoTransporte.RODOVIARIO, 1.0, -10));
    }

    // BVA_AV_13
    @Test
    void adicionarVeiculo_consumoZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo("AA7", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                        ModoTransporte.RODOVIARIO, 1.0, 0));
    }

    // BVA_AV_14
    @Test
    void adicionarVeiculo_consumoMinValido_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("AA8", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, 0.1);

        assertNotNull(v);
        assertEquals(0.1, v.getConsumoMedio());
    }

    // BVA_AV_15
    @Test
    void adicionarVeiculo_consumoMedioValido_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("AA9", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, 50);

        assertNotNull(v);
    }

    // BVA_AV_16
    @Test
    void adicionarVeiculo_consumoMaxValido_sucesso() throws Exception {
        var v = empresa.adicionarVeiculo("AA10", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, Double.MAX_VALUE);

        assertNotNull(v);
    }

    // ECP_VA_5
    @Test
    void adicionarVeiculo_tipoVeiculoNull_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo("TV1", null, TipoCombustivel.GASOLINA,
                        ModoTransporte.RODOVIARIO, 1.0, 1.0));
    }

    // ECP_VA_6
    @Test
    void adicionarVeiculo_tipoVeiculoForaDominio_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarVeiculo("TV2", TipoVeiculo.valueOf("INVALIDO"),
                        TipoCombustivel.GASOLINA, ModoTransporte.RODOVIARIO, 1.0, 1.0));
    }

    // ECP_VA_8
    @Test
    void adicionarVeiculo_tipoCombustivelNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.adicionarVeiculo("TC1", TipoVeiculo.CARRO, null,
                ModoTransporte.RODOVIARIO, 1.0, 1.0));
    }

    // ECP_VA_9
    @Test
    void adicionarVeiculo_tipoCombustivelForaDominio_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.adicionarVeiculo("TC2", TipoVeiculo.CARRO,
                TipoCombustivel.valueOf("INVALIDO"),
                ModoTransporte.RODOVIARIO, 1.0, 1.0));
    }

    // ECP_VA_11
    @Test
    void adicionarVeiculo_modoTransporteNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.adicionarVeiculo("MT1", TipoVeiculo.CARRO,
                TipoCombustivel.GASOLINA, null, 1.0, 1.0));
    }

    // ECP_VA_12
    @Test
    void adicionarVeiculo_modoTransporteForaDominio_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.adicionarVeiculo("MT2", TipoVeiculo.CARRO,
                TipoCombustivel.GASOLINA,
                ModoTransporte.valueOf("INVALIDO"), 1.0, 1.0));
    }

    /**
     * Secção dos testes para remover veiculo
     */

    // [ECP_RV_1]
    @Test
    void removerVeiculo_matriculaValida_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.removerVeiculo(MATRICULA_BASE);

        assertDoesNotThrow(() -> empresa.getVeiculoByMatricula(MATRICULA_BASE));
    }

    // ECP_RV_4
    @Test
    void removerVeiculo_matriculaNaoExiste_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.removerVeiculo("XXX99"));
    }

    // BVA_RM_1
    @Test
    void removerVeiculo_matriculaNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.removerVeiculo(null));
    }

    // BVA_RM_2
    @Test
    void removerVeiculo_matriculaVazia_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.removerVeiculo(""));
    }

    // BVA_RM_3
    @Test
    void removerVeiculo_matriculaMinValida_sucesso() throws Exception {
        empresa.adicionarVeiculo("A", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, 1.0);

        empresa.removerVeiculo("A");

        assertDoesNotThrow(() -> empresa.getVeiculoByMatricula("A"));
    }

    // BVA_RM_4
    @Test
    void removerVeiculo_matriculaNormalValida_sucesso() throws Exception {
        empresa.adicionarVeiculo("ABCD1", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, 1.0);

        empresa.removerVeiculo("ABCD1");

        assertDoesNotThrow(() -> empresa.getVeiculoByMatricula("ABCD1"));
    }

    // BVA_RM_5
    @Test
    void removerVeiculo_matriculaMaxValida_sucesso() throws Exception {
        empresa.adicionarVeiculo("ABCDEFTGDE", TipoVeiculo.CARRO, TipoCombustivel.GASOLINA,
                ModoTransporte.RODOVIARIO, 1.0, 1.0);

        empresa.removerVeiculo("ABCDEFTGDE");

        assertDoesNotThrow(() -> empresa.getVeiculoByMatricula("ABCDEFTGDE"));
    }

    // BVA_RM_6
    @Test
    void removerVeiculo_matriculaMuitoLonga_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.removerVeiculo("ABCDEFTGDET"));
    }

    /**
     * Secção dos testes para editar a capacidade do veiculo
     */

    // ECP_EV_1
    @Test
    void editarVeiculoCapacidade_matriculaValida_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoCapacidade(MATRICULA_BASE, 10);

        assertEquals(10, empresa.getVeiculoByMatricula(MATRICULA_BASE).getCapacidadeTonelada());
    }

    // ECP_EV_2
    @Test
    void editarVeiculoCapacidade_matriculaMuitoLonga_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade("ABCDEFGHIJK", 5));
    }

    // ECP_EVC_4
    @Test
    void editarVeiculoCapacidade_matriculaNaoExiste_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade("XXXXX", 5));
    }

    // ECP_EVC_5
    @Test
    void editarVeiculoCapacidade_valorPositivo_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoCapacidade(MATRICULA_BASE, 3.5);

        assertEquals(3.5, empresa.getVeiculoByMatricula(MATRICULA_BASE).getCapacidadeTonelada());
    }

    // ECP_EVC_6
    @Test
    void editarVeiculoCapacidade_valoresInvalidos_throwsException() throws Exception {
        criarVeiculoBase();

        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade(MATRICULA_BASE, 0));

        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade(MATRICULA_BASE, -10));
    }

    // BVA_EVC_1
    @Test
    void editarVeiculoCapacidade_matriculaNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade(null, 5));
    }

    // BVA_EVC_2
    @Test
    void editarVeiculoCapacidade_matriculaVazia_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade("", 5));
    }

    // BVA_EVC_3
    @Test
    void editarVeiculoCapacidade_matriculaMinValida_sucesso() throws Exception {
        empresa.adicionarVeiculo("A", TipoVeiculo.CARRO,
                TipoCombustivel.GASOLINA, ModoTransporte.RODOVIARIO,
                1.0, 1.0);

        empresa.editarVeiculoCapacidade("A", 2);
        assertEquals(2, empresa.getVeiculoByMatricula("A").getCapacidadeTonelada());
    }

    // BVA_EVC_4
    @Test
    void editarVeiculoCapacidade_matriculaNormalValida_sucesso() throws Exception {
        empresa.adicionarVeiculo("ABCD1", TipoVeiculo.CARRO,
                TipoCombustivel.GASOLINA, ModoTransporte.RODOVIARIO,
                1.0, 1.0);

        empresa.editarVeiculoCapacidade("ABCD1", 4);

        assertEquals(4, empresa.getVeiculoByMatricula("ABCD1").getCapacidadeTonelada());
    }

    // BVA_EVC_5
    @Test
    void editarVeiculoCapacidade_matriculaMaxValida_sucesso() throws Exception {
        empresa.adicionarVeiculo("ABCDEFTGDE", TipoVeiculo.CARRO,
                TipoCombustivel.GASOLINA, ModoTransporte.RODOVIARIO,
                1.0, 1.0);

        empresa.editarVeiculoCapacidade("ABCDEFTGDE", 6);

        assertEquals(6, empresa.getVeiculoByMatricula("ABCDEFTGDE").getCapacidadeTonelada());
    }

    // BVA_EVC_6
    @Test
    void editarVeiculoCapacidade_matriculaLonga_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade("ABCDEFTGDET", 5));
    }

    // BVA_EVC_13
    @Test
    void editarVeiculoCapacidade_negativa_throwsException() throws Exception {
        criarVeiculoBase();

        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade(MATRICULA_BASE, -10));
    }

    // BVA_EVC_14
    @Test
    void editarVeiculoCapacidade_zero_throwsException() throws Exception {
        criarVeiculoBase();

        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoCapacidade(MATRICULA_BASE, 0));
    }

    // BVA_EVC_15
    @Test
    void editarVeiculoCapacidade_minValida_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoCapacidade(MATRICULA_BASE, 0.1);

        assertEquals(0.1, empresa.getVeiculoByMatricula(MATRICULA_BASE).getCapacidadeTonelada());
    }

    // BVA_EVC_16
    @Test
    void editarVeiculoCapacidade_mediaValida_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoCapacidade(MATRICULA_BASE, 500);

        assertEquals(500, empresa.getVeiculoByMatricula(MATRICULA_BASE).getCapacidadeTonelada());
    }

    // BVA_EVC_17
    @Test
    void editarVeiculoCapacidade_maxValida_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoCapacidade(MATRICULA_BASE, Double.MAX_VALUE);

        assertEquals(Double.MAX_VALUE, empresa.getVeiculoByMatricula(MATRICULA_BASE).getCapacidadeTonelada());
    }

    /**
     * Secção dos testes para editar o consumo médio do veiculo
     */

    // BVA_EVC_7
    @Test
    void editarVeiculoConsumo_matriculaNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoConsumo(null, 5.0));
    }

    // BVA_EVC_8
    @Test
    void editarVeiculoConsumo_matriculaVazia_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoConsumo("", 5.0));
    }

    // BVA_EVC_9
    @Test
    void editarVeiculoConsumo_matriculaMinValida_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoConsumo(MATRICULA_BASE, 2.0);

        assertEquals(2.0, empresa.getVeiculoByMatricula(MATRICULA_BASE).getConsumoMedio());
    }

    // BVA_EVC_10
    @Test
    void editarVeiculoConsumo_matriculaNormalValida_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoConsumo(MATRICULA_BASE, 3.0);

        assertEquals(3.0, empresa.getVeiculoByMatricula(MATRICULA_BASE).getConsumoMedio());
    }

    // BVA_EVC_11
    @Test
    void editarVeiculoConsumo_matriculaMaxValida_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoConsumo(MATRICULA_BASE, 4.0);

        assertEquals(4.0, empresa.getVeiculoByMatricula(MATRICULA_BASE).getConsumoMedio());
    }

    // BVA_EVC_12
    @Test
    void editarVeiculoConsumo_matriculaMuitoLonga_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoConsumo("ABCDEFTGDET", 5.0));
    }

    // BVA_EVC_18
    @Test
    void editarVeiculoConsumo_consumoNegativo_throwsException() throws Exception {
        criarVeiculoBase();

        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoConsumo(MATRICULA_BASE, -10));
    }

    // BVA_EVC_19
    @Test
    void editarVeiculoConsumo_consumoZero_throwsException() throws Exception {
        criarVeiculoBase();

        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoConsumo(MATRICULA_BASE, 0));
    }

    // BVA_EVC_20
    @Test
    void editarVeiculoConsumo_consumoMinValido_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoConsumo(MATRICULA_BASE, 0.1);

        assertEquals(0.1, empresa.getVeiculoByMatricula(MATRICULA_BASE).getConsumoMedio());
    }

    // BVA_EVC_21
    @Test
    void editarVeiculoConsumo_consumoMedioValido_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoConsumo(MATRICULA_BASE, 50);

        assertEquals(50, empresa.getVeiculoByMatricula(MATRICULA_BASE).getConsumoMedio());
    }

    // BVA_EVC_22
    @Test
    void editarVeiculoConsumo_consumoMaxValido_sucesso() throws Exception {
        criarVeiculoBase();

        empresa.editarVeiculoConsumo(MATRICULA_BASE, Double.MAX_VALUE);

        assertEquals(Double.MAX_VALUE, empresa.getVeiculoByMatricula(MATRICULA_BASE).getConsumoMedio());
    }

    // ECP_EVC_10
    @Test
    void editarVeiculoConsumo_matriculaNaoExiste_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarVeiculoConsumo("XXXXX", 5.0));
    }
}
