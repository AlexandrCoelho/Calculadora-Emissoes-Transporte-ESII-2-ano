package pt.ipp.estg.reports;

import java.util.ArrayList;
import java.util.List;

import pt.ipp.estg.calculo.ItemResultado;
import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.datamapping.ElementoTransporte;
import pt.ipp.estg.datamapping.OperacaoHub;
import pt.ipp.estg.datamapping.OperacaoTransporte;
import pt.ipp.estg.datamapping.Veiculo;
import pt.ipp.estg.interfaces.IGeradorRelatorio;

public class RelatorioPorCaracteristica implements IGeradorRelatorio {

    private static final String TIPO_HUB = "HUB";
    private static final String TIPO_TRANSPORTE = "TRANSPORTE";
    private static final String TIPO_OUTRO = "OUTRO";
    private static final String VALOR_NA = "N/A";
    private static final String VALOR_TRACO = "-";

    private FiltroDTO filtro;

    /**
     * Construtor padrão sem filtro.
     */
    public RelatorioPorCaracteristica() {
        this.filtro = null;
    }

    /**
     * Construtor com filtro específico.
     * @param filtro filtro a aplicar no relatório
     */
    public RelatorioPorCaracteristica(FiltroDTO filtro) {
        this.filtro = filtro;
    }

    /**
     * Gera o relatório tabular baseado no relatório global fornecido.
     * @param relatorio dados da cadeia de transporte com resultados detalhados
     * @return tabela formatada com os dados filtrados e organizados
     */
    @Override
    public TabelaRelatorio gerar(RelatorioGlobal relatorio) {
        validarEntradas(relatorio);

        List<String> cabecalhos = List.of(
                "Operação / ID", "Tipo", "Emissões TTW", "Emissões WTT",
                "Total WTW", "Carga (t)", "Distância (km)", "Método"
        );

        TabelaRelatorio tabela = new TabelaRelatorio(cabecalhos);

        for (ItemResultado item : relatorio.getResultadosDetalhados()) {
            if (cumpreFiltro(item)) {
                List<String> linha = construirLinha(item);
                tabela.addLinha(String.valueOf(linha));
            }
        }

        return tabela;
    }

    /**
     * Valida as entradas do método gerar.
     * @param relatorio relatório a ser validado
     */
    private void validarEntradas(RelatorioGlobal relatorio) {
        if (relatorio == null) {
            throw new IllegalArgumentException("O relatório não pode ser nulo.");
        }
        if (relatorio.getResultadosDetalhados() == null) {
            throw new IllegalArgumentException("O relatório não contém dados válidos.");
        }
    }

    /**
     * Constrói a linha da tabela para um único item.
     * Reduz a complexidade do método gerar.
     */
    private List<String> construirLinha(ItemResultado item) {
        List<String> linha = new ArrayList<>();
        ElementoTransporte el = item.getElementoTransporte();

        linha.add(el != null ? el.getDescricao() : VALOR_NA);
        linha.add(obterTipoOperacao(el));

        linha.add(formatarNumero(item.getEmissoesTTW()));
        linha.add(formatarNumero(item.getEmissoesWTT()));
        linha.add(formatarNumero(item.getEmissoesTotalWTW()));

        linha.add(formatarNumero(extrairCarga(el)));
        linha.add(formatarNumero(extrairDistancia(el)));

        linha.add(item.getMetodoUsado() != null ? item.getMetodoUsado().toString() : VALOR_TRACO);

        return linha;
    }

    /**
     * Determina o tipo de operação baseada na instância da classe.
     */
    private String obterTipoOperacao(ElementoTransporte el) {
        if (el instanceof OperacaoHub) {
            return TIPO_HUB;
        }
        if (el instanceof OperacaoTransporte) {
            return TIPO_TRANSPORTE;
        }
        return TIPO_OUTRO;
    }

    /**
     * Valida se o item cumpre todas as regras do filtro.
     * Complexidade reduzida delegando para sub-métodos.
     */
    private boolean cumpreFiltro(ItemResultado item) {
        if (this.filtro == null) return true;

        ElementoTransporte el = item.getElementoTransporte();
        if (el == null) return false;

        if (!validarModo(el)) return false;
        if (!validarIntervalo(filtro.distanciaMin(), filtro.distanciaMax(), extrairDistancia(el))) return false;
        if (!validarIntervalo(filtro.cargaMin(), filtro.cargaMax(), extrairCarga(el))) return false;
        if (!validarIntervalo(filtro.emissaoMin(), filtro.emissaoMax(), item.getEmissoesTotalWTW())) return false;

        return true;
    }

    /**
     * Validação genérica para intervalos (Min/Max).
     * Evita repetição de IFs e reduz Complexidade Ciclomática.
     */
    private boolean validarIntervalo(Double min, Double max, double valor) {
        if (min != null && valor < min) return false;
        if (max != null && valor > max) return false;
        return true;
    }

    /**
     * Validação específica do Modo de Transporte.
     */
    private boolean validarModo(ElementoTransporte el) {
        if (filtro.modo() == null) return true;

        if (el instanceof OperacaoHub) return false;

        if (el instanceof OperacaoTransporte) {
            OperacaoTransporte op = (OperacaoTransporte) el;
            Veiculo v = op.getVeiculo();
        }
        return true;
    }

    private double extrairCarga(ElementoTransporte el) {
        if (el instanceof OperacaoTransporte) {
            return ((OperacaoTransporte) el).getCargaTonelada();
        } else if (el instanceof OperacaoHub) {
            return ((OperacaoHub) el).getCargaTonelada();
        }
        return 0.0;
    }

    private double extrairDistancia(ElementoTransporte el) {
        if (el instanceof OperacaoTransporte) {
            return ((OperacaoTransporte) el).getDistanciaKm();
        }
        return 0.0;
    }

    private String formatarNumero(double valor) {
        return String.format("%.2f", valor);
    }

    public FiltroDTO getFiltro() { return filtro; }
    public void setFiltro(FiltroDTO filtro) { this.filtro = filtro; }
}