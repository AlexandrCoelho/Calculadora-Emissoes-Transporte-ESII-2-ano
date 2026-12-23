package pt.ipp.estg.datamapping.gestao;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Gestao;

class GestaoCadeiaTestes {
    private final String NOME_CADEIA = "Empresa X";
    private final String DESCRICAO_CADEIA = "Transporte de iogurtes de camarão";

    private Gestao gestao;

    @BeforeEach
    void setUp() {
        gestao = Gestao.getInstance();
        gestao.limparCadeia();
    }

    /*
     * Secção dos testes de Adicionar Cadeia de Transporte
     */
    // BVA_AC1
    @Test
    void adicionarCadeia_nomeNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            this.gestao.adicionarCadeia(null, DESCRICAO_CADEIA);
        });
    }

    // BVA_AC2
    @Test
    void adicionarCadeia_nomeVazio_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            this.gestao.adicionarCadeia("", DESCRICAO_CADEIA);
        });
    }

    // BVA_AC3
    @Test
    void adicionarCadeia_nome51Caracteres_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            this.gestao.adicionarCadeia("UjGyAMpgkAvcbwGGFnUSmNfkqUHyXntHLmjhEvvpdBxhurquumh", DESCRICAO_CADEIA);
        });
    }

    // BVA_AC4
    @Test
    void adicionarCadeia_nome50Caracteres_noException() {
        assertDoesNotThrow(() -> {
            this.gestao.adicionarCadeia("mgddjBATVmpaLUSnDdrcyHgShpTHBcfWFypZhUqgMFcXnDMGiJ", DESCRICAO_CADEIA);
        });
    }

    // BVA_AC5
    @Test
    void adicionarCadeia_nomeA_noExceprtion() {
        assertDoesNotThrow(() -> {
            this.gestao.adicionarCadeia("A", DESCRICAO_CADEIA);
        });
    }

    // BVA_AC6
    @Test
    void adicionarCadeia_nomeRegular_noException() {
        assertDoesNotThrow(() -> {
            this.gestao.adicionarCadeia("Cadeia A", DESCRICAO_CADEIA);
        });
    }

    // BVA_AC7
    @Test
    void adicionarCadeia_descricaoNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            this.gestao.adicionarCadeia(this.NOME_CADEIA, null);
        });
    }

    // BVA_AC8
    @Test
    void adicionarCadeia_descricaoVazia_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            this.gestao.adicionarCadeia(this.NOME_CADEIA, "");
        });
    }

    // BVA_AC9
    @Test
    void adicionarCadeia_descricao501Caracteres_throwsException() {
        String descricao = "Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Aenean commodo ligula eget dolor. Aenean massa. Cum sociis natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Donec quam felis, ultricies nec, pellentesque eu, pretium quis, sem. Nulla consequat massa quis enim. Donec pede justo, fringilla vel, aliquet nec, vulputate eget, arcu. In enim justo, rhoncus ut, imperdiet a, venenatis vitae, justo. Nullam dictum felis eu pede mollis pretium. Integer tincidunt. Cras dapibus";

        assertThrows(IllegalArgumentException.class, () -> {
            this.gestao.adicionarCadeia(this.NOME_CADEIA,
                    descricao);
        });
    }

    // BVA_AC10
    @Test
    void adicionarCadeia_descricaoLetraD_noException() {
        String descricao = "D";

        assertDoesNotThrow(() -> {
            this.gestao.adicionarCadeia(this.NOME_CADEIA,
                    descricao);
        });
    }

    // BVA_AC11
    @Test
    void adicionarCadeia_descricao500Caracteres_noException() {
        String descricao = "Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Aenean commodo ligula eget dolor. Aenean massa. Cum sociis natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Donec quam felis, ultricies nec, pellentesque eu, pretium quis, sem. Nulla consequat massa quis enim. Donec pede justo, fringilla vel, aliquet nec, vulputate eget, arcu. In enim justo, rhoncus ut, imperdiet a, venenatis vitae, justo. Nullam dictum felis eu pede mollis pretium. Integer tincidunt. Cras dapibu";

        assertDoesNotThrow(() -> {
            this.gestao.adicionarCadeia(this.NOME_CADEIA,
                    descricao);
        });
    }

    // BVA_AC12
    @Test
    void adicionarCadeia_descricaoRegular_noException() {
        assertDoesNotThrow(() -> {
            this.gestao.adicionarCadeia(this.NOME_CADEIA,
                    this.DESCRICAO_CADEIA);
        });
    }

    /*
     * Secção dos testes de Remover Cadeia de Transporte
     */
    // BVA_RC1
    @Test
    void removerCadeia_idInvalido_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->this.gestao.removerCadeia(-1));
    }

    // BVA_RC2
    @Test
    void removerCadeia_idZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->this.gestao.removerCadeia(0));
    }

    // BVA_RC3
    @Test
    void removerCadeia_idUm_noException() {
        this.gestao.adicionarCadeia(this.NOME_CADEIA, this.DESCRICAO_CADEIA);

        assertThrows(IllegalArgumentException.class, () ->this.gestao.removerCadeia(1));
    }
}
