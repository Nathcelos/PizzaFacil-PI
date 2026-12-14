
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Pagamento;
import br.com.nathalia.projpizzaria2.model.Pedido;
import br.com.nathalia.projpizzaria2.repository.PagamentoRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.PedidoRepositoryMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoServiceTest {

    private PagamentoService service;
    private PagamentoRepositoryMemoria pagamentoRepository;
    private PedidoRepositoryMemoria pedidoRepository;

    @BeforeEach
    void setUp() {
        pagamentoRepository = new PagamentoRepositoryMemoria();
        pedidoRepository = new PedidoRepositoryMemoria();

        service = new PagamentoService(
                pagamentoRepository,
                pedidoRepository
        );
    }

    @Test
    void deveSomarSomentePagamentosPagosNoDia() {

        Pedido pedido1 = new Pedido();
        pedido1.setData("2026-12-14");
        int idPedido1 = pedidoRepository.cadastrarPedido(pedido1);

        Pedido pedido2 = new Pedido();
        pedido2.setData("2026-12-14");
        int idPedido2 = pedidoRepository.cadastrarPedido(pedido2);

        Pedido pedido3 = new Pedido();
        pedido3.setData("2026-12-13");
        int idPedido3 = pedidoRepository.cadastrarPedido(pedido3);

        Pagamento pagamento1 = new Pagamento();
        pagamento1.setIdPedido(idPedido1);
        pagamento1.setValor(50.00);
        pagamento1.setMetodo("PIX");
        pagamento1.setStatus("Pago");
        pagamentoRepository.cadastrarPagamento(pagamento1);

        Pagamento pagamento2 = new Pagamento();
        pagamento2.setIdPedido(idPedido2);
        pagamento2.setValor(30.00);
        pagamento2.setMetodo("Dinheiro");
        pagamento2.setStatus("Pendente");
        pagamentoRepository.cadastrarPagamento(pagamento2);

        Pagamento pagamento3 = new Pagamento();
        pagamento3.setIdPedido(idPedido3);
        pagamento3.setValor(40.00);
        pagamento3.setMetodo("Cartão");
        pagamento3.setStatus("Pago");
        pagamentoRepository.cadastrarPagamento(pagamento3);

        double total = service.vendasDoDia("2026-12-14");

        assertEquals(50.00, total, 0.001);

        System.out.println("OK - Vendas do dia: esperado R$ 50,00 | obtido R$ "
                + String.format("%.2f", total));
    }

    @Test
    void deveSomarPagamentosPagosDentroDoPeriodo() {

        Pedido pedido1 = new Pedido();
        pedido1.setData("2026-12-10");
        int idPedido1 = pedidoRepository.cadastrarPedido(pedido1);

        Pedido pedido2 = new Pedido();
        pedido2.setData("2026-12-12");
        int idPedido2 = pedidoRepository.cadastrarPedido(pedido2);

        Pedido pedido3 = new Pedido();
        pedido3.setData("2026-12-15");
        int idPedido3 = pedidoRepository.cadastrarPedido(pedido3);

        Pagamento pagamento1 = new Pagamento();
        pagamento1.setIdPedido(idPedido1);
        pagamento1.setValor(50.00);
        pagamento1.setMetodo("PIX");
        pagamento1.setStatus("Pago");
        pagamentoRepository.cadastrarPagamento(pagamento1);

        Pagamento pagamento2 = new Pagamento();
        pagamento2.setIdPedido(idPedido2);
        pagamento2.setValor(30.00);
        pagamento2.setMetodo("Dinheiro");
        pagamento2.setStatus("Pago");
        pagamentoRepository.cadastrarPagamento(pagamento2);

        Pagamento pagamento3 = new Pagamento();
        pagamento3.setIdPedido(idPedido3);
        pagamento3.setValor(40.00);
        pagamento3.setMetodo("Cartão");
        pagamento3.setStatus("Pago");
        pagamentoRepository.cadastrarPagamento(pagamento3);

        double total = service.vendasPorPeriodo(
                "2026-12-10", "2026-12-12"
        );

        assertEquals(80.00, total, 0.001);

        System.out.println("OK - Vendas por período: esperado R$ 80,00 | obtido R$ "
                + String.format("%.2f", total));
    }
    
    
@Test
void deveRetornarZeroQuandoNaoExistiremVendasNoPeriodo() {

    double total = service.vendasPorPeriodo(
            "2026-12-10", "2026-12-14"
    );

    assertEquals(0.00, total, 0.001);

    System.out.println(
            "OK - Período sem vendas: esperado R$ 0,00 | obtido R$ "
            + String.format("%.2f", total)
    );
}

}
