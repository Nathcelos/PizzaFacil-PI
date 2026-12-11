
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Pagamento;
import br.com.nathalia.projpizzaria2.service.PagamentoService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos pagamentos dos pedidos.
 *
 * Encaminha as solicitações para a camada Service.
 */
public class PagamentoController {

    private final PagamentoService service;

    /**
     * Construtor que recebe o serviço de pagamentos.
     *
     * @param service serviço responsável pelos pagamentos
     */
    public PagamentoController(PagamentoService service) {
        this.service = service;
    }

    /**
     * Cadastra um novo pagamento.
     *
     * @param pagamento objeto contendo os dados do pagamento
     * @return true se o cadastro for realizado
     */
    public boolean cadastrarPagamento(Pagamento pagamento) {
        return service.cadastrarPagamento(pagamento);
    }

    /**
     * Lista todos os pagamentos cadastrados.
     *
     * @return lista de pagamentos
     */
    public List<Pagamento> listarPagamento() {
        return service.listarPagamento();
    }

    /**
     * Altera um pagamento existente.
     *
     * @param pagamento objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    public boolean alterarPagamento(Pagamento pagamento) {
        return service.alterarPagamento(pagamento);
    }

    /**
     * Exclui um pagamento pelo identificador.
     *
     * @param id identificador do pagamento
     * @return true se a exclusão for realizada
     */
    public boolean excluirPagamento(int id) {
        return service.excluirPagamento(id);
    }

    /**
     * Confirma os pagamentos relacionados a um pedido.
     *
     * @param idPedido identificador do pedido
     * @return true se algum pagamento for confirmado
     */
    public boolean confirmarPagamento(int idPedido) {
        return service.confirmarPagamento(idPedido);
    }

    /**
     * Retorna o total dos pagamentos confirmados.
     *
     * @return valor total recebido
     */
    public double totalRecebidoHoje() {
        return service.totalRecebidoHoje();
    }

    /**
     * Retorna a quantidade de pagamentos confirmados.
     *
     * @return quantidade de pagamentos pagos
     */
    public int contarPagos() {
        return service.contarPagos();
    }

    /**
     * Retorna a quantidade de pagamentos pendentes.
     *
     * @return quantidade de pagamentos pendentes
     */
    public int contarPendentes() {
        return service.contarPendentes();
    }

    /**
     * Retorna o total das vendas realizadas em uma data específica.
     *
     * @param dataHoje data da consulta no formato yyyy-MM-dd
     * @return valor total das vendas pagas na data informada
     */
    public double vendasDoDia(String dataHoje) {
        return service.vendasDoDia(dataHoje);
    }

    /**
     * Retorna o total das vendas realizadas em um período.
     *
     * @param inicio data inicial no formato yyyy-MM-dd
     * @param fim data final no formato yyyy-MM-dd
     * @return valor total das vendas pagas no período
     */
    public double vendasPorPeriodo(String inicio, String fim) {
        return service.vendasPorPeriodo(inicio, fim);
    }
}
