package pt.ipp.estg.datamapping.gestao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.datamapping.Gestao;
import pt.ipp.estg.enums.TipoCombustivel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FatorEnergetico {
    private Gestao gestao;

    @BeforeEach
    void setUp() {
        gestao = Gestao.getInstance();
        gestao.limparFatorEnergetico();
    }

    //ECP_AFE_01
    @Test
    void adicionarFatorEnergetico_tipoCombustivelNull_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> gestao.adicionarFatorEnergetico(null, 1, 1));
    }

    //BVA_AFE1
    @Test
    void adicionarFatorEnergetico_twwInvalid_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> gestao.adicionarFatorEnergetico(TipoCombustivel.GPL, -1, 1));
    }

    //BVA_AFE3/BVA_AFE4
    @Test
    void adicionarFatorEnergetico_wttInvalid_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> gestao.adicionarFatorEnergetico(TipoCombustivel.GPL, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> gestao.adicionarFatorEnergetico(TipoCombustivel.GPL, 1, -1));
    }

    //BVA_AFE2/BVA_AFE5
    @Test
    void adicionarFatorEnergetico_comTodosArgumentoValidos_Success() {
        gestao.adicionarFatorEnergetico(TipoCombustivel.GPL, 0, 1);

        assertEquals(0, gestao.getValorTTW(TipoCombustivel.GPL));
        assertEquals(1, gestao.getValorWTT(TipoCombustivel.GPL));
    }
}
