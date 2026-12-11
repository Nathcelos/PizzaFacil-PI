
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Cliente;
import br.com.nathalia.projpizzaria2.service.ClienteService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos clientes.
 *
 * Encaminha as solicitações para a camada Service,
 * sem implementar diretamente regras de negócio.
 */
public class ClienteController {

    private final ClienteService service;

    /**
     * Construtor que recebe o serviço de clientes.
     *
     * @param service serviço responsável pelos clientes
     */
    public ClienteController(ClienteService service) {

        if (service == null) {
            throw new IllegalArgumentException(
                    "O serviço de clientes é obrigatório."
            );
        }

        this.service = service;
    }

    /**
     * Cadastra um novo cliente.
     *
     * @param cliente objeto contendo os dados do cliente
     */
    public void cadastrar(Cliente cliente) {

        service.cadastrarCliente(cliente);
    }

    /**
     * Lista todos os clientes cadastrados.
     *
     * @return lista de clientes
     */
    public List<Cliente> listar() {

        return service.listarClientes();
    }

    /**
     * Busca um cliente pelo seu identificador.
     *
     * @param id identificador do cliente
     * @return cliente encontrado ou null
     */
    public Cliente buscarPorId(int id) {

        return service.buscarClientePorId(id);
    }

    /**
     * Atualiza os dados de um cliente.
     *
     * @param cliente objeto contendo os novos dados
     */
    public void atualizar(Cliente cliente) {

        service.alterarCliente(cliente);
    }

    /**
     * Exclui um cliente pelo seu identificador.
     *
     * @param id identificador do cliente
     */
    public void excluir(int id) {

        service.excluirCliente(id);
    }

    /**
     * Filtra clientes pelo identificador.
     *
     * @param id texto utilizado como filtro
     * @return lista de clientes correspondentes
     */
    public List<Cliente> filtrar(String id) {

        return service.filtrarClientes(id);
    }

    /**
     * Retorna a quantidade total de clientes.
     *
     * @return quantidade de clientes cadastrados
     */
    public int contar() {

        return service.contarClientes();
    }

    /**
     * Retorna a quantidade de clientes cadastrados hoje.
     *
     * @return quantidade de clientes cadastrados na data atual
     */
    public int contarHoje() {

        return service.contarClientesHoje();
    }
}
