package pt.ipp.estg.interfaces;

import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.datamapping.CadeiaTransporte;

/**
 * Interface para calcular emissões.
 */
public interface ICalcularEmissoes {
    /**
     * Calcula as emissões de uma cadeia de transporte.
     * 
     * @param cadeia Cadeia de transporte a ser avaliada.
     * @return Relatório global das emissões calculadas.
     */
    RelatorioGlobal calcularCadeia(CadeiaTransporte cadeia);
}
