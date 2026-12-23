package pt.ipp.estg.datahandler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Gestao;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class EmpresaImporterTest {

    private Gestao gestao;
    private EmpresaImporter importer;

    @BeforeEach
    void setUp() {
        gestao = Gestao.getInstance();
        gestao.limparEmpresas();
        importer = new EmpresaImporter(gestao);
    }

    // [ECP_IMP_EMP_01]
    @Test
    void importar_ImportarEmpresasComSucesso_EmpresasImportadas() throws Exception {
        importer.importar("empresas.csv");

        assertEquals(3, gestao.getEmpresas().size());

        assertNotNull(gestao.getEmpresaByNome("Empresa Alfa"));

        assertNotNull(gestao.getEmpresaByNome("Transportes Rocha"));
    }

    // [ECP_IMP_EMP_02]
    @Test
    void importar_FicheiroDiferenteDeCsv_Exception() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> importer.importar("empresas.txt")
        );

        assertEquals("Formato inválido: deve ser CSV", exception.getMessage());
    }

    // [ECP_IMP_EMP_03]
    @Test
    void importar_FicheiroNaoExiste_Exception() {
        assertThrows(FileNotFoundException.class,
                () -> importer.importar("nao_existe.csv"));
    }

    // [ECP_IMP_EMP_04]
    @Test
    void importar_ResourceNameNull_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(null));
    }

    // [ECP_IMP_EMP_05]
    @Test
    void importar_ResourceNameVazio_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(""));
    }
}
