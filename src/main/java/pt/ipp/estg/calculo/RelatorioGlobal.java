package pt.ipp.estg.calculo;

import pt.ipp.estg.datamapping.OperacaoTransporte;

import java.util.ArrayList;
import java.util.List;

public class RelatorioGlobal {
    private double emissoesTotaisWTW;
    private double distanciaTotal;
    private double intensidadeMedia;
    private List<ItemResultado> listaItens;

    /**
     * Construtor da classe.
     * Inicializa a lista e os contadores a zero.
     */
    public RelatorioGlobal() {
        this.emissoesTotaisWTW = 0.0;
        this.distanciaTotal = 0.0;
        this.intensidadeMedia = 0.0;
        this.listaItens = new ArrayList<>();
    }

    /**
     * Retorna Lista Itens
     * @return Lista Itens
     */
    public List<ItemResultado> getListaItens() {
        return listaItens;
    }

    /**
     * Adiciona um ItemResultado ao relatório e atualiza os totais globais.
     * @param item O item de resultado calculado a adicionar.
     */
    public void adicionarItem(ItemResultado item) {
        if (item == null) {
            throw new IllegalArgumentException("O item de resultado não pode ser nulo.");
        }

        this.emissoesTotaisWTW += item.getEmissoesTotalWTW();

        if (item.getElementoTransporte()  instanceof OperacaoTransporte) {
            this.distanciaTotal += item.getAtividade();
        }

        if (this.distanciaTotal > 0) {
            this.intensidadeMedia = this.emissoesTotaisWTW / this.distanciaTotal;
        }

        this.listaItens.add(item);
    }

    /**
     * Retorna o total de emissões WTW acumulado.
     * @return valor das emissões totais.
     */
    public double getEmissoesTotais() {
        return this.emissoesTotaisWTW;
    }

    /**
     * Retorna a lista detalhada de resultados.
     * @return Lista de ItemResultado.
     */
    public List<ItemResultado> getResultadosDetalhados() {

        return this.listaItens;
    }

    /**
     * Retorna a distância total (atividade) acumulada.
     * @return valor da distância total.
     */
    public double getDistanciaTotal() {
        return distanciaTotal;
    }

    /**
     * Retorna a intensidade média de emissões.
     * @return valor da intensidade média.
     */
    public double getIntensidadeMedia() {
        return intensidadeMedia;
    }
}