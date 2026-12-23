package pt.ipp.estg.datahandler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.enums.TipoCombustivel;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class FatorEnergiaImporterTest {
    private Gestao gestao;
    private FatorEnergiaImporter importer;

    @BeforeEach
    void setUp() {
        gestao = Gestao.getInstance();
        gestao.limparFatorEnergetico();
        importer = new FatorEnergiaImporter(gestao);
    }

    // [ECP_IMP_EMP_01]
    @Test
    void importar_ImportarEmpresasComSucesso_FatoresEnergiaImportados() throws Exception {
        importer.importar("fatoresEnergeticos.csv");

        assertEquals(3.16, gestao.getValorTTW(TipoCombustivel.DIESEL));
        assertEquals(0.38, gestao.getValorWTT(TipoCombustivel.DIESEL));

        assertEquals(3.02, gestao.getValorTTW(TipoCombustivel.GPL));
        assertEquals(0.35, gestao.getValorWTT(TipoCombustivel.GPL));

        assertEquals(0, gestao.getValorTTW(TipoCombustivel.ELETRICO));
        assertEquals(0.3, gestao.getValorWTT(TipoCombustivel.ELETRICO));

        assertEquals(3.02, gestao.getValorTTW(TipoCombustivel.GASOLINA));
        assertEquals(0.44, gestao.getValorWTT(TipoCombustivel.GASOLINA));

    }

    // [ECP_IMP_FTE_02]
    @Test
    void importar_FicheiroDiferenteDeCsv_Exception() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> importer.importar("fatoresEnergeticos.txt")
        );

        assertEquals("Formato inválido: deve ser CSV", exception.getMessage());
    }

    // [ECP_IMP_FTE_03]
    @Test
    void importar_FicheiroNaoExiste_Exception() {
        assertThrows(FileNotFoundException.class,
                () -> importer.importar("nao_existe.csv"));
    }

    // [ECP_IMP_FTE_04]
    @Test
    void importar_ResourceNameNull_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(null));
    }

    // [ECP_IMP_FTE_05]
    @Test
    void importar_ResourceNameVazio_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(""));
    }
}
