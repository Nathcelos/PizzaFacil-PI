
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Pagamento;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de pagamentos.
 *
 * Utiliza uma lista para armazenar temporariamente
 * os pagamentos cadastrados no sistema.
 */
public class PagamentoRepositoryMemoria
        implements PagamentoRepository {

    /**
     * Lista responsável por armazenar os pagamentos.
     */
    private final List<Pagamento> pagamentos = new ArrayList<>();

    /**
     * Identificador utilizado para gerar IDs automaticamente.
     */
    private int proximoId = 1;

    /**
     * Cadastra um novo pagamento.
     *
     * @param pagamento objeto contendo os dados do pagamento
     * @return true se o cadastro for realizado
     */
    @Override
    public boolean cadastrarPagamento(Pagamento pagamento) {
        if (pagamento == null) {
            return false;
        }

        Pagamento novo = copiarPagamento(pagamento);
        novo.setId(proximoId++);

        pagamentos.add(novo);
        pagamento.setId(novo.getId());

        return true;
    }

    /**
     * Retorna todos os pagamentos cadastrados.
     *
     * @return lista contendo cópias dos pagamentos
     */
    @Override
    public List<Pagamento> listarPagamento() {
        List<Pagamento> lista = new ArrayList<>();

        for (Pagamento pagamento : pagamentos) {
            lista.add(copiarPagamento(pagamento));
        }

        return lista;
    }

    /**
     * Busca o pagamento associado a um pedido.
     *
     * @param idPedido identificador do pedido
     * @return cópia do pagamento encontrado ou null
     */
    @Override
    public Pagamento buscarPorPedido(int idPedido) {
        for (Pagamento pagamento : pagamentos) {
            if (pagamento.getIdPedido() == idPedido) {
                return copiarPagamento(pagamento);
            }
        }

        return null;
    }

    /**
     * Altera os dados de um pagamento existente.
     *
     * @param pagamento objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    @Override
    public boolean alterarPagamento(Pagamento pagamento) {
        if (pagamento == null) {
            return false;
        }

        for (int i = 0; i < pagamentos.size(); i++) {
            if (pagamentos.get(i).getId() == pagamento.getId()) {
                pagamentos.set(i, copiarPagamento(pagamento));
                return true;
            }
        }

        return false;
    }

    /**
     * Exclui um pagamento pelo seu identificador.
     *
     * @param id identificador do pagamento
     * @return true se a exclusão for realizada
     */
    @Override
    public boolean excluirPagamento(int id) {
        for (int i = 0; i < pagamentos.size(); i++) {
            if (pagamentos.get(i).getId() == id) {
                pagamentos.remove(i);
                return true;
            }
        }

        return false;
    }

    /**
     * Exclui o pagamento associado a um pedido.
     *
     * @param idPedido identificador do pedido
     * @return true se algum pagamento for excluído
     */
    @Override
    public boolean excluirPorPedido(int idPedido) {
        boolean excluido = false;

        for (int i = pagamentos.size() - 1; i >= 0; i--) {
            if (pagamentos.get(i).getIdPedido() == idPedido) {
                pagamentos.remove(i);
                excluido = true;
            }
        }

        return excluido;
    }

    /**
     * Confirma os pagamentos relacionados a um pedido,
     * alterando seus status para "Pago".
     *
     * @param idPedido identificador do pedido
     * @return true se algum pagamento for confirmado
     */
    @Override
    public boolean confirmarPagamento(int idPedido) {
        boolean confirmado = false;

        for (Pagamento pagamento : pagamentos) {
            if (pagamento.getIdPedido() == idPedido) {
                pagamento.setStatus("Pago");
                confirmado = true;
            }
        }

        return confirmado;
    }

    /**
     * Conta a quantidade de pagamentos com status "Pago".
     *
     * @return quantidade de pagamentos pagos
     */
    @Override
    public int contarPagos() {
        int quantidade = 0;

        for (Pagamento pagamento : pagamentos) {
            if ("Pago".equalsIgnoreCase(pagamento.getStatus())) {
                quantidade++;
            }
        }

        return quantidade;
    }

    /**
     * Conta a quantidade de pagamentos com status "Pendente".
     *
     * @return quantidade de pagamentos pendentes
     */
    @Override
    public int contarPendentes() {
        int quantidade = 0;

        for (Pagamento pagamento : pagamentos) {
            if ("Pendente".equalsIgnoreCase(pagamento.getStatus())) {
                quantidade++;
            }
        }

        return quantidade;
    }

    /**
     * Cria uma cópia de um pagamento.
     *
     * @param original pagamento que será copiado
     * @return cópia do pagamento
     */
    private Pagamento copiarPagamento(Pagamento original) {
        Pagamento copia = new Pagamento();

        copia.setId(original.getId());
        copia.setIdPedido(original.getIdPedido());
        copia.setValor(original.getValor());
        copia.setMetodo(original.getMetodo());
        copia.setStatus(original.getStatus());

        return copia;
    }
}
