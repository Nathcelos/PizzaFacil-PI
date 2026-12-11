
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Cliente;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de persistência dos clientes.
 *
 * Estabelece um contrato para as implementações
 * de armazenamento, permitindo utilizar diferentes
 * formas de persistência sem alterar a camada Service.
 */
public interface ClienteRepository {

    /**
     * Cadastra um novo cliente.
     *
     * @param cliente objeto contendo os dados do cliente
     */
    void cadastrar(Cliente cliente);

    /**
     * Retorna todos os clientes cadastrados.
     *
     * @return lista de clientes
     */
    List<Cliente> listarTodos();

    /**
     * Busca um cliente pelo seu identificador.
     *
     * @param id identificador do cliente
     * @return cliente encontrado ou null caso não exista
     */
    Cliente buscarPorId(int id);

    /**
     * Atualiza os dados de um cliente existente.
     *
     * @param cliente objeto contendo os novos dados
     */
    void atualizar(Cliente cliente);

    /**
     * Exclui um cliente pelo seu identificador.
     *
     * @param id identificador do cliente
     */
    void excluir(int id);

    /**
     * Retorna a quantidade total de clientes cadastrados.
     *
     * @return quantidade de clientes
     */
    int contar();

    /**
     * Retorna a quantidade de clientes cadastrados
     * na data atual.
     *
     * @return quantidade de clientes cadastrados hoje
     */
    int contarHoje();
}
