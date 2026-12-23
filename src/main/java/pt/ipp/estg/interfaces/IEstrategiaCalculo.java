package pt.ipp.estg.interfaces;

import pt.ipp.estg.calculo.ItemResultado;
import pt.ipp.estg.datamapping.ElementoTransporte;

/**
 * Define o contrato para cálculo das emissões de um elemento de transporte,
 * permitindo diferentes estratégias de cálculo (TO, HO).
 */
public interface IEstrategiaCalculo {

    /**
     * Calcula as emissões associadas ao elemento fornecido.
     *
     * @param elemento elemento logístico a ser avaliado
     * @return resultado do cálculo de emissões
     */
    ItemResultado calcular(ElementoTransporte elemento);
}
