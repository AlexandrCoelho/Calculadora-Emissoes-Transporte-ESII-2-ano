package pt.ipp.estg.datamapping;

import java.util.Date;

/**
 * Classe abstrata que representa um elemento de transporte genérico no sistema.
 * Contém identificadores e metadados comuns a todos os tipos de transporte,
 * como a associação a uma empresa e data de criação.
 */
public abstract class ElementoTransporte {

    /**
     * Contador estático para gerar identificadores únicos sequenciais.
     */
    private static int count = 0;

    private int id;
    private int idEmpresa;
    private String descricao;
    private Date criadoEm;

    /**
     * Construtor para inicializar um novo elemento de transporte.
     * Atribui um ID único gerado automaticamente e a data de criação atual.
     *
     * @param idEmpresa identificador da empresa proprietária do elemento
     * @param descricao descrição textual do elemento de transporte
     */
    public ElementoTransporte(int idEmpresa, String descricao) {
        this.id = ++count;
        this.idEmpresa = idEmpresa;
        this.descricao = descricao;
        this.criadoEm = new Date();
    }

    /**
     * Obtém o identificador único do elemento.
     *
     * @return o ID do elemento
     */
    public int getId() {
        return id;
    }

    /**
     * Obtém o identificador da empresa associada.
     *
     * @return o ID da empresa
     */
    public int getIdEmpresa() {
        return idEmpresa;
    }

    /**
     * Obtém a descrição do elemento.
     *
     * @return a descrição
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Obtém a data em que o elemento foi criado no sistema.
     *
     * @return a data de criação
     */
    public Date getCriadoEm() {
        return criadoEm;
    }

    /**
     * Retorna uma representação textual do elemento de transporte.
     *
     * @return string contendo os valores dos atributos principais
     */
    @Override
    public String toString() {
        return "ElementoTransporte{" +
                "id=" + id +
                ", idEmpresa=" + idEmpresa +
                ", descricao='" + descricao + '\'' +
                ", criadoEm=" + criadoEm +
                '}';
    }
}