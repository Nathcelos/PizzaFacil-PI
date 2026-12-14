
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import br.com.nathalia.projpizzaria2.model.ItensPedido;
import br.com.nathalia.projpizzaria2.model.Pedido;

import br.com.nathalia.projpizzaria2.repository.CardapioRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.ItensPedidoRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.PedidoRepositoryMemoria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItensPedidoServiceTest {

    private ItensPedidoService service;
    private CardapioRepositoryMemoria cardapioRepository;
    private ItensPedidoRepositoryMemoria itensRepository;
    private PedidoRepositoryMemoria pedidoRepository;

    private int idProduto;
    private int idPedido;

    @BeforeEach
    void setUp() {

        cardapioRepository = new CardapioRepositoryMemoria();
        itensRepository = new ItensPedidoRepositoryMemoria();
        pedidoRepository = new PedidoRepositoryMemoria();

        // Cadastra produto no cardápio
        Cardapio produto = new Cardapio();
        produto.setNome("Pizza de Calabresa");
        produto.setDescricao("Pizza de calabresa");
        produto.setCategoria("Pizza");
        produto.setPreco(45.00);

        cardapioRepository.cadastrar(produto);
        idProduto = produto.getId();

        // Cadastra pedido
        Pedido pedido = new Pedido();
        pedido.setData("2026-12-14");
        pedido.setStatus("Pendente");

        pedidoRepository.cadastrarPedido(pedido);

        // Recupera o ID do pedido cadastrado
        idPedido = pedidoRepository.listarTodos()
                .get(0).getId();

        // Cria o serviço
        service = new ItensPedidoService(
                itensRepository,
                pedidoRepository,
                cardapioRepository
        );
    }

    private ItensPedido criarItem(int quantidade) {

        ItensPedido item = new ItensPedido();

        item.setIdPedido(idPedido);
        item.setIdCardapio(idProduto);
        item.setQuantidade(quantidade);

        return item;
    }

    @Test
    void deveCalcularSubtotalAutomaticamenteAoCadastrar() {

        ItensPedido item = criarItem(2);

        service.cadastrarItemPedido(item);

        ItensPedido cadastrado = service.buscarPorId(1);

        assertNotNull(cadastrado);
        assertEquals(90.00, cadastrado.getSubtotal(), 0.001);
        assertEquals(45.00, cadastrado.getPrecoProduto(), 0.001);

        System.out.println(
                "OK - Subtotal automático: esperado R$ 90,00 | obtido R$ "
                + cadastrado.getSubtotal()
        );
    }

    @Test
    void deveRecalcularSubtotalAoAlterarQuantidade() {

        ItensPedido item = criarItem(2);

        service.cadastrarItemPedido(item);

        ItensPedido cadastrado = service.buscarPorId(1);

        cadastrado.setQuantidade(3);

        service.alterarItensPedido(cadastrado);

        ItensPedido atualizado = service.buscarPorId(1);

        assertEquals(135.00, atualizado.getSubtotal(), 0.001);

        System.out.println(
                "OK - Subtotal atualizado: esperado R$ 135,00 | obtido R$ "
                + atualizado.getSubtotal()
        );
    }

    @Test
    void naoDeveCadastrarItemComQuantidadeZero() {

        ItensPedido item = criarItem(0);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrarItemPedido(item)
        );

        System.out.println(
                "OK - Validação: sistema rejeitou quantidade zero."
        );
    }
}
