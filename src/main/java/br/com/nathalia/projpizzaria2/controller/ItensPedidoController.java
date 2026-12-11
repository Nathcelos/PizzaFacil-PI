
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.ItensPedido;
import br.com.nathalia.projpizzaria2.service.ItensPedidoService;
import java.util.List;

/**
 * Controller responsável por receber e encaminhar
 * as operações relacionadas aos itens dos pedidos.
 *
 * Atua como intermediário entre a camada externa
 * do sistema e as regras de negócio do Service.
 */
public class ItensPedidoController {

    /**
     * Serviço responsável pelas regras de negócio
     * dos itens dos pedidos.
     */
    private final ItensPedidoService service;

    /**
     * Construtor responsável por receber o serviço.
     *
     * @param service serviço de itens dos pedidos
     */
    public ItensPedidoController(ItensPedidoService service) {
        if (service == null) {
            throw new IllegalArgumentException(
                    "O serviço não pode ser nulo.");
        }

        this.service = service;
    }

    /**
     * Cadastra um novo item em um pedido.
     *
     * @param item objeto contendo os dados do item
     */
    public void cadastrarItemPedido(ItensPedido item) {
        service.cadastrarItemPedido(item);
    }

    /**
     * Retorna todos os itens dos pedidos cadastrados.
     *
     * @return lista contendo os itens dos pedidos
     */
    public List<ItensPedido> listarItensPedido() {
        return service.listarItensPedido();
    }

    /**
     * Busca um item utilizando seu identificador.
     *
     * @param id identificador do item
     * @return item encontrado ou null caso não exista
     */
    public ItensPedido buscarPorId(int id) {
        return service.buscarPorId(id);
    }

    /**
     * Atualiza os dados de um item cadastrado.
     *
     * @param item objeto contendo os novos dados
     */
    public void alterarItensPedido(ItensPedido item) {
        service.alterarItensPedido(item);
    }

    /**
     * Remove um item utilizando seu identificador.
     *
     * @param id identificador do item
     */
    public void excluirItensPedido(int id) {
        service.excluirItensPedido(id);
    }

    /**
     * Remove todos os itens relacionados
     * a um determinado pedido.
     *
     * @param idPedido identificador do pedido
     */
    public void removerItensPedido(int idPedido) {
        service.removerItensPedido(idPedido);
    }

    /**
     * Salva novamente todos os itens de um pedido.
     *
     * @param idPedido identificador do pedido
     * @param lista lista contendo os novos itens
     */
    public void salvarItensPedido(int idPedido, List<ItensPedido> lista) {
        service.salvarItensPedido(idPedido, lista);
    }
}
