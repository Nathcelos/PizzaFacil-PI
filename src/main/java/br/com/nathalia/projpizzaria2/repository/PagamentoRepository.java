
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Pagamento;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de persistência dos pagamentos dos pedidos.
 *
 * Define os métodos necessários para cadastrar,
 * listar, alterar, excluir, confirmar pagamentos
 * e consultar informações dos pagamentos.
 */
public interface PagamentoRepository {

    /**
     * Cadastra um novo pagamento.
     *
     * @param pagamento objeto contendo os dados do pagamento
     * @return true se o cadastro for realizado
     */
    boolean cadastrarPagamento(Pagamento pagamento);

    /**
     * Retorna todos os pagamentos cadastrados.
     *
     * @return lista de pagamentos
     */
    List<Pagamento> listarPagamento();

    /**
     * Busca o pagamento associado a um pedido.
     *
     * @param idPedido identificador do pedido
     * @return pagamento encontrado ou null
     */
    Pagamento buscarPorPedido(int idPedido);

    /**
     * Altera os dados de um pagamento cadastrado.
     *
     * @param pagamento objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    boolean alterarPagamento(Pagamento pagamento);

    /**
     * Exclui um pagamento pelo seu identificador.
     *
     * @param id identificador do pagamento
     * @return true se a exclusão for realizada
     */
    boolean excluirPagamento(int id);

    /**
     * Exclui o pagamento associado a um pedido.
     *
     * @param idPedido identificador do pedido
     * @return true se algum pagamento for excluído
     */
    boolean excluirPorPedido(int idPedido);

    /**
     * Confirma os pagamentos relacionados a um pedido,
     * alterando seus status para "Pago".
     *
     * @param idPedido identificador do pedido
     * @return true se algum pagamento for confirmado
     */
    boolean confirmarPagamento(int idPedido);

    /**
     * Conta a quantidade de pagamentos com status "Pago".
     *
     * @return quantidade de pagamentos pagos
     */
    int contarPagos();

    /**
     * Conta a quantidade de pagamentos com status "Pendente".
     *
     * @return quantidade de pagamentos pendentes
     */
    int contarPendentes();
}
