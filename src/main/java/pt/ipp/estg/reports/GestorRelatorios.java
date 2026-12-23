package pt.ipp.estg.reports;

import pt.ipp.estg.calculo.RelatorioGlobal;
import pt.ipp.estg.enums.TipoTCE;
import pt.ipp.estg.interfaces.IExporterRelatorio;
import pt.ipp.estg.interfaces.IGeradorRelatorio;


public class GestorRelatorios {

    private final String tipoRelatorio;
    private final RelatorioGlobal dados;
    private final String caminhoSaida;
    private final TipoTCE tipoTCE;   // Pode ser null
    private final FiltroDTO filtro;  // Pode ser null

    /**
     * CONSTRUTOR
     * Serve APENAS para receber e guardar os dados. Não faz cálculos aqui.
     *
     * @param tipo       Nome do relatório ("RelatorioResumoGlobal", etc.)
     * @param dados      Dados calculados
     * @param caminho    Onde guardar o ficheiro
     * @param tipoTCE    (Opcional) Apenas para RelatorioPorTipo, senão null
     * @param filtro     (Opcional) Apenas para RelatorioPorCaracteristica, senão null
     */
    public GestorRelatorios(String tipo, RelatorioGlobal dados, String caminho, TipoTCE tipoTCE, FiltroDTO filtro) {
        this.tipoRelatorio = tipo;
        this.dados = dados;
        this.caminhoSaida = caminho;
        this.tipoTCE = tipoTCE;
        this.filtro = filtro;
    }

    /**
     * Métod o que processa a lógica e gera o ficheiro.
     */
    public void executar() throws Exception {
        IGeradorRelatorio gerador = null;

        switch (this.tipoRelatorio) {
            case "RelatorioResumoGlobal":
                gerador = new RelatorioResumoGlobal();
                break;

            case "RelatorioPorTCE":
                gerador = new RelatorioPorTCE();
                break;

            case "RelatorioPorTipo":
                if (this.tipoTCE == null) {
                    throw new IllegalArgumentException("Erro: O tipoTCE é obrigatório para este relatório.");
                }
                gerador = new RelatorioPorTipo(this.tipoTCE);
                break;

            case "RelatorioPorCaracteristica":
                RelatorioPorCaracteristica geradorPorCarac = new RelatorioPorCaracteristica();
                if (this.filtro != null) {
                    geradorPorCarac.setFiltro(this.filtro);
                }
                gerador = geradorPorCarac;
                break;

            default:
                throw new IllegalArgumentException("Tipo de relatório desconhecido: " + this.tipoRelatorio);
        }


        TabelaRelatorio tabela = gerador.gerar(this.dados);

        IExporterRelatorio exporter = new ExportadorCSV();
        exporter.exporter(tabela, this.caminhoSaida);

    }
}