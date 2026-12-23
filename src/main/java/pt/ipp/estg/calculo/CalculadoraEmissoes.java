package pt.ipp.estg.calculo;

import pt.ipp.estg.datamapping.*;
import pt.ipp.estg.interfaces.ICalcularEmissoes;

public class CalculadoraEmissoes implements ICalcularEmissoes {
    private CalculoTransporte calcTransporte;
    private CalculoHub calcHub;
    private RelatorioGlobal resultado;

    /**
     * Construtor da classe CalculadoraEmissoes.
     */
    public CalculadoraEmissoes()
    {
        this.calcTransporte = new CalculoTransporte(Gestao.getInstance());
        this.calcHub = new CalculoHub();
        resultado = new RelatorioGlobal();
    }

    /**
     * Calcula as emissões de uma cadeia de transporte.
     * @param cadeia Cadeia de transporte a ser avaliada.
     * @return Relatório global das emissões calculadas.
     */
    @Override
    public RelatorioGlobal calcularCadeia(CadeiaTransporte cadeia) {
        if (cadeia == null) {
            throw new IllegalArgumentException("A cadeia de transporte fornecida é nula.");
        }
        if (cadeia.getElementos().isEmpty()) {
            return resultado;
        } else {
            for (ElementoTransporte elemento : cadeia.getElementos()) {
                if (elemento instanceof OperacaoTransporte) {
                    OperacaoTransporte operacao = (OperacaoTransporte) elemento;
                    ItemResultado itemResultado = this.calcTransporte.calcular(operacao);
                    resultado.adicionarItem(itemResultado);
                } else if (elemento instanceof OperacaoHub) {
                    ItemResultado itemResultado = this.calcHub.calcular(elemento);
                    resultado.adicionarItem(itemResultado);
                }
            }
        }
        return resultado;
    }
}
