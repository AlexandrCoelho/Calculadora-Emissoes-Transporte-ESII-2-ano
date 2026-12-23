package pt.ipp.estg.reports;

import java.util.ArrayList;
import java.util.List;

public class TabelaRelatorio {

    private final List<String> cabecalhos;
    private final List<List<String>> linhas;

    /**
     * Cria uma nova tabela de relatório com os cabeçalhos especificados.
     *
     * @param cabecalhos lista de nomes das colunas na ordem correta.
     *                   Nunca deve ser {@code null}.
     */
    public TabelaRelatorio(List<String> cabecalhos) {
        this.cabecalhos = new ArrayList<>(cabecalhos);
        this.linhas = new ArrayList<>();
    }

    /**
     * Adiciona uma linha à tabela.
     *
     * @param valores Valores da linha em formato String
     */
    public void addLinha(String... valores) {
        linhas.add(List.of(valores));
    }

    /**
     * Obtém a lista de cabeçalhos da tabela.
     *
     * @return lista imutável contendo os nomes das colunas
     */
    public List<String> getCabecalhos() {
        return cabecalhos;
    }

    /**
     * Obtém todas as linhas armazenadas na tabela.
     *
     * @return lista de linhas, onde cada linha é uma lista de Strings
     */
    public List<List<String>> getLinhas() {
        return linhas;
    }


}
