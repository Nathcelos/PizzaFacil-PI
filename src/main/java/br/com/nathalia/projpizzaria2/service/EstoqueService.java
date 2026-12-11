
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Estoque;
import br.com.nathalia.projpizzaria2.repository.EstoqueRepository;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos itens do estoque.
 *
 * Realiza validações dos dados e coordena
 * as operações disponibilizadas pelo repositório.
 */
public class EstoqueService {

    /**
     * Repositório responsável pelo armazenamento
     * dos itens do estoque.
     */
    private final EstoqueRepository estoqueRepository;

    /**
     * Construtor responsável por receber
     * o repositório de estoque.
     *
     * @param estoqueRepository repositório de estoque
     */
    public EstoqueService(EstoqueRepository estoqueRepository) {

        if (estoqueRepository == null) {
            throw new IllegalArgumentException(
                    "O repositório de estoque não pode ser nulo."
            );
        }

        this.estoqueRepository = estoqueRepository;
    }

    /**
     * Realiza o cadastro de um item no estoque.
     *
     * Valida os dados antes de encaminhar
     * o cadastro ao repositório.
     *
     * @param estoque objeto contendo os dados do item
     */
    public void cadastrarEstoque(Estoque estoque) {

        validarEstoque(estoque);

        estoqueRepository.cadastrar(estoque);
    }

    /**
     * Retorna todos os itens cadastrados no estoque.
     *
     * @return lista contendo os itens do estoque
     */
    public List<Estoque> listarEstoque() {

        return estoqueRepository.listarTodos();
    }

    /**
     * Atualiza todos os dados de um item do estoque.
     *
     * Verifica se o item existe antes de realizar
     * a atualização.
     *
     * @param estoque objeto contendo os novos dados
     */
    public void atualizarEstoque(Estoque estoque) {

        validarEstoque(estoque);

        validarId(estoque.getId());

        verificarExistencia(estoque.getId());

        estoqueRepository.atualizar(estoque);
    }

    /**
     * Atualiza somente a quantidade, validade
     * e observação de um item do estoque.
     *
     * Os demais dados são preservados.
     *
     * @param estoque objeto contendo os dados atualizados
     */
    public void atualizarEstoque2(Estoque estoque) {

        if (estoque == null) {
            throw new IllegalArgumentException(
                    "O item do estoque não pode ser nulo."
            );
        }

        validarId(estoque.getId());

        verificarExistencia(estoque.getId());

        validarQuantidade(estoque.getQuantidade());

        validarValidade(estoque.getValidade());

        estoqueRepository.atualizarParcial(estoque);
    }

    /**
     * Remove um item do estoque pelo id.
     *
     * Verifica se o item existe antes de removê-lo.
     *
     * @param id identificador do item
     */
    public void excluirEstoque(int id) {

        validarId(id);

        verificarExistencia(id);

        estoqueRepository.excluir(id);
    }

    /**
     * Busca um item do estoque pelo id.
     *
     * @param id identificador do item
     * @return item encontrado ou null
     */
    public Estoque buscarEstoquePorId(int id) {

        validarId(id);

        return estoqueRepository.buscarPorId(id);
    }

    /**
     * Filtra os itens do estoque utilizando parte do ID.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista contendo os itens encontrados
     */
    public List<Estoque> filtrar(String filtro) {

        if (filtro == null || filtro.trim().isEmpty()) {
            return listarEstoque();
        }

        return estoqueRepository.filtrar(filtro.trim());
    }

    /**
     * Retorna a quantidade total de itens cadastrados.
     *
     * @return total de itens do estoque
     */
    public int contarEstoque() {

        return estoqueRepository.contar();
    }

    /**
     * Retorna a quantidade de itens com estoque baixo.
     *
     * Considera itens com quantidade menor ou igual a cinco.
     *
     * @return total de itens com estoque baixo
     */
    public int contarEstoqueBaixo() {

        return estoqueRepository.contarEstoqueBaixo();
    }

    /**
     * Retorna a quantidade de itens próximos do vencimento.
     *
     * Considera os itens com validade entre a data atual
     * e os próximos sete dias.
     *
     * @return total de itens próximos do vencimento
     */
    public int contarItensVencendo() {

        return estoqueRepository.contarItensVencendo();
    }

    /**
     * Retorna a lista de produtos com estoque baixo.
     *
     * Considera itens com quantidade menor ou igual a cinco.
     *
     * @return lista de produtos com estoque baixo
     */
    public List<Estoque> listarProdutosBaixoEstoque() {

        return estoqueRepository.listarProdutosBaixoEstoque();
    }

    /**
     * Valida os dados obrigatórios de um item do estoque.
     *
     * @param estoque item que será validado
     */
    private void validarEstoque(Estoque estoque) {

        if (estoque == null) {
            throw new IllegalArgumentException(
                    "O item do estoque não pode ser nulo."
            );
        }

        if (estoque.getNome() == null
                || estoque.getNome().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O nome do item é obrigatório."
            );
        }

        validarQuantidade(estoque.getQuantidade());

        validarValidade(estoque.getValidade());

        if (estoque.getFornecedor() == null
                || estoque.getFornecedor().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O fornecedor é obrigatório."
            );
        }

        if (estoque.getCategoria() == null
                || estoque.getCategoria().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "A categoria do item é obrigatória."
            );
        }

        estoque.setNome(estoque.getNome().trim());
        estoque.setFornecedor(estoque.getFornecedor().trim());
        estoque.setCategoria(estoque.getCategoria().trim());

        if (estoque.getObservacao() != null) {
            estoque.setObservacao(estoque.getObservacao().trim());
        }
    }

    /**
     * Valida a quantidade informada para o item.
     *
     * @param quantidade quantidade que será validada
     */
    private void validarQuantidade(int quantidade) {

        if (quantidade < 0) {
            throw new IllegalArgumentException(
                    "A quantidade não pode ser negativa."
            );
        }
    }

    /**
     * Valida a data de validade do item.
     *
     * Utiliza o formato AAAA-MM-DD.
     *
     * @param validade data de validade que será validada
     */
    private void validarValidade(String validade) {

        if (validade == null || validade.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A validade do item é obrigatória."
            );
        }

        try {

            LocalDate.parse(validade.trim());

        } catch (DateTimeParseException erro) {

            throw new IllegalArgumentException(
                    "A validade deve estar no formato AAAA-MM-DD."
            );
        }
    }

    /**
     * Valida o id do item.
     *
     * @param id identificador que será validado
     */
    private void validarId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do item deve ser válido."
            );
        }
    }

    /**
     * Verifica se um item está cadastrado no estoque.
     *
     * @param id identificador do item
     */
    private void verificarExistencia(int id) {

        if (estoqueRepository.buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "Item não encontrado no estoque."
            );
        }
    }
}
