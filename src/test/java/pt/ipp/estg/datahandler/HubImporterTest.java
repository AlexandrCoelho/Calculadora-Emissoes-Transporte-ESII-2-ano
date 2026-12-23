package pt.ipp.estg.datahandler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.datamapping.Hub;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class HubImporterTest {

    private Gestao gestao;
    private HubImporter importer;

    private final static String EMPRESA_ALFA = "Empresa Alfa";
    private final static String LOGISTICA_XPTO = "Logistica XPTO";

    @BeforeEach
    void setUp() {
        gestao = Gestao.getInstance();
        gestao.limparEmpresas();
        gestao.adicionarEmpresa(EMPRESA_ALFA);
        gestao.adicionarEmpresa(LOGISTICA_XPTO);

        importer = new HubImporter(gestao);
    }

    /**
     * Verifica se um hub com o nome especificado já existe na empresa dada.
     *
     * @param nomeHub nome do hub a procurar
     * @param nomeEmpresa nome da empresa onde procurar o hub
     * @return true se o hub existir na empresa, false caso contrário
     *
     */
    private boolean existeHubNaEmpresa(String nomeHub, String nomeEmpresa) {
        Empresa empresa = gestao.getEmpresaByNome(nomeEmpresa);

        if (empresa == null || empresa.getHubs() == null) {
            return false;
        }

        for(Hub h : empresa.getHubs()) {
            if(h.getNome().equalsIgnoreCase(nomeHub)) {
                return true;
            }
        }
        return false;
    }

    // [ECP_IMP_HUB_01]
    @Test
    void importar_ImportarHubsComSucesso_HubsImportados() throws Exception {
        importer.importar("hubs.csv");
        assertTrue(existeHubNaEmpresa("Hub Porto", EMPRESA_ALFA),
                "O Hub Porto devia ter sido importado na Empresa Alfa");

        assertTrue(existeHubNaEmpresa("Hub Gaia", EMPRESA_ALFA),
                "O Hub Gaia devia ter sido importado na Empresa Alfa");

        assertTrue(existeHubNaEmpresa("Hub Penafiel", LOGISTICA_XPTO),
                "O Hub Penafiel devia ter sido importado na Logistica XPTO");

        assertEquals(2, gestao.getEmpresaByNome(EMPRESA_ALFA).getHubs().size());
        assertEquals(1, gestao.getEmpresaByNome(LOGISTICA_XPTO).getHubs().size());
    }

    // [ECP_IMP_HUB_02]
    @Test
    void importar_FicheiroDiferenteDeCsv_Exception() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> importer.importar("hubs.txt")
        );
        assertEquals("Formato inválido: deve ser CSV", exception.getMessage());
    }

    // [ECP_IMP_HUB_03]
    @Test
    void importar_FicheiroNaoExiste_Exception() {
        assertThrows(FileNotFoundException.class,
                () -> importer.importar("nao_existe.csv"));
    }

    // [ECP_IMP_HUB_04]
    @Test
    void importar_ResourceNameNull_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(null));
    }

    // [ECP_IMP_HUB_05]
    @Test
    void importar_ResourceNameVazio_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(""));
    }
}