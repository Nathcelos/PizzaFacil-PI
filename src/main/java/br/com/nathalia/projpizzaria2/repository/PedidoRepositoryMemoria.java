
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.ItensPedido;
import br.com.nathalia.projpizzaria2.model.Pedido;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de pedidos.
 *
 * Utiliza uma lista para armazenar os pedidos durante
 * a execução do sistema, sem necessidade de banco de dados.
 */
public class PedidoRepositoryMemoria implements PedidoRepository {

    /**
     * Lista responsável por armazenar os pedidos.
     */
    private final List<Pedido> pedidos = new ArrayList<>();

    /**
     * Identificador utilizado para gerar IDs automaticamente.
     */
    private int proximoId = 1;

    /**
     * Cadastra um novo pedido.
     *
     * @param pedido objeto contendo os dados do pedido
     * @return identificador gerado para o pedido
     */
    @Override
    public int cadastrarPedido(Pedido pedido) {
        Pedido novoPedido = copiarPedido(pedido);
        novoPedido.setId(proximoId++);

        pedidos.add(novoPedido);

        return novoPedido.getId();
    }

    /**
     * Retorna todos os pedidos cadastrados.
     *
     * @return lista contendo cópias dos pedidos
     */
    @Override
    public List<Pedido> listarTodos() {
        List<Pedido> lista = new ArrayList<>();

        for (Pedido pedido : pedidos) {
            lista.add(copiarPedido(pedido));
        }

        return lista;
    }

    /**
     * Busca um pedido pelo identificador.
     *
     * @param id identificador do pedido
     * @return cópia do pedido encontrado ou null
     */
    @Override
    public Pedido buscarPorId(int id) {
        for (Pedido pedido : pedidos) {
            if (pedido.getId() == id) {
                return copiarPedido(pedido);
            }
        }

        return null;
    }

    /**
     * Atualiza os dados principais de um pedido.
     *
     * @param pedido objeto contendo os novos dados
     * @return true caso o pedido seja atualizado
     */
    @Override
    public boolean atualizarPedido(Pedido pedido) {
        for (int i = 0; i < pedidos.size(); i++) {
            if (pedidos.get(i).getId() == pedido.getId()) {
                Pedido atualizado = copiarPedido(pedido);
                atualizado.setId(pedido.getId());

                pedidos.set(i, atualizado);
                return true;
            }
        }

        return false;
    }

    /**
     * Remove um pedido pelo identificador.
     *
     * @param id identificador do pedido
     * @return true caso o pedido seja removido
     */
    @Override
    public boolean excluirPedido(int id) {
        return pedidos.removeIf(pedido -> pedido.getId() == id);
    }

    /**
     * Filtra pedidos utilizando parte do identificador.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de pedidos encontrados
     */
    @Override
    public List<Pedido> filtrar(String filtro) {
        List<Pedido> resultado = new ArrayList<>();

        if (filtro == null) {
            return resultado;
        }

        for (Pedido pedido : pedidos) {
            if (String.valueOf(pedido.getId()).contains(filtro.trim())) {
                resultado.add(copiarPedido(pedido));
            }
        }

        return resultado;
    }

    /**
     * Conta os pedidos realizados em uma data.
     *
     * @param data data utilizada na consulta
     * @return quantidade de pedidos encontrados
     */
    @Override
    public int contarPedidosPorData(String data) {
        int total = 0;

        for (Pedido pedido : pedidos) {
            if (data != null && data.equals(pedido.getData())) {
                total++;
            }
        }

        return total;
    }

    /**
     * Conta os pedidos cadastrados com determinado status.
     *
     * @param status status utilizado na consulta
     * @return quantidade de pedidos encontrados
     */
    @Override
    public int contarPorStatus(String status) {
        int total = 0;

        if (status == null) {
            return total;
        }

        for (Pedido pedido : pedidos) {
            if (status.equalsIgnoreCase(pedido.getStatus())) {
                total++;
            }
        }

        return total;
    }

    /**
     * Atualiza o status de um pedido.
     *
     * @param id identificador do pedido
     * @param status novo status
     * @return true caso o pedido seja atualizado
     */
    @Override
    public boolean atualizarStatus(int id, String status) {
        for (Pedido pedido : pedidos) {
            if (pedido.getId() == id) {
                pedido.setStatus(status);
                return true;
            }
        }

        return false;
    }

    /**
     * Retorna o próximo identificador disponível.
     *
     * @return próximo identificador
     */
    @Override
    public int buscarProximoIdPedido() {
        return proximoId;
    }

    /**
     * Retorna os pedidos de uma determinada data.
     *
     * @param data data utilizada na consulta
     * @return lista de pedidos encontrados
     */
    @Override
    public List<Pedido> listarPorData(String data) {
        List<Pedido> resultado = new ArrayList<>();

        if (data == null) {
            return resultado;
        }

        for (Pedido pedido : pedidos) {
            if (data.equals(pedido.getData())) {
                resultado.add(copiarPedido(pedido));
            }
        }

        return resultado;
    }

    /**
     * Retorna os pedidos mais recentes.
     *
     * @param limite quantidade máxima de pedidos
     * @return lista de pedidos recentes
     */
    @Override
    public List<Pedido> listarPedidosRecentes(int limite) {
        List<Pedido> resultado = new ArrayList<>();

        if (limite <= 0) {
            return resultado;
        }

        for (int i = pedidos.size() - 1;
                i >= 0 && resultado.size() < limite; i--) {
            resultado.add(copiarPedido(pedidos.get(i)));
        }

        return resultado;
    }

    /**
     * Retorna os pedidos que possuem determinado status
     * e foram cadastrados dentro de um período.
     *
     * As datas devem utilizar o formato AAAA-MM-DD.
     *
     * @param status status utilizado na consulta
     * @param inicio data inicial
     * @param fim data final
     * @return lista de pedidos encontrados
     */
    @Override
    public List<Pedido> listarPorStatusEPeriodo(
            String status, String inicio, String fim) {

        List<Pedido> resultado = new ArrayList<>();

        if (status == null || inicio == null || fim == null) {
            return resultado;
        }

        for (Pedido pedido : pedidos) {
            String data = pedido.getData();

            if (data != null
                    && status.equalsIgnoreCase(pedido.getStatus())
                    && data.compareTo(inicio) >= 0
                    && data.compareTo(fim) <= 0) {
                resultado.add(copiarPedido(pedido));
            }
        }

        return resultado;
    }

    /**
     * Conta os pedidos que possuem determinado status
     * dentro de um período.
     *
     * @param inicio data inicial
     * @param fim data final
     * @param status status considerado
     * @return quantidade de pedidos encontrados
     */
    @Override
    public int contarPorStatusEPeriodo(
            String inicio, String fim, String status) {

        return listarPorStatusEPeriodo(status, inicio, fim).size();
    }

    /**
 * Cria uma cópia de um pedido.
 *
 * @param pedido pedido que será copiado
 * @return novo objeto contendo os mesmos dados
 */
private Pedido copiarPedido(Pedido pedido) {
    Pedido copia = new Pedido();

    copia.setId(pedido.getId());
    copia.setIdCliente(pedido.getIdCliente());
    copia.setIdFuncionario(pedido.getIdFuncionario());
    copia.setData(pedido.getData());
    copia.setHora(pedido.getHora());
    copia.setStatus(pedido.getStatus());
    copia.setObservacao(pedido.getObservacao());
    copia.setTotal(pedido.getTotal());
    copia.setNomeCliente(pedido.getNomeCliente());
    copia.setMetodoPagamento(pedido.getMetodoPagamento());
    copia.setTelefone(pedido.getTelefone());
    copia.setEndereco(pedido.getEndereco());
    copia.setObservacaoCliente(pedido.getObservacaoCliente());
    copia.setStatusPagamento(pedido.getStatusPagamento());
    copia.setItensTexto(pedido.getItensTexto());

    if (pedido.getItens() != null) {
        copia.setItens(new ArrayList<>(pedido.getItens()));
    }

    if (pedido.getItensDetalhados() != null) {
        ArrayList<ItensPedido> itensCopiados = new ArrayList<>();

        for (ItensPedido item : pedido.getItensDetalhados()) {
            ItensPedido itemCopia = new ItensPedido();

            itemCopia.setId(item.getId());
            itemCopia.setIdPedido(item.getIdPedido());
            itemCopia.setIdCardapio(item.getIdCardapio());
            itemCopia.setQuantidade(item.getQuantidade());
            itemCopia.setSubtotal(item.getSubtotal());
            itemCopia.setNomeProduto(item.getNomeProduto());
            itemCopia.setPrecoProduto(item.getPrecoProduto());

            itensCopiados.add(itemCopia);
        }

        copia.setItensDetalhados(itensCopiados);
    }

    return copia;
}

}
