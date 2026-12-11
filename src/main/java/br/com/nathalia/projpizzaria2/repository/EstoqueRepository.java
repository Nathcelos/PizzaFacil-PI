
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Estoque;
import java.util.List;

/**
 * Interface responsável por definir
 * as operações de armazenamento dos itens do estoque.
 *
 * Define os métodos necessários para cadastro,
 * listagem, atualização, remoção, busca,
 * filtros e consultas de estoque.
 */
public interface EstoqueRepository {

    /**
     * Realiza o cadastro de um novo item no estoque.
     *
     * @param estoque objeto contendo os dados do item
     */
    void cadastrar(Estoque estoque);

    /**
     * Retorna todos os itens cadastrados no estoque.
     *
     * @return lista contendo os itens do estoque
     */
    List<Estoque> listarTodos();

    /**
     * Atualiza todos os dados de um item do estoque.
     *
     * @param estoque objeto contendo os novos dados
     */
    void atualizar(Estoque estoque);

    /**
     * Atualiza somente a quantidade, validade
     * e observação de um item.
     *
     * @param estoque objeto contendo os dados atualizados
     */
    void atualizarParcial(Estoque estoque);

    /**
     * Remove um item do estoque pelo identificador.
     *
     * @param id identificador do item
     */
    void excluir(int id);

    /**
     * Busca um item do estoque pelo identificador.
     *
     * @param id identificador do item
     * @return item encontrado ou null
     */
    Estoque buscarPorId(int id);

    /**
     * Filtra os itens do estoque utilizando parte do ID.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista contendo os itens encontrados
     */
    List<Estoque> filtrar(String filtro);

    /**
     * Retorna a quantidade total de itens cadastrados.
     *
     * @return total de itens do estoque
     */
    int contar();

    /**
     * Conta os itens que possuem quantidade
     * menor ou igual a cinco.
     *
     * @return total de itens com estoque baixo
     */
    int contarEstoqueBaixo();

    /**
     * Conta os itens que vencem nos próximos sete dias.
     *
     * @return total de itens próximos do vencimento
     */
    int contarItensVencendo();

    /**
     * Lista os produtos com quantidade
     * menor ou igual a cinco.
     *
     * @return lista contendo os produtos com estoque baixo
     */
    List<Estoque> listarProdutosBaixoEstoque();
}
