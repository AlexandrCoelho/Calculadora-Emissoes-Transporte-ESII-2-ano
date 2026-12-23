package pt.ipp.estg.interfaces;

public interface IDataImporter {

    /**
     * Executa a importação de dados a partir de um recurso
     *
     * @param resourceName nome do ficheiro dentro de resources
     * @throws Exception se ocorrer erro na importação
     */
    void importar(String resourceName) throws Exception;
}
