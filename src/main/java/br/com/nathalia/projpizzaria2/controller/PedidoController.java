
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Pedido;
import br.com.nathalia.projpizzaria2.service.PedidoService;
import java.util.List;

/**
 * Controller responsável por receber e encaminhar
 * as operações relacionadas aos pedidos.
 *
 * Atua como intermediário entre a camada externa
 * do sistema e as regras de negócio do Service.
 */
public class PedidoController {

    /**
     * Serviço responsável pelas regras de negócio dos pedidos.
     */
    private final PedidoService service;

    /**
     * Construtor responsável por receber o serviço.
     *
     * @param service serviço de pedidos
     */
    public PedidoController(PedidoService service) {
        if (service == null) {
            throw new IllegalArgumentException(
                    "O serviço não pode ser nulo.");
        }

        this.service = service;
    }

    /**
     * Cadastra um novo pedido.
     *
     * @param pedido objeto contendo os dados do pedido
     * @return identificador gerado para o pedido
     */
    public int cadastrarPedido(Pedido pedido) {
        return service.cadastrarPedido(pedido);
    }

    /**
     * Retorna todos os pedidos cadastrados.
     *
     * @return lista de pedidos
     */
    public List<Pedido> listarTodos() {
        return service.listarTodos();
    }

    /**
     * Busca um pedido pelo identificador.
     *
     * @param id identificador do pedido
     * @return pedido encontrado ou null
     */
    public Pedido buscarPorId(int id) {
        return service.buscarPorId(id);
    }

    /**
     * Atualiza os dados principais de um pedido.
     *
     * @param pedido objeto contendo os novos dados
     */
    public void atualizarPedido(Pedido pedido) {
        service.atualizarPedido(pedido);
    }

    /**
     * Exclui um pedido pelo identificador.
     *
     * @param id identificador do pedido
     */
    public void excluirPedido(int id) {
        service.excluirPedido(id);
    }

    /**
     * Filtra pedidos utilizando parte do identificador.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de pedidos encontrados
     */
    public List<Pedido> filtrar(String filtro) {
        return service.filtrar(filtro);
    }

    /**
     * Conta os pedidos cadastrados no dia atual.
     *
     * @return quantidade de pedidos do dia
     */
    public int contarPedidosDoDia() {
        return service.contarPedidosDoDia();
    }

    /**
     * Conta os pedidos cadastrados em uma data informada.
     *
     * @param data data utilizada na consulta
     * @return quantidade de pedidos encontrados
     */
    public int contarPedidosHoje(String data) {
        return service.contarPedidosHoje(data);
    }

    /**
     * Conta os pedidos cadastrados com determinado status.
     *
     * @param status status utilizado na consulta
     * @return quantidade de pedidos encontrados
     */
    public int contarPorStatus(String status) {
        return service.contarPorStatus(status);
    }

    /**
     * Atualiza o status de um pedido.
     *
     * @param id identificador do pedido
     * @param status novo status
     */
    public void atualizarStatus(int id, String status) {
        service.atualizarStatus(id, status);
    }

    /**
     * Retorna o próximo identificador disponível.
     *
     * @return próximo identificador
     */
    public int buscarProximoIdPedido() {
        return service.buscarProximoIdPedido();
    }

    /**
     * Busca todas as informações de um pedido.
     *
     * @param idPedido identificador do pedido
     * @return pedido completo ou null
     */
    public Pedido buscarPedidoCompleto(int idPedido) {
        return service.buscarPedidoCompleto(idPedido);
    }

    /**
     * Busca os detalhes básicos de um pedido.
     *
     * @param idPedido identificador do pedido
     * @return pedido com seus detalhes ou null
     */
    public Pedido buscarDetalhesPedido(int idPedido) {
        return service.buscarDetalhesPedido(idPedido);
    }

    /**
     * Retorna os pedidos utilizados na tela do caixa.
     *
     * @return lista de pedidos do caixa
     */
    public List<Pedido> listarPedidosCaixa() {
        return service.listarPedidosCaixa();
    }

    /**
     * Filtra pedidos utilizados na tela do caixa.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de pedidos encontrados
     */
    public List<Pedido> filtrarPedidosCaixa(String filtro) {
        return service.filtrarPedidosCaixa(filtro);
    }

    /**
     * Retorna os pedidos exibidos na tela da cozinha.
     *
     * @return lista de pedidos da cozinha
     */
    public List<Pedido> listarPedidosCozinheiro() {
        return service.listarPedidosCozinheiro();
    }

    /**
     * Filtra pedidos exibidos na tela da cozinha.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de pedidos encontrados
     */
    public List<Pedido> filtrarPedidosCozinheiro(String filtro) {
        return service.filtrarPedidosCozinheiro(filtro);
    }

    /**
     * Conta pedidos por status na tela da cozinha.
     *
     * @param status status utilizado na consulta
     * @return quantidade de pedidos encontrados
     */
    public int contarPedidosPorStatus(String status) {
        return service.contarPedidosPorStatus(status);
    }

    /**
     * Atualiza o status do pedido.
     *
     * @param idPedido identificador do pedido
     * @param status novo status
     */
    public void atualizarStatusPedido(int idPedido, String status) {
        service.atualizarStatusPedido(idPedido, status);
    }

    /**
     * Retorna os pedidos exibidos na tela de entregas.
     *
     * @return lista de entregas
     */
    public List<Pedido> listarEntregas() {
        return service.listarEntregas();
    }

    /**
     * Filtra entregas utilizando parte do identificador.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de entregas encontradas
     */
    public List<Pedido> filtrarEntregas(String filtro) {
        return service.filtrarEntregas(filtro);
    }

    /**
     * Conta entregas conforme o status informado.
     *
     * @param status status utilizado na consulta
     * @return quantidade de entregas encontradas
     */
    public int contarEntregasPorStatus(String status) {
        return service.contarEntregasPorStatus(status);
    }

    /**
     * Retorna a quantidade total de pedidos cadastrados.
     *
     * @return total de pedidos
     */
    public int contarEntregasTotais() {
        return service.contarEntregasTotais();
    }

    /**
     * Retorna os cinco pedidos mais recentes.
     *
     * @return lista de pedidos recentes
     */
    public List<Pedido> listarPedidosRecentes() {
        return service.listarPedidosRecentes();
    }

    /**
     * Conta os pedidos com status Entregue em um período.
     *
     * @param inicio data inicial
     * @param fim data final
     * @return quantidade de pedidos concluídos
     */
    public int pedidosConcluidosPorPeriodo(
            String inicio, String fim) {
        return service.pedidosConcluidosPorPeriodo(inicio, fim);
    }
}

