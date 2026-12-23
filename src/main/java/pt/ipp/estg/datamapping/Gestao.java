package pt.ipp.estg.datamapping;

import pt.ipp.estg.enums.TipoCombustivel;

import java.util.*;

@SuppressWarnings("PMD.GodClass")
public class Gestao {
    private static Gestao instance;
    private final List<Empresa> empresas;
    private final List<CadeiaTransporte> cadeia;
    private final Map<TipoCombustivel, FatorEnergetico> fatoresEnergeticos = new HashMap<>();

    /**
     * Cria uma nova Gestao.
     */
    private Gestao() {
        this.empresas = new ArrayList<>();
        this.cadeia = new ArrayList<>();
    }


    /**
     * Retorna a instância singleton de Gestao.
     *
     * @return instância única de Gestao
     */
    public static synchronized Gestao getInstance() {
        if (instance == null) {
            instance = new Gestao();
        }
        return instance;
    }

    /**
     * Adiciona uma cadeia
     *
     * @param descricao indice da cadeia
     * @param nome nome  da cadeia
     * @throws IllegalArgumentException se alguma verificação falhar
     */
    public void adicionarCadeia(String nome , String descricao ) throws IllegalArgumentException {
        validarNaoVazio("nome",nome);
        validarComprimentoMaximo("nome",nome,50);
        validarNaoVazio("descrição",descricao);
        validarComprimentoMaximo("descrição",descricao,500);

        CadeiaTransporte novaCadeia = new CadeiaTransporte();
        this.cadeia.add(novaCadeia);
    }

    /**
     * Remove uma cadeiaf existente da lista.
     *
     * @param idCadeia instância de Empresa a remover
     * @return true se a cadeia foi removida com sucesso, false caso contrário
     * @throws IllegalArgumentException se a empresa fornecida for nula
     */
    public boolean removerCadeia(int idCadeia) throws IllegalArgumentException {
        validarPositivo("idCadeia",idCadeia);
        if (!contemCadeia(idCadeia)) {
            throw new IllegalArgumentException("Não existe uma empresa com este id.");
        }

        Iterator<CadeiaTransporte> it = this.cadeia.iterator();
        while (it.hasNext()) {
            CadeiaTransporte c = it.next();
            if (c.getId() == idCadeia) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica se uma cadeia existe.
     *
     * @param idCadeia indice da cadeia
     */
    private boolean contemCadeia(int idCadeia) {
        return getCadeiaById(idCadeia) != null;
    }


    /**
     * Procura uma cadeia através de um id.
     *
     * @param idCadeia indice da cadeia
     */
    public CadeiaTransporte getCadeiaById(int idCadeia) {
        for (CadeiaTransporte cadeia : this.cadeia) {
            if (cadeia.getId() == idCadeia) {
                return cadeia;
            }
        }
        return null;
    }

    /**
     * Obtém uma cópia da lista de cadeias de transporte.
     * @return nova lista contendo as cadeias de transporte registadas
     */
    public List<CadeiaTransporte> getCadeias() {
        return new ArrayList<>(this.cadeia);
    }


    /**
     * Adiciona uma nova empresa com o nome fornecido.
     *
     * @param nome o nome da nova empresa
     * @throws IllegalArgumentException se o nome for inválido (nulo, vazio,
     *                                  demasiado longo ou já existente)
     */
    public void adicionarEmpresa(String nome) throws IllegalArgumentException {
        validarNome(nome);

        Empresa novaEmpresa = new Empresa(nome);
        this.empresas.add(novaEmpresa);

    }


    /**
     * Remove uma empresa existente da lista.
     *
     * @param idEmpresa id de Empresa a remover
     * @return true se a empresa foi removida com sucesso, false caso contrário
     * @throws IllegalArgumentException se a empresa fornecida for nula
     */
    public boolean removerEmpresa(int idEmpresa) throws IllegalArgumentException {
        validarPositivo("idEmpresa",idEmpresa);
        if (!contemEmpresa(idEmpresa)) {
            throw new IllegalArgumentException("Não existe uma empresa com este id.");
        }

        Iterator<Empresa> it = this.empresas.iterator();
        while (it.hasNext()) {
            Empresa emp = it.next();
            if (emp.getId() == idEmpresa) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Obtém uma cópia da lista de empresas.
     *
     * @return nova lista contendo as empresas registadas
     */
    public List<Empresa> getEmpresas() {
        return new ArrayList<>(this.empresas);
    }


    /**
     * Procura e devolve a empresa com o id indicado.
     *
     * @param idEmpresa id da empresa a procurar
     * @return a Empresa com o id correspondente, ou null se não for encontrada
     */
    public Empresa getEmpresaById(int idEmpresa) {
        for (Empresa empresa : this.empresas) {
            if (empresa.getId() == idEmpresa) {
                return empresa;
            }
        }
        return null;
    }

    /**
     * Procura uma empresa através do nome.
     *
     * @param nome nome da empresa
     * @return Empresa encontrada ou null se não existir
     */
    public Empresa getEmpresaByNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) return null;

        for (Empresa empresa : empresas) {
            if (empresa.getNome().equalsIgnoreCase(nome.trim())) {
                return empresa;
            }
        }
        return null;
    }

    /**
     * Verifica se existe uma empresa com o id fornecido.
     *
     * @param idEmpresa id da empresa a verificar
     * @return true se existir uma empresa com esse id, false caso contrário
     */
    public boolean contemEmpresa(int idEmpresa) {
        return getEmpresaById(idEmpresa) != null;
    }

    /**
     * Limpa A lista cadeia
     */
    public void limparCadeia() {
        this.cadeia.clear();
    }

    /**
     * Limpa A lista Empresas
     */
    public void limparEmpresas() {
        this.empresas.clear();
    }

    /**
     * Adiciona um fator energético associado a um determinado tipo de combustível.
     *
     * @param tipoCombustivel Tipo de combustível ao qual o fator energético está associado
     * @param ttw  Valor de emissões TTW (Tank-to-Wheel)
     * @param wtt Valor de emissões WTT (Well-to-Tank)
     */
    public void adicionarFatorEnergetico(TipoCombustivel tipoCombustivel, double ttw, double wtt) {

        if (tipoCombustivel == null) {
            throw new IllegalArgumentException("Tipo de combustível inválido");
        }

        if (ttw < 0 || wtt <= 0) {
            throw new IllegalArgumentException("Valores TTW/WTT inválidos");
        }

        fatoresEnergeticos.put(tipoCombustivel, new FatorEnergetico(tipoCombustivel, ttw, wtt));
    }

    /**
     * Obtém o fator energético associado ao tipo de combustível especificado.
     *
     * @param tipo Tipo de combustível a consultar
     * @return O fator energético correspondente ao tipo fornecido,
     */
    private FatorEnergetico getFatorEnergetico(TipoCombustivel tipo) {
        return fatoresEnergeticos.get(tipo);
    }

    /**
     * Obtém o valor TTW correspondente ao combustível especificado.
     *
     * @param tipo Tipo de combustível a consultar
     * @return valor TTW do combustível
     */
    public double getValorTTW(TipoCombustivel tipo) {
        FatorEnergetico f = getFatorEnergetico(tipo);

        if (f == null) {
            throw new IllegalArgumentException("Fator energético não encontrado para: " + tipo);
        }

        return f.getTtw();
    }

    /**
     * Obtém o valor WTT correspondente ao combustível especificado.
     *
     * @param tipo Tipo de combustível a consultar
     * @return valor WTT do combustível
     */
    public double getValorWTT(TipoCombustivel tipo) {
        FatorEnergetico f = getFatorEnergetico(tipo);

        if (f == null) {
            throw new IllegalArgumentException("Fator energético não encontrado para: " + tipo);
        }

        return f.getWtt();
    }

    /**
     * Remove todos os fatores energéticos registados no sistema.
     */
    public void limparFatorEnergetico() {
        fatoresEnergeticos.clear();
    }

    /**
     * Valida o nome de uma empresa.
     *
     * @param nome nome a validar
     * @throws IllegalArgumentException se qualquer uma das regras de adicionarEmpresa for violada
     */
    private void validarNome(String nome) throws IllegalArgumentException {
        validarNaoVazio("nome",nome);
        validarComprimentoMaximo("nome",nome,50);


        for (Empresa emp : this.empresas) {
            if (emp.getNome().equalsIgnoreCase(nome)) {
                throw new IllegalArgumentException("Já existe uma empresa com este nome.");
            }
        }
    }

    /**
     * Valida que uma string não seja nula nem vazia (após trim).
     *
     * @param nome  nome do campo (ex.: "nome da empresa", "matrícula", "descrição")
     * @param valor valor a verificar
     * @throws IllegalArgumentException se for nulo ou vazio (após trim)
     */
    private static void validarNaoVazio(String nome, String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("O campo '" + nome + "' não pode ser nulo ou vazio");
        }
    }

    /**
     * Valida que uma string não ultrapasse um comprimento máximo.
     *
     * @param nome  nome do campo
     * @param valor valor a verificar
     * @param max   comprimento máximo permitido (número de caracteres)
     * @throws IllegalArgumentException se exceder o comprimento máximo
     */
    private static void validarComprimentoMaximo(String nome, String valor, int max) {
        if (valor != null && valor.length() > max) {
            throw new IllegalArgumentException(
                    "O campo '" + nome + "' excede o comprimento máximo de " + max + " caracteres");
        }
    }

    /**
     * Valida que um int seja positivo.
     *
     * @param nome  nome do campo
     * @param valor valor a verificar
     * @throws IllegalArgumentException se exceder o comprimento máximo
     */
    private void validarPositivo(String nome,int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException(nome + " deve ser positivo");
        }
    }

    /**
     * Representação textual da instância de Gestão.
     *
     * @return string com informação resumida da gestão
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Gestao{empresas=[");

        for (int i = 0; i < empresas.size(); i++) {
            sb.append(empresas.get(i).toString());
            if (i < empresas.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]}");

        sb.append("Gestao{empresas=[");

        for (int i = 0; i < cadeia.size(); i++) {
            sb.append(cadeia.get(i).toString());
            if (i < cadeia.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]}");


        return sb.toString();
    }
}