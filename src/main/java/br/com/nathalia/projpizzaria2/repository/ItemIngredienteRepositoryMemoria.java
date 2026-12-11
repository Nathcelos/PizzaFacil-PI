
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.ItemIngrediente;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório
 * de itens ingredientes.
 *
 * Utiliza uma lista para armazenar os vínculos
 * entre cardápio e estoque durante a execução
 * do sistema, sem necessidade de banco de dados.
 */
public class ItemIngredienteRepositoryMemoria
        implements ItemIngredienteRepository {

    /**
     * Lista responsável por armazenar
     * os vínculos entre produtos e ingredientes.
     */
    private final List<ItemIngrediente> itensIngredientes =
            new ArrayList<>();

    /**
     * Contador utilizado para gerar
     * automaticamente os identificadores.
     */
    private int proximoId = 1;

    /**
     * Realiza o cadastro de um vínculo.
     *
     * @param itemIngrediente objeto contendo os dados do vínculo
     */
    @Override
    public void cadastrar(ItemIngrediente itemIngrediente) {

        itemIngrediente.setId(proximoId++);

        itensIngredientes.add(copiarItem(itemIngrediente));
    }

    /**
     * Retorna todos os vínculos cadastrados.
     *
     * @return cópia da lista de itens ingredientes
     */
    @Override
    public List<ItemIngrediente> listarTodos() {

        List<ItemIngrediente> copia = new ArrayList<>();

        for (ItemIngrediente item : itensIngredientes) {
            copia.add(copiarItem(item));
        }

        return copia;
    }

    /**
     * Atualiza os dados de um vínculo existente.
     *
     * @param itemIngrediente objeto contendo os novos dados
     */
    @Override
    public void atualizar(ItemIngrediente itemIngrediente) {

        for (int i = 0; i < itensIngredientes.size(); i++) {

            if (itensIngredientes.get(i).getId()
                    == itemIngrediente.getId()) {

                itensIngredientes.set(i, copiarItem(itemIngrediente));
                return;
            }
        }
    }

    /**
     * Remove um vínculo pelo identificador.
     *
     * @param id identificador do item ingrediente
     */
    @Override
    public void excluir(int id) {

        itensIngredientes.removeIf(
                item -> item.getId() == id
        );
    }

    /**
     * Busca um vínculo pelo identificador.
     *
     * @param id identificador do item ingrediente
     * @return item ingrediente encontrado ou null
     */
    @Override
    public ItemIngrediente buscarPorId(int id) {

        for (ItemIngrediente item : itensIngredientes) {

            if (item.getId() == id) {
                return copiarItem(item);
            }
        }

        return null;
    }

    /**
     * Cria uma cópia independente de um item ingrediente.
     *
     * @param item item ingrediente que será copiado
     * @return novo objeto contendo os mesmos dados
     */
    private ItemIngrediente copiarItem(ItemIngrediente item) {

        ItemIngrediente copia = new ItemIngrediente();

        copia.setId(item.getId());
        copia.setIdCardapio(item.getIdCardapio());
        copia.setIdEstoque(item.getIdEstoque());
        copia.setQtdNecessaria(item.getQtdNecessaria());
        copia.setMedida(item.getMedida());

        return copia;
    }
}
