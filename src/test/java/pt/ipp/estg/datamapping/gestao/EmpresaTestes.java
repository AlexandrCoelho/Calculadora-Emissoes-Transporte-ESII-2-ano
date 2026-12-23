package pt.ipp.estg.datamapping.gestao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Empresa;
import pt.ipp.estg.datamapping.Gestao;
import static org.junit.jupiter.api.Assertions.*;


class EmpresaTestes {
    private Gestao gestao;

    @BeforeEach
    void setUp() {
        gestao = Gestao.getInstance();
        gestao.limparEmpresas();
    }

    private void criarEmpresa(String nome) {
        gestao.adicionarEmpresa(nome);
    }

    @Test
    void adicionarEmpresa_nomeNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> criarEmpresa(null));
    }

    @Test
    void adicionarEmpresa_nomeVazio_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> criarEmpresa(""));
    }

    @Test
    void adicionarEmpresa_nomeComDemasiadosChar_throwsException() {
        String nome = "A".repeat(51);
        assertThrows(IllegalArgumentException.class, () -> criarEmpresa(nome));
    }

    @Test
    void adicionarEmpresa_nomeValidoNoLimite_Success() {
        criarEmpresa("l");

        Empresa empresa = gestao.getEmpresas().getFirst();

        assertNotNull(empresa);

        assertEquals("l", empresa.getNome());

        criarEmpresa("A".repeat(50));

        empresa = gestao.getEmpresas().get(1);

        assertNotNull(empresa);

        assertEquals("A".repeat(50), empresa.getNome());
    }

    @Test
    void adicionarEmpresa_nomeValido_Success() {
        criarEmpresa("lalala");

        Empresa empresa = gestao.getEmpresas().getFirst();

        assertEquals("lalala", empresa.getNome());
    }

    @Test
    void adicionarEmpresa_nomeDuplicado_throwsException() {
        criarEmpresa("Company ola");
        assertThrows(IllegalArgumentException.class, () -> criarEmpresa("Company ola"));
    }

    @Test
    void removerEmpresa_empresaNaoExiste_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> gestao.removerEmpresa(1));
    }

    @Test
    void removerEmpresa_empresaExiste_Success() {
        criarEmpresa("lalala");

        Empresa empresa = gestao.getEmpresas().getFirst();

        assertNotNull(empresa);

        gestao.removerEmpresa(empresa.getId());

        assertNull(gestao.getEmpresaById(empresa.getId()));
    }
}
