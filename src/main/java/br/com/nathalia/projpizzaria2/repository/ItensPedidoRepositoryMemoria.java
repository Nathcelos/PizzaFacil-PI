
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.ItensPedido;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de itens dos pedidos.
 *
 * Utiliza uma lista para armazenar os itens durante
 * a execução do sistema, sem necessidade de banco de dados.
 */
public class ItensPedidoRepositoryMemoria implements ItensPedidoRepository {

    /**
     * Lista responsável por armazenar os itens dos pedidos.
     */
    private final List<ItensPedido> itens = new ArrayList<>();

    /**
     * Identificador utilizado para gerar IDs automaticamente.
     */
    private int proximoId = 1;

    /**
     * Cadastra um novo item em um pedido.
     *
     * @param item objeto contendo os dados do item
     */
    @Override
    public void cadastrarItemPedido(ItensPedido item) {
        ItensPedido novoItem = copiarItem(item);
        novoItem.setId(proximoId++);

        itens.add(novoItem);
    }

    /**
     * Retorna todos os itens dos pedidos cadastrados.
     *
     * @return lista contendo cópias dos itens
     */
    @Override
    public List<ItensPedido> listarItensPedido() {
        List<ItensPedido> lista = new ArrayList<>();

        for (ItensPedido item : itens) {
            lista.add(copiarItem(item));
        }

        return lista;
    }

    /**
     * Busca um item utilizando seu identificador.
     *
     * @param id identificador do item
     * @return cópia do item encontrado ou null
     */
    @Override
    public ItensPedido buscarPorId(int id) {
        for (ItensPedido item : itens) {
            if (item.getId() == id) {
                return copiarItem(item);
            }
        }

        return null;
    }

    /**
     * Atualiza os dados de um item cadastrado.
     *
     * @param item objeto contendo os novos dados
     * @return true caso o item seja atualizado
     */
    @Override
    public boolean alterarItensPedido(ItensPedido item) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getId() == item.getId()) {
                ItensPedido itemAtualizado = copiarItem(item);
                itemAtualizado.setId(item.getId());

                itens.set(i, itemAtualizado);
                return true;
            }
        }

        return false;
    }

    /**
     * Remove um item utilizando seu identificador.
     *
     * @param id identificador do item
     * @return true caso o item seja removido
     */
    @Override
    public boolean excluirItensPedido(int id) {
        return itens.removeIf(item -> item.getId() == id);
    }

    /**
     * Remove todos os itens relacionados
     * a um determinado pedido.
     *
     * @param idPedido identificador do pedido
     * @return true após realizar a operação
     */
    @Override
    public boolean removerItensPedido(int idPedido) {
        itens.removeIf(item -> item.getIdPedido() == idPedido);
        return true;
    }

    /**
     * Substitui todos os itens de um pedido
     * pela lista informada.
     *
     * @param idPedido identificador do pedido
     * @param lista lista contendo os novos itens
     */
    @Override
    public void salvarItensPedido(int idPedido, List<ItensPedido> lista) {
        removerItensPedido(idPedido);

        for (ItensPedido item : lista) {
            ItensPedido novoItem = copiarItem(item);
            novoItem.setId(proximoId++);
            novoItem.setIdPedido(idPedido);

            itens.add(novoItem);
        }
    }

    /**
     * Cria uma cópia de um item do pedido.
     *
     * @param item item que será copiado
     * @return novo objeto contendo os mesmos dados
     */
    private ItensPedido copiarItem(ItensPedido item) {
        ItensPedido copia = new ItensPedido();

        copia.setId(item.getId());
        copia.setIdPedido(item.getIdPedido());
        copia.setIdCardapio(item.getIdCardapio());
        copia.setQuantidade(item.getQuantidade());
        copia.setSubtotal(item.getSubtotal());
        copia.setNomeProduto(item.getNomeProduto());
        copia.setPrecoProduto(item.getPrecoProduto());

        return copia;
    }
}
