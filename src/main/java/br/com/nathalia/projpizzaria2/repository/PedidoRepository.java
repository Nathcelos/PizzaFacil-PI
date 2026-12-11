
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Pedido;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de armazenamento e consulta dos pedidos.
 *
 * Define os métodos necessários para cadastrar,
 * listar, atualizar, excluir e consultar pedidos,
 * sem depender de uma implementação específica.
 */
public interface PedidoRepository {

    /**
     * Cadastra um novo pedido.
     *
     * @param pedido objeto contendo os dados do pedido
     * @return identificador gerado para o pedido
     */
    int cadastrarPedido(Pedido pedido);

    /**
     * Retorna todos os pedidos cadastrados.
     *
     * @return lista de pedidos
     */
    List<Pedido> listarTodos();

    /**
     * Busca um pedido pelo identificador.
     *
     * @param id identificador do pedido
     * @return pedido encontrado ou null
     */
    Pedido buscarPorId(int id);

    /**
     * Atualiza os dados principais de um pedido.
     *
     * @param pedido objeto contendo os novos dados
     * @return true caso o pedido seja atualizado
     */
    boolean atualizarPedido(Pedido pedido);

    /**
     * Remove um pedido pelo identificador.
     *
     * @param id identificador do pedido
     * @return true caso o pedido seja removido
     */
    boolean excluirPedido(int id);

    /**
     * Filtra pedidos utilizando parte do identificador.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de pedidos encontrados
     */
    List<Pedido> filtrar(String filtro);

    /**
     * Conta os pedidos realizados em uma data.
     *
     * @param data data utilizada na consulta
     * @return quantidade de pedidos encontrados
     */
    int contarPedidosPorData(String data);

    /**
     * Conta os pedidos cadastrados com determinado status.
     *
     * @param status status utilizado na consulta
     * @return quantidade de pedidos encontrados
     */
    int contarPorStatus(String status);

    /**
     * Atualiza o status de um pedido.
     *
     * @param id identificador do pedido
     * @param status novo status
     * @return true caso o pedido seja atualizado
     */
    boolean atualizarStatus(int id, String status);

    /**
     * Retorna o próximo identificador disponível.
     *
     * @return próximo identificador
     */
    int buscarProximoIdPedido();

    /**
     * Retorna os pedidos de uma determinada data.
     *
     * @param data data utilizada na consulta
     * @return lista de pedidos encontrados
     */
    List<Pedido> listarPorData(String data);

    /**
     * Retorna os pedidos mais recentes.
     *
     * @param limite quantidade máxima de pedidos
     * @return lista de pedidos recentes
     */
    List<Pedido> listarPedidosRecentes(int limite);

    /**
     * Retorna os pedidos que possuem determinado status
     * e foram cadastrados dentro de um período.
     *
     * @param status status utilizado na consulta
     * @param inicio data inicial
     * @param fim data final
     * @return lista de pedidos encontrados
     */
    List<Pedido> listarPorStatusEPeriodo(
            String status, String inicio, String fim);

    /**
     * Conta os pedidos concluídos dentro de um período.
     *
     * @param inicio data inicial
     * @param fim data final
     * @param status status considerado concluído
     * @return quantidade de pedidos encontrados
     */
    int contarPorStatusEPeriodo(
            String inicio, String fim, String status);
}
