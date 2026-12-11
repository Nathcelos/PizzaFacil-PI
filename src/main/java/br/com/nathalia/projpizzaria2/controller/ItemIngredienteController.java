
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.ItemIngrediente;
import br.com.nathalia.projpizzaria2.service.ItemIngredienteService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos itens ingredientes.
 *
 * Encaminha as solicitações recebidas para a camada
 * Service, sem implementar regras de negócio.
 */
public class ItemIngredienteController {

    /**
     * Serviço responsável pelas operações
     * e regras de negócio dos itens ingredientes.
     */
    private final ItemIngredienteService itemIngredienteService;

    /**
     * Construtor responsável por receber
     * o serviço de itens ingredientes.
     *
     * @param itemIngredienteService serviço de itens ingredientes
     */
    public ItemIngredienteController(
            ItemIngredienteService itemIngredienteService) {

        if (itemIngredienteService == null) {
            throw new IllegalArgumentException(
                    "O serviço de itens ingredientes não pode ser nulo."
            );
        }

        this.itemIngredienteService = itemIngredienteService;
    }

    /**
     * Solicita o cadastro de um item ingrediente.
     *
     * @param itemIngrediente vínculo que será cadastrado
     */
    public void cadastrarItemIngrediente(
            ItemIngrediente itemIngrediente) {

        itemIngredienteService.cadastrarItemIngrediente(
                itemIngrediente
        );
    }

    /**
     * Solicita a listagem dos itens ingredientes.
     *
     * @return lista de vínculos cadastrados
     */
    public List<ItemIngrediente> listarItemIngrediente() {

        return itemIngredienteService.listarItemIngrediente();
    }

    /**
     * Solicita a atualização de um item ingrediente.
     *
     * @param itemIngrediente vínculo com os dados atualizados
     */
    public void alterarItemIngrediente(
            ItemIngrediente itemIngrediente) {

        itemIngredienteService.alterarItemIngrediente(
                itemIngrediente
        );
    }

    /**
     * Solicita a exclusão de um item ingrediente.
     *
     * @param id identificador do vínculo
     */
    public void excluirItemIngrediente(int id) {

        itemIngredienteService.excluirItemIngrediente(id);
    }

    /**
     * Solicita a busca de um item ingrediente pelo ID.
     *
     * @param id identificador do vínculo
     * @return item ingrediente encontrado ou null
     */
    public ItemIngrediente buscarPorId(int id) {

        return itemIngredienteService.buscarPorId(id);
    }
}
