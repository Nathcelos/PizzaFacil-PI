
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.ItemIngrediente;
import java.util.List;

/**
 * Interface responsável por definir
 * as operações de armazenamento dos itens ingredientes.
 *
 * Define os métodos necessários para cadastro,
 * listagem, atualização, remoção e busca
 * dos vínculos entre cardápio e estoque.
 */
public interface ItemIngredienteRepository {

    /**
     * Realiza o cadastro de um vínculo
     * entre um item do cardápio e um ingrediente.
     *
     * @param itemIngrediente objeto contendo os dados do vínculo
     */
    void cadastrar(ItemIngrediente itemIngrediente);

    /**
     * Retorna todos os vínculos cadastrados.
     *
     * @return lista contendo os itens ingredientes
     */
    List<ItemIngrediente> listarTodos();

    /**
     * Atualiza os dados de um vínculo existente.
     *
     * @param itemIngrediente objeto contendo os novos dados
     */
    void atualizar(ItemIngrediente itemIngrediente);

    /**
     * Remove um vínculo pelo identificador.
     *
     * @param id identificador do item ingrediente
     */
    void excluir(int id);

    /**
     * Busca um vínculo pelo identificador.
     *
     * @param id identificador do item ingrediente
     * @return item ingrediente encontrado ou null
     */
    ItemIngrediente buscarPorId(int id);
}
