
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import br.com.nathalia.projpizzaria2.model.ItensPedido;
import br.com.nathalia.projpizzaria2.model.Pedido;
import br.com.nathalia.projpizzaria2.repository.CardapioRepository;
import br.com.nathalia.projpizzaria2.repository.ItensPedidoRepository;
import br.com.nathalia.projpizzaria2.repository.PedidoRepository;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos itens dos pedidos.
 *
 * Realiza validações, verifica os relacionamentos
 * com pedidos e produtos do cardápio e coordena
 * as operações do repositório.
 */
public class ItensPedidoService {

    /**
     * Repositório responsável pelo armazenamento dos itens.
     */
    private final ItensPedidoRepository repository;

    /**
     * Repositório responsável pelo acesso aos pedidos.
     */
    private final PedidoRepository pedidoRepository;

    /**
     * Repositório responsável pelo acesso ao cardápio.
     */
    private final CardapioRepository cardapioRepository;

    /**
     * Construtor responsável por receber as dependências.
     *
     * @param repository repositório dos itens dos pedidos
     * @param pedidoRepository repositório dos pedidos
     * @param cardapioRepository repositório do cardápio
     */
    public ItensPedidoService(
            ItensPedidoRepository repository,
            PedidoRepository pedidoRepository,
            CardapioRepository cardapioRepository) {

        if (repository == null || pedidoRepository == null
                || cardapioRepository == null) {
            throw new IllegalArgumentException(
                    "Os repositórios não podem ser nulos.");
        }

        this.repository = repository;
        this.pedidoRepository = pedidoRepository;
        this.cardapioRepository = cardapioRepository;
    }

    /**
     * Cadastra um novo item em um pedido.
     *
     * @param item objeto contendo os dados do item
     */
    public void cadastrarItemPedido(ItensPedido item) {
        validarItem(item);
        validarRelacionamentos(item);

        repository.cadastrarItemPedido(item);
    }

    /**
     * Retorna todos os itens dos pedidos cadastrados.
     *
     * Complementa os dados de cada item com o nome
     * e o preço atual do produto no cardápio.
     *
     * @return lista contendo os itens dos pedidos
     */
    public List<ItensPedido> listarItensPedido() {
        List<ItensPedido> lista = repository.listarItensPedido();

        for (ItensPedido item : lista) {
            preencherDadosProduto(item);
        }

        return lista;
    }

    /**
     * Busca um item utilizando seu identificador.
     *
     * @param id identificador do item
     * @return item encontrado ou null caso não exista
     */
    public ItensPedido buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do item deve ser maior que zero.");
        }

        ItensPedido item = repository.buscarPorId(id);

        if (item != null) {
            preencherDadosProduto(item);
        }

        return item;
    }

    /**
     * Atualiza os dados de um item cadastrado.
     *
     * @param item objeto contendo os novos dados
     */
    public void alterarItensPedido(ItensPedido item) {
        if (item == null || item.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Informe um item válido para alteração.");
        }

        if (repository.buscarPorId(item.getId()) == null) {
            throw new IllegalArgumentException(
                    "Item do pedido não encontrado.");
        }

        validarItem(item);
        validarRelacionamentos(item);

        repository.alterarItensPedido(item);
    }

    /**
     * Remove um item utilizando seu identificador.
     *
     * @param id identificador do item
     */
    public void excluirItensPedido(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do item deve ser maior que zero.");
        }

        if (repository.buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "Item do pedido não encontrado.");
        }

        repository.excluirItensPedido(id);
    }

    /**
     * Remove todos os itens relacionados
     * a um determinado pedido.
     *
     * @param idPedido identificador do pedido
     */
    public void removerItensPedido(int idPedido) {
        validarPedido(idPedido);

        repository.removerItensPedido(idPedido);
    }

    /**
     * Salva novamente todos os itens de um pedido.
     *
     * Valida todos os itens antes de substituir
     * os dados anteriormente armazenados.
     *
     * @param idPedido identificador do pedido
     * @param lista lista contendo os novos itens
     */
    public void salvarItensPedido(int idPedido, List<ItensPedido> lista) {
        validarPedido(idPedido);

        if (lista == null) {
            throw new IllegalArgumentException(
                    "A lista de itens não pode ser nula.");
        }

        List<ItensPedido> novosItens = new ArrayList<>();

        for (ItensPedido item : lista) {
            if (item == null) {
                throw new IllegalArgumentException(
                        "A lista não pode conter itens nulos.");
            }

            item.setIdPedido(idPedido);

            validarItem(item);
            validarRelacionamentos(item);

            novosItens.add(item);
        }

        repository.salvarItensPedido(idPedido, novosItens);
    }

    /**
     * Valida os dados obrigatórios de um item.
     *
     * @param item item que será validado
     */
    private void validarItem(ItensPedido item) {
        if (item == null) {
            throw new IllegalArgumentException(
                    "O item do pedido não pode ser nulo.");
        }

        if (item.getIdPedido() <= 0) {
            throw new IllegalArgumentException(
                    "Informe um pedido válido.");
        }

        if (item.getIdCardapio() <= 0) {
            throw new IllegalArgumentException(
                    "Informe um produto válido.");
        }

        if (item.getQuantidade() <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero.");
        }

        if (Double.isNaN(item.getSubtotal())
                || Double.isInfinite(item.getSubtotal())
                || item.getSubtotal() < 0) {
            throw new IllegalArgumentException(
                    "Informe um subtotal válido.");
        }
    }

    /**
     * Verifica se o pedido e o produto relacionados existem.
     *
     * @param item item que terá seus relacionamentos verificados
     */
    private void validarRelacionamentos(ItensPedido item) {
        validarPedido(item.getIdPedido());

        if (buscarProduto(item.getIdCardapio()) == null) {
            throw new IllegalArgumentException(
                    "Produto do cardápio não encontrado.");
        }
    }

    /**
     * Verifica se o pedido informado existe.
     *
     * @param idPedido identificador do pedido
     */
    private void validarPedido(int idPedido) {
        if (idPedido <= 0) {
            throw new IllegalArgumentException(
                    "O ID do pedido deve ser maior que zero.");
        }

        Pedido pedido = pedidoRepository.buscarPorId(idPedido);

        if (pedido == null) {
            throw new IllegalArgumentException(
                    "Pedido não encontrado.");
        }
    }

    /**
     * Busca um produto no cardápio pelo identificador.
     *
     * @param idCardapio identificador do produto
     * @return produto encontrado ou null
     */
    private Cardapio buscarProduto(int idCardapio) {
        for (Cardapio produto : cardapioRepository.listarTodos()) {
            if (produto.getId() == idCardapio) {
                return produto;
            }
        }

        return null;
    }

    /**
     * Preenche o nome e o preço do produto
     * utilizando os dados atuais do cardápio.
     *
     * @param item item que receberá os dados do produto
     */
    private void preencherDadosProduto(ItensPedido item) {
        Cardapio produto = buscarProduto(item.getIdCardapio());

        if (produto != null) {
            item.setNomeProduto(produto.getNome());
            item.setPrecoProduto(produto.getPreco());
        }
    }
}
