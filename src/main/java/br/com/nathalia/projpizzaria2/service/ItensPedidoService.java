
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
 * com pedidos e produtos do cardápio e calcula
 * automaticamente os subtotais dos itens.
 */
public class ItensPedidoService {

    private final ItensPedidoRepository repository;
    private final PedidoRepository pedidoRepository;
    private final CardapioRepository cardapioRepository;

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
     * O subtotal é calculado automaticamente.
     */
    public void cadastrarItemPedido(ItensPedido item) {
        validarItem(item);
        validarRelacionamentos(item);
        calcularSubtotal(item);

        repository.cadastrarItemPedido(item);
    }

    /**
     * Retorna todos os itens dos pedidos cadastrados.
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
     * O subtotal é recalculado automaticamente.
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
        calcularSubtotal(item);

        repository.alterarItensPedido(item);
    }

    /**
     * Remove um item utilizando seu identificador.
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
     * Remove todos os itens relacionados a um pedido.
     */
    public void removerItensPedido(int idPedido) {
        validarPedido(idPedido);

        repository.removerItensPedido(idPedido);
    }

    /**
     * Salva novamente todos os itens de um pedido.
     * Os subtotais são calculados automaticamente.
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
            calcularSubtotal(item);

            novosItens.add(item);
        }

        repository.salvarItensPedido(idPedido, novosItens);
    }

    /**
     * Valida os dados obrigatórios de um item.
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
    }

    /**
     * Verifica se o pedido e o produto relacionados existem.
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
     * Calcula o subtotal usando a quantidade
     * e o preço cadastrado no cardápio.
     */
    private void calcularSubtotal(ItensPedido item) {
        Cardapio produto = buscarProduto(item.getIdCardapio());

        if (produto == null) {
            throw new IllegalArgumentException(
                    "Produto do cardápio não encontrado.");
        }

        double preco = produto.getPreco();

        if (Double.isNaN(preco) || Double.isInfinite(preco)
                || preco < 0) {
            throw new IllegalArgumentException(
                    "O preço do produto é inválido.");
        }

        item.setNomeProduto(produto.getNome());
        item.setPrecoProduto(preco);
        item.setSubtotal(item.getQuantidade() * preco);
    }

    /**
     * Preenche o nome e o preço do produto
     * utilizando os dados atuais do cardápio.
     */
    private void preencherDadosProduto(ItensPedido item) {
        Cardapio produto = buscarProduto(item.getIdCardapio());

        if (produto != null) {
            item.setNomeProduto(produto.getNome());
            item.setPrecoProduto(produto.getPreco());
        }
    }
}
