package pt.ipp.estg.datamapping.empresa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Hub;
import pt.ipp.estg.enums.UnidadeEnergia;

import static org.junit.jupiter.api.Assertions.*;

class HubTestes {

    private Empresa empresa;
    private Hub hubBase;
    private int idBase;

    @BeforeEach
    void setUp() {
        empresa = new Empresa("Empresa Teste");
    }

    private void criarHubBase() throws Exception {
        hubBase = empresa.adicionarHub("Hub Base", "Rua Base, 1", 100.0, UnidadeEnergia.KWH);
        idBase = hubBase.getId();
    }

    /**
     * Secção dos testes para adicionarHub
     */

    // BVA_N1
    @Test
    void adicionarHub_nomeNull_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarHub(null, "Rua Teste", 50.0, UnidadeEnergia.KWH));
    }

    // BVA_N2
    @Test
    void adicionarHub_nomeVazio_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarHub("", "Rua Teste", 50.0, UnidadeEnergia.KWH));
    }

    // BVA_N3
    @Test
    void adicionarHub_nomeMinValido_sucesso() throws Exception {
        Hub h = empresa.adicionarHub("A", "Rua Teste", 50.0, UnidadeEnergia.KWH);
        assertNotNull(h);
        assertEquals("A", h.getNome());
    }

    // BVA_N4
    @Test
    void adicionarHub_nomeDuplicado_throwsException() throws Exception {
        criarHubBase();

        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarHub("Hub Base", "Rua Nova", 20.0, UnidadeEnergia.MJ));
    }

    // BVA_M1
    @Test
    void adicionarHub_moradaNull_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarHub("Hub Morada", null, 50.0, UnidadeEnergia.KWH));
    }

    // BVA_M2
    @Test
    void adicionarHub_moradaVazia_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarHub("Hub Morada", "", 50.0, UnidadeEnergia.KWH));
    }

    // BVA_M3
    @Test
    void adicionarHub_moradaMinValida_sucesso() throws Exception {
        Hub h = empresa.adicionarHub("Hub Morada", "R", 50.0, UnidadeEnergia.KWH);
        assertNotNull(h);
        assertEquals("R", h.getMorada());
    }

    // BVA_C1
    @Test
    void adicionarHub_consumoNegativo_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarHub("Hub Consumo", "Rua Teste", -0.1, UnidadeEnergia.KWH));
    }

    // BVA_C2
    @Test
    void adicionarHub_consumoZero_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarHub("Hub Consumo", "Rua Teste", 0.0, UnidadeEnergia.KWH));
    }

    // BVA_C3
    @Test
    void adicionarHub_consumoMinValido_sucesso() throws Exception {
        Hub h = empresa.adicionarHub("Hub Consumo", "Rua Teste", 0.1, UnidadeEnergia.KWH);
        assertNotNull(h);
        assertEquals(0.1, h.getConsumoEnergiaMedia());
    }

    // BVA_U1
    @Test
    void adicionarHub_unidadeNull_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> empresa.adicionarHub("Hub Unidade", "Rua Teste", 50.0, null));
    }

    // BVA_U2
    @Test
    void adicionarHub_unidadeKWH_sucesso() throws Exception {
        Hub hKWH = empresa.adicionarHub("Hub KWH", "Rua Teste", 50.0, UnidadeEnergia.KWH);
        assertNotNull(hKWH);
        assertEquals(UnidadeEnergia.KWH, hKWH.getUnidadeEnergia());
    }

    // BVA_U3
    @Test
    void adicionarHub_unidadeMJ_sucesso() throws Exception {
        Hub hMJ = empresa.adicionarHub("Hub MJ", "Rua Teste", 50.0, UnidadeEnergia.MJ);
        assertNotNull(hMJ);
        assertEquals(UnidadeEnergia.MJ, hMJ.getUnidadeEnergia());
    }

    /**
     * Secção dos testes para removerHub(int id)
     */

    // BVA_R1
    @Test
    void removerHub_idNegativo_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.removerHub(-1));
    }

    // BVA_R2
    @Test
    void removerHub_idZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.removerHub(0));
    }

    // BVA_R3
    @Test
    void removerHub_idNaoExiste_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.removerHub(9999));
    }

    // BVA_R4
    @Test
    void removerHub_idValidoExiste_sucesso() throws Exception {
        criarHubBase();
        empresa.removerHub(idBase);
        assertDoesNotThrow(() -> empresa.getHubsById(idBase));
    }

    /**
     * Secção dos testes para editarHub(int id, double novoConsumoEnergia)
     */

    // BVA_E1
    @Test
    void editarHub_idZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarHub(0, 50.0));
    }

    // BVA_E2
    @Test
    void editarHub_idNaoExiste_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> empresa.editarHub(9999, 50.0));
    }

    // BVA_C1
    @Test
    void editarHub_consumoNegativo_throwsException() throws Exception {
        criarHubBase();
        assertThrows(IllegalArgumentException.class, () -> empresa.editarHub(idBase, -0.1));
    }

    // BVA_C2
    @Test
    void editarHub_consumoZero_throwsException() throws Exception {
        criarHubBase();
        assertThrows(IllegalArgumentException.class, () -> empresa.editarHub(idBase, 0.0));
    }

    // BVA_E3 e BVA_C3
    @Test
    void editarHub_idValidoConsumoMinValido_sucesso() throws Exception {
        criarHubBase();

        empresa.editarHub(idBase, 0.1);

        Hub hubEditado = empresa.getHubsById(idBase);
        assertEquals(0.1, hubEditado.getConsumoEnergiaMedia());
    }

    @Test
    void editarHub_idValidoConsumoNormal_sucesso() throws Exception {
        criarHubBase();

        empresa.editarHub(idBase, 123.45);

        Hub hubEditado = empresa.getHubsById(idBase);
        assertEquals(123.45, hubEditado.getConsumoEnergiaMedia());
    }
}
