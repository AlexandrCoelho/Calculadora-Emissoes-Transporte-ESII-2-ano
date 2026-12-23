package pt.ipp.estg.datahandler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Gestao;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;
import static pt.ipp.estg.enums.UnidadeEnergia.KWH;

class CadeiaImporterTest {
    private Gestao gestao;
    private CadeiaImporter importer;

    private static final String EMPRESA_ALFA = "Empresa Alfa";


    @BeforeEach
    void setUp()
    {
        gestao = Gestao.getInstance();
        gestao.limparCadeia();
        gestao.limparEmpresas();
        gestao.limparFatorEnergetico();

        gestao.adicionarEmpresa(EMPRESA_ALFA);

        Empresa empresa = gestao.getEmpresaByNome(EMPRESA_ALFA);

        if (empresa != null) {
            empresa.adicionarHub(
                    "Hub Gaia",
                    "Morada de Gaia",
                    100.0,
                    KWH
            );

            empresa.adicionarHub(
                    "Hub Porto",
                    "Morada do Porto",
                    120.0,
                    KWH
            );
        }

        importer = new CadeiaImporter();
    }

    //[ECP_IMP_CAD_01]
    @Test
    void importar_ImportarCadeiaComSucesso_CadeiaImportada() throws Exception {
        importer.importar("cadeia.csv");

        assertEquals(1, gestao.getCadeias().size());
    }

    //[ECP_IMP_CAD_02]
    @Test
    void importar_FicheiroDiferenteDeCsv_Cadeia_Exception() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> importer.importar("cadeia.txt"));
        assertEquals("Formato inválido: deve ser CSV", exception.getMessage());
    }

    //[ECP_IMP_CAD_03]
    @Test
    void importar_FicheiroNaoExiste_Exception() {
        assertThrows(FileNotFoundException.class,
                () -> importer.importar("nao_existe.csv"));
    }

    //[ECP_IMP_CAD_04]
    @Test
    void importar_ResourceNameNull_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(null));
    }

    //[ECP_IMP_CAD_05]
    @Test
    void importar_ResourceNameVazio_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(""));
    }
}
