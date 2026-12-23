package pt.ipp.estg.reports;

import pt.ipp.estg.calculo.ItemResultado;
import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.reports.TabelaRelatorio;
import pt.ipp.estg.interfaces.IGeradorRelatorio;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementação de um gerador de relatórios que organiza os dados por TCE.
 * Adaptado para usar a estrutura imutável de TabelaRelatorio.
 */
public class RelatorioPorTCE implements IGeradorRelatorio {

    @Override
    public TabelaRelatorio gerar(RelatorioGlobal relatorio) {
        if (relatorio == null) {
            throw new IllegalArgumentException("O relatório não pode ser nulo.");
        }

        List<ItemResultado> itens = relatorio.getResultadosDetalhados();
        if (itens == null) {
            throw new IllegalArgumentException("O relatório não contém dados válidos (lista nula).");
        }

        List<String> cabecalhos = new ArrayList<>();
        cabecalhos.add("Emissões TTW (gCO2eq)");
        cabecalhos.add("Emissões WTT (gCO2eq)");
        cabecalhos.add("Total WTW (gCO2eq)");
        cabecalhos.add("Intensidade (gCO2eq/t.km)");
        cabecalhos.add("Atividade (t.km)");
        cabecalhos.add("Método de Cálculo");

        TabelaRelatorio tabela = new TabelaRelatorio(cabecalhos);

        for (ItemResultado item : itens) {
            String ttw = String.format("%.2f\n", item.getEmissoesTTW());
            String wtt = String.format("%.2f\n", item.getEmissoesWTT());
            String total = String.format("%.2f\n", item.getEmissoesTotalWTW());
            String intensidade = String.format("%.4f\n", item.getIntensidade());
            String atividade = String.format("%.2f\n", item.getAtividade());
            String metodo = (item.getMetodoUsado() != null) ? item.getMetodoUsado().toString() : "N/A";


            tabela.addLinha(ttw, wtt, total, intensidade, atividade, metodo);
        }

        return tabela;
    }
}