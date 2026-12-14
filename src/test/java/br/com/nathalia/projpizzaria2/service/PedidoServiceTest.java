
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Pedido;
import br.com.nathalia.projpizzaria2.repository.PedidoRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.ClienteRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.FuncionarioRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.ItensPedidoRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.CardapioRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.PagamentoRepositoryMemoria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    private PedidoService service;
    private PedidoRepositoryMemoria pedidoRepository;

    @BeforeEach
    void setUp() {

        pedidoRepository = new PedidoRepositoryMemoria();

        service = new PedidoService(
                pedidoRepository,
                new ClienteRepositoryMemoria(),
                new FuncionarioRepositoryMemoria(),
                new ItensPedidoRepositoryMemoria(),
                new CardapioRepositoryMemoria(),
                new PagamentoRepositoryMemoria()
        );
    }

    private Pedido criarPedido(String data, String status) {

        Pedido pedido = new Pedido();
        pedido.setData(data);
        pedido.setStatus(status);

        return pedido;
    }

    @Test
    void deveContarPedidosNaDataInformada() {

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-14", "Entregue")
        );

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-14", "Pendente")
        );

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-13", "Entregue")
        );

        int total = service.contarPedidosHoje("2026-12-14");

        assertEquals(2, total);

        System.out.println(
                "OK - Pedidos por data: esperado 2 | obtido " + total
        );
    }

    @Test
    void deveContarPedidosPorStatus() {

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-14", "Entregue")
        );

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-14", "Pendente")
        );

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-13", "Entregue")
        );

        int total = service.contarPorStatus("Entregue");

        assertEquals(2, total);

        System.out.println(
                "OK - Pedidos por status: esperado 2 | obtido " + total
        );
    }

    @Test
    void deveContarPedidosEntreguesDentroDoPeriodo() {

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-10", "Entregue")
        );

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-12", "Entregue")
        );

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-15", "Entregue")
        );

        pedidoRepository.cadastrarPedido(
                criarPedido("2026-12-11", "Pendente")
        );

        int total = service.pedidosConcluidosPorPeriodo(
                "2026-12-10", "2026-12-12"
        );

        assertEquals(2, total);

        System.out.println(
                "OK - Pedidos entregues no período: esperado 2 | obtido "
                + total
        );
    }

    @Test
    void naoDeveAceitarPeriodoComDatasInvertidas() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.pedidosConcluidosPorPeriodo(
                        "2026-12-14", "2026-12-10"
                )
        );

        System.out.println(
                "OK - Validação de período: sistema rejeitou datas invertidas."
        );
    }

    @Test
    void naoDeveBuscarPedidoComIdInvalido() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.buscarPorId(0)
        );

        System.out.println(
                "OK - Busca de pedido: sistema rejeitou identificador inválido."
        );
    }
}
