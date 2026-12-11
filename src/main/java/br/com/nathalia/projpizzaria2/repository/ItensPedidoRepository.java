
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.ItensPedido;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de armazenamento dos itens dos pedidos.
 *
 * Define os métodos necessários para cadastrar,
 * listar, atualizar e remover itens dos pedidos,
 * sem depender de uma implementação específica.
 */
public interface ItensPedidoRepository {

    /**
     * Cadastra um novo item em um pedido.
     *
     * @param item objeto contendo os dados do item
     */
    void cadastrarItemPedido(ItensPedido item);

    /**
     * Retorna todos os itens dos pedidos cadastrados.
     *
     * @return lista contendo os itens dos pedidos
     */
    List<ItensPedido> listarItensPedido();

    /**
     * Busca um item utilizando seu identificador.
     *
     * @param id identificador do item
     * @return item encontrado ou null caso não exista
     */
    ItensPedido buscarPorId(int id);

    /**
     * Atualiza os dados de um item cadastrado.
     *
     * @param item objeto contendo os novos dados
     * @return true caso o item seja atualizado
     */
    boolean alterarItensPedido(ItensPedido item);

    /**
     * Remove um item utilizando seu identificador.
     *
     * @param id identificador do item que será removido
     * @return true caso o item seja removido
     */
    boolean excluirItensPedido(int id);

    /**
     * Remove todos os itens relacionados
     * a um determinado pedido.
     *
     * @param idPedido identificador do pedido
     * @return true caso a operação seja realizada
     */
    boolean removerItensPedido(int idPedido);

    /**
     * Substitui todos os itens de um pedido
     * pela lista informada.
     *
     * @param idPedido identificador do pedido
     * @param lista lista contendo os novos itens
     */
    void salvarItensPedido(int idPedido, List<ItensPedido> lista);
}
