package pt.ipp.estg.reports;

import pt.ipp.estg.calculo.ItemResultado;
import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.datamapping.ElementoTransporte;
import pt.ipp.estg.datamapping.OperacaoHub;
import pt.ipp.estg.datamapping.OperacaoTransporte;
import pt.ipp.estg.enums.TipoTCE;
import pt.ipp.estg.interfaces.IGeradorRelatorio;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RelatorioPorTipo implements IGeradorRelatorio {
    private TipoTCE tipoTCE;

    public RelatorioPorTipo(TipoTCE tipoTCE) {
        if (tipoTCE == null) {
            throw new IllegalArgumentException("tipoTCE não pode ser null. Use OPERACAO_TRANSPORTE ou OPERACAO_HUB.");
        }
        this.tipoTCE = tipoTCE;
    }

    private void adicionarLinhaResumo(TabelaRelatorio tabela, String wtwLabel, String wtwVal, String intensidadeLabel, String intensidadeVal, String atividadeLabel, String atividadeVal) {
        tabela.addLinha(
                wtwLabel, wtwVal,
                intensidadeLabel, intensidadeVal,
                atividadeLabel, atividadeVal,
                ""
        );
    }

    /**
     * Processa uma secção (OT ou OH): adiciona header, linhas de detalhe e resumo.
     */
    private void processarSecao(TabelaRelatorio tabela, List<ItemResultado> items, String tituloSecao) {
        double wtwTotal = 0;
        double atividadeTotal = 0;

        tabela.addLinha(tituloSecao, "", "", "", "", "", "");

        for (ItemResultado it : items) {
            ElementoTransporte et = it.getElementoTransporte();

            wtwTotal += it.getEmissoesTotalWTW();
            atividadeTotal += it.getAtividade();

            String id = String.valueOf(et.getId());
            String emissoesWTW = String.format("%.2f", it.getEmissoesTotalWTW());
            String emissoesWTT = String.format("%.2f", it.getEmissoesWTT());
            String emissoesTTW = String.format("%.2f", it.getEmissoesTTW());
            String intensidade = String.format("%.4f", it.getIntensidade());
            String atividade = String.format("%.4f", it.getAtividade());
            String metodo = it.getMetodoUsado().toString();

            tabela.addLinha(id, emissoesWTW, emissoesTTW, emissoesWTT, intensidade, atividade, metodo);
        }

        double intensidadeMedia = (atividadeTotal > 0) ? wtwTotal / atividadeTotal : 0;

        tabela.addLinha("---", "---", "---", "---", "---", "---", "---");

        adicionarLinhaResumo(tabela,
                "Total WTW (tCO2e):", String.format("%.2f", wtwTotal),
                "Intensidade Média (tCO2e/tkm):", String.format("%.4f", intensidadeMedia),
                "Atividade Total (tkm/ton):", String.format("%.4f", atividadeTotal)
        );

        tabela.addLinha("---", "---", "---", "---", "---", "---", "---");
    }


    private void validarRelatorio(RelatorioGlobal relatorio) {
        if (relatorio == null) {
            throw new IllegalArgumentException("O relatório não pode ser nulo.");
        }
        if (relatorio.getResultadosDetalhados() == null) {
            throw new IllegalArgumentException("O relatório não contém dados válidos (lista nula).");
        }
    }

    private List<String> criarCabecalhos() {
        List<String> cabecalhos = new ArrayList<>();
        cabecalhos.add("Elemento ID");
        cabecalhos.add("Emissões Totais WTW (tCO2e)");
        cabecalhos.add("Emissão TTW (tCO2e)");
        cabecalhos.add("Emissões WTT (tCO2e)");
        cabecalhos.add("Intensidade (kgCO2e/tkm)");
        cabecalhos.add("Atividade (tkm/ton)");
        cabecalhos.add("Método de Cálculo");
        return cabecalhos;
    }

    /**
     * Filtra os itens por classe de ElementoTransporte (OperacaoTransporte ou OperacaoHub).
     */
    private <T extends ElementoTransporte> List<ItemResultado> filtrarPorTipo(List<ItemResultado> itens, Class<T> tipoClasse) {
        if (itens == null) return new ArrayList<>();
        return itens.stream()
                .filter(it -> tipoClasse.isInstance(it.getElementoTransporte()))
                .collect(Collectors.toList());
    }

    /**
     * Gera o relatório para OH ou OT, dependendo do requesitado
     * @param relatorio dados da cadeia de transporte
     * @return TabelaRelatorio
     */
    @Override
    public TabelaRelatorio gerar(RelatorioGlobal relatorio) {
        validarRelatorio(relatorio);

        List<ItemResultado> itens = relatorio.getListaItens();
        TabelaRelatorio tabela = new TabelaRelatorio(criarCabecalhos());

        if (tipoTCE == TipoTCE.OPERACAO_TRANSPORTE) {
            List<ItemResultado> ot = filtrarPorTipo(itens, OperacaoTransporte.class);
            processarSecao(tabela, ot, ">>> DETALHES DE OPERAÇÃO TRANSPORTE (OT) <<<");
        } else if (tipoTCE == TipoTCE.OPERACAO_HUB) {
            List<ItemResultado> oh = filtrarPorTipo(itens, OperacaoHub.class);
            processarSecao(tabela, oh, ">>> DETALHES DE OPERAÇÃO HUB (OH) <<<");
        }

        return tabela;
    }
}
