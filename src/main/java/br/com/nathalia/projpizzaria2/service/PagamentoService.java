
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Pagamento;
import br.com.nathalia.projpizzaria2.model.Pedido;
import br.com.nathalia.projpizzaria2.repository.PagamentoRepository;
import br.com.nathalia.projpizzaria2.repository.PedidoRepository;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos pagamentos dos pedidos.
 *
 * Realiza validações dos dados e encaminha
 * as operações para o repositório.
 */
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final PedidoRepository pedidoRepository;

    /**
     * Construtor que recebe as dependências necessárias.
     *
     * @param pagamentoRepository repositório de pagamentos
     * @param pedidoRepository repositório de pedidos
     */
    public PagamentoService(
            PagamentoRepository pagamentoRepository,
            PedidoRepository pedidoRepository) {

        this.pagamentoRepository = pagamentoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    /**
     * Cadastra um novo pagamento.
     *
     * @param pagamento objeto contendo os dados do pagamento
     * @return true se o cadastro for realizado
     */
    public boolean cadastrarPagamento(Pagamento pagamento) {

        validarPagamento(pagamento);

        return pagamentoRepository.cadastrarPagamento(pagamento);
    }

    /**
     * Retorna todos os pagamentos cadastrados.
     *
     * @return lista de pagamentos
     */
    public List<Pagamento> listarPagamento() {

        return pagamentoRepository.listarPagamento();
    }

    /**
     * Altera os dados de um pagamento existente.
     *
     * @param pagamento objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    public boolean alterarPagamento(Pagamento pagamento) {

        if (pagamento == null || pagamento.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Pagamento inválido."
            );
        }

        validarPagamento(pagamento);

        return pagamentoRepository.alterarPagamento(pagamento);
    }

    /**
     * Exclui um pagamento pelo seu identificador.
     *
     * @param id identificador do pagamento
     * @return true se a exclusão for realizada
     */
    public boolean excluirPagamento(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Identificador do pagamento inválido."
            );
        }

        return pagamentoRepository.excluirPagamento(id);
    }

    /**
     * Confirma os pagamentos relacionados a um pedido,
     * alterando seus status para "Pago".
     *
     * @param idPedido identificador do pedido
     * @return true se algum pagamento for confirmado
     */
    public boolean confirmarPagamento(int idPedido) {

        if (idPedido <= 0) {
            throw new IllegalArgumentException(
                    "Identificador do pedido inválido."
            );
        }

        if (pedidoRepository.buscarPorId(idPedido) == null) {
            throw new IllegalArgumentException(
                    "O pedido informado não foi encontrado."
            );
        }

        return pagamentoRepository.confirmarPagamento(idPedido);
    }
    
    /**
    * Retorna o total dos pagamentos confirmados
    * relacionados aos pedidos realizados na data atual.
    *
    * @return valor total recebido hoje
    */
    public double totalRecebidoHoje() {
        return vendasDoDia(LocalDate.now().toString());
    }


    /**
     * Retorna a quantidade de pagamentos confirmados.
     *
     * @return quantidade de pagamentos pagos
     */
    public int contarPagos() {

        return pagamentoRepository.contarPagos();
    }

    /**
     * Retorna a quantidade de pagamentos pendentes.
     *
     * @return quantidade de pagamentos pendentes
     */
    public int contarPendentes() {

        return pagamentoRepository.contarPendentes();
    }

    /**
     * Calcula o total das vendas realizadas em uma data.
     *
     * Considera somente pagamentos com status "Pago"
     * relacionados a pedidos da data informada.
     *
     * @param dataHoje data utilizada na consulta (yyyy-MM-dd)
     * @return valor total das vendas na data
     */
    public double vendasDoDia(String dataHoje) {

        LocalDate dataConsulta = converterData(dataHoje);

        double total = 0;

        List<Pagamento> pagamentos =
                pagamentoRepository.listarPagamento();

        for (Pagamento pagamento : pagamentos) {

            if ("Pago".equalsIgnoreCase(pagamento.getStatus())) {

                Pedido pedido = pedidoRepository.buscarPorId(
                        pagamento.getIdPedido()
                );

                if (pedido != null && pedido.getData() != null) {

                    LocalDate dataPedido =
                            converterDataPedido(pedido);

                    if (dataPedido.equals(dataConsulta)) {
                        total += pagamento.getValor();
                    }
                }
            }
        }

        return total;
    }

    /**
     * Calcula o total das vendas realizadas dentro de um período.
     *
     * Considera somente pagamentos com status "Pago"
     * relacionados a pedidos do período informado.
     *
     * @param inicio data inicial (yyyy-MM-dd)
     * @param fim data final (yyyy-MM-dd)
     * @return valor total das vendas no período
     */
    public double vendasPorPeriodo(String inicio, String fim) {

        LocalDate dataInicio = converterData(inicio);
        LocalDate dataFim = converterData(fim);

        if (dataInicio.isAfter(dataFim)) {
            throw new IllegalArgumentException(
                    "A data inicial não pode ser posterior à data final."
            );
        }

        double total = 0;

        List<Pagamento> pagamentos =
                pagamentoRepository.listarPagamento();

        for (Pagamento pagamento : pagamentos) {

            if ("Pago".equalsIgnoreCase(pagamento.getStatus())) {

                Pedido pedido = pedidoRepository.buscarPorId(
                        pagamento.getIdPedido()
                );

                if (pedido != null && pedido.getData() != null) {

                    LocalDate dataPedido =
                            converterDataPedido(pedido);

                    if (!dataPedido.isBefore(dataInicio)
                            && !dataPedido.isAfter(dataFim)) {

                        total += pagamento.getValor();
                    }
                }
            }
        }

        return total;
    }

    /**
     * Converte uma data informada para LocalDate.
     *
     * @param data data no formato yyyy-MM-dd
     * @return data convertida
     */
    private LocalDate converterData(String data) {

        if (data == null || data.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Informe uma data válida."
            );
        }

        try {
            return LocalDate.parse(data);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Data inválida. Utilize o formato yyyy-MM-dd."
            );
        }
    }

    /**
     * Obtém e converte a data armazenada em um pedido.
     *
     * @param pedido pedido utilizado na consulta
     * @return data do pedido convertida
     */
    private LocalDate converterDataPedido(Pedido pedido) {

        try {
            return LocalDate.parse(pedido.getData());
        } catch (DateTimeParseException e) {
            throw new IllegalStateException(
                    "O pedido " + pedido.getId()
                    + " possui uma data inválida."
            );
        }
    }

    /**
     * Valida os dados de um pagamento.
     *
     * @param pagamento objeto que será validado
     */
    private void validarPagamento(Pagamento pagamento) {

        if (pagamento == null) {
            throw new IllegalArgumentException(
                    "O pagamento não pode ser nulo."
            );
        }

        if (pagamento.getIdPedido() <= 0) {
            throw new IllegalArgumentException(
                    "Informe um pedido válido."
            );
        }

        if (pedidoRepository.buscarPorId(
                pagamento.getIdPedido()) == null) {

            throw new IllegalArgumentException(
                    "O pedido informado não foi encontrado."
            );
        }

        if (pagamento.getValor() <= 0
                || Double.isNaN(pagamento.getValor())
                || Double.isInfinite(pagamento.getValor())) {

            throw new IllegalArgumentException(
                    "O valor do pagamento deve ser maior que zero."
            );
        }

        if (pagamento.getMetodo() == null
                || pagamento.getMetodo().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o método de pagamento."
            );
        }

        if (pagamento.getStatus() == null
                || pagamento.getStatus().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o status do pagamento."
            );
        }
    }
}
