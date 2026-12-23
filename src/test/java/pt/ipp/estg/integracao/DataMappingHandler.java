package pt.ipp.estg.integracao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datahandler.*;
import pt.ipp.estg.datamapping.Gestao;

import static org.junit.jupiter.api.Assertions.*;

class DataMappingHandler {

    private Gestao gestao;

    /**
     * Preparação do ambiente de teste.
     *
     * Este método garante que:
     *  - o estado global é limpo antes de cada teste
     *  - não existem resíduos de testes anteriores
     *  - o teste é totalmente reprodutível
     */
    @BeforeEach
    void setup() {
        gestao = Gestao.getInstance();
        gestao.limparEmpresas();
        gestao.limparCadeia();
        gestao.limparFatorEnergetico();
    }

    /**
     * Teste de integração completo do Data Mapping.
     *
     * Valida que:
     *  - todos os ficheiros CSV são corretamente importados
     *  - as empresas são criadas
     *  - veículos e hubs são corretamente associados às empresas
     *  - a cadeia de transporte é construída com todos os seus elementos
     *  - os fatores energéticos ficam disponíveis para cálculo
     *
     * Este teste cobre o cenário "end-to-end" do componente
     * Data Handler → Data Mapping.
     */
    @Test
    void importarTodosOsDados_csvValidos_mappingCompletoExecutado() throws Exception {

        new EmpresaImporter(gestao).importar("empresas.csv");
        new VeiculoImporter(gestao).importar("veiculos.csv");
        new HubImporter(gestao).importar("hubs.csv");
        new FatorEnergiaImporter(gestao).importar("fatoresEnergeticos.csv");
        new CadeiaImporter(gestao).importar("cadeia.csv");

        assertEquals(3, gestao.getEmpresas().size());

        var empresaAlfa = gestao.getEmpresaByNome("Empresa Alfa");
        assertNotNull(empresaAlfa);

        assertEquals(2, empresaAlfa.getVeiculos().size());
        assertEquals(2, empresaAlfa.getHubs().size());

        assertEquals(1, gestao.getCadeias().size());
        assertEquals(4, gestao.getCadeias().getFirst().getElementos().size());

        assertDoesNotThrow(() ->
                gestao.getValorTTW(
                        empresaAlfa.getVeiculos().getFirst().getTipoCombustivel()
                )
        );
    }
}