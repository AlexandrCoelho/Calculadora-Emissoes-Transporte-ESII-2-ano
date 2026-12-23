package pt.ipp.estg.datahandler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.datamapping.Veiculo;
import pt.ipp.estg.enums.ModoTransporte;
import pt.ipp.estg.enums.TipoCombustivel;
import pt.ipp.estg.enums.TipoVeiculo;

import java.io.FileNotFoundException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VeiculoImporterTest {

    private Gestao gestao;
    private VeiculoImporter importer;

    @BeforeEach
    void setUp() {
        gestao = Gestao.getInstance();

        gestao.limparEmpresas();

        gestao.adicionarEmpresa("Empresa Alfa");
        gestao.adicionarEmpresa("Transportes Rocha");
        gestao.adicionarEmpresa("Logistica XPTO");

        importer = new VeiculoImporter(gestao);
    }

    // [ECP_IMP_VEI_01]
    @Test
    void importar_ImportarVeiculosComSucesso_VeiculosAdicionadosAsEmpresas() throws Exception {
        importer.importar("veiculos.csv");

        Empresa alfa = gestao.getEmpresaByNome("Empresa Alfa");
        assertNotNull(alfa, "A Empresa Alfa devia existir");

        List<Veiculo> veiculosAlfa = alfa.getVeiculos();
        assertEquals(2, veiculosAlfa.size(), "Empresa Alfa devia ter 2 veículos");

        Veiculo v1 = veiculosAlfa.get(0);
        assertEquals("11-AA-22", v1.getMatricula());
        assertEquals(TipoVeiculo.CAMIAO, v1.getTipoVeiculo());
        assertEquals(TipoCombustivel.DIESEL, v1.getTipoCombustivel());
        assertEquals(ModoTransporte.RODOVIARIO, v1.getModoTransporte());
        assertEquals(12.0, v1.getCapacidadeTonelada());
        assertEquals(5.5, v1.getConsumoMedio());

        Empresa rocha = gestao.getEmpresaByNome("Transportes Rocha");
        assertEquals(1, rocha.getVeiculos().size());
        assertEquals("77-CC-99", rocha.getVeiculos().get(0).getMatricula());


        Empresa xpto = gestao.getEmpresaByNome("Logistica XPTO");
        assertEquals(1, xpto.getVeiculos().size());
        assertEquals("VAGAO", xpto.getVeiculos().get(0).getTipoVeiculo().toString());
    }

    // [ECP_IMP_VEI_02]
    @Test
    void importar_FicheiroDiferenteDeCsv_Exception() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> importer.importar("veiculos.txt")
        );

        assertEquals("Formato inválido: deve ser CSV", exception.getMessage());
    }

    // [ECP_IMP_VEI_03]
    @Test
    void importar_FicheiroNaoExiste_Exception() {
        assertThrows(FileNotFoundException.class,
                () -> importer.importar("ficheiro_que_nao_existe.csv"));
    }

    // [ECP_IMP_VEI_04]
    @Test
    void importar_ResourceNameNull_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(null));
    }

    // [ECP_IMP_VEI_05]
    @Test
    void importar_ResourceNameVazio_Exception() {
        assertThrows(IllegalArgumentException.class,
                () -> importer.importar(""));
    }
}