
package br.com.nathalia.projpizzaria2;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import br.com.nathalia.projpizzaria2.model.Cliente;
import br.com.nathalia.projpizzaria2.model.Pagamento;
import br.com.nathalia.projpizzaria2.model.Pedido;
import br.com.nathalia.projpizzaria2.repository.CardapioRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.ClienteRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.PagamentoRepositoryMemoria;
import br.com.nathalia.projpizzaria2.repository.PedidoRepositoryMemoria;
import br.com.nathalia.projpizzaria2.service.CardapioService;
import br.com.nathalia.projpizzaria2.service.ClienteService;
import br.com.nathalia.projpizzaria2.service.PagamentoService;

/**
 * Classe principal do projeto.
 * Executa testes básicos das regras de negócio
 * e das operações dos serviços e repositórios.
 */
public class ProjPizzaria2 {

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println(" TESTES DO SISTEMA PIZZA FÁCIL");
        System.out.println("====================================");

        testarCadastroCliente();
        testarCadastroCardapio();
        testarPedidoEPagamento();

        System.out.println("====================================");
        System.out.println("TODOS OS TESTES FORAM CONCLUÍDOS!");
        System.out.println("====================================");
    }

    /**
     * Testa o cadastro e a consulta de clientes.
     */
    private static void testarCadastroCliente() {
        System.out.println("\nTeste: cadastro de cliente");

        ClienteRepositoryMemoria repositorio =
                new ClienteRepositoryMemoria();
        ClienteService servico = new ClienteService(repositorio);

        Cliente cliente = new Cliente();
        cliente.setNome("Maria Silva");
        cliente.setTelefone("51999999999");
        cliente.setEndereco("Rua das Flores, 100");

        servico.cadastrarCliente(cliente);

        verificar(cliente.getId() > 0,
                "O ID do cliente deveria ser gerado.");
        verificar(servico.contarClientes() == 1,
                "Deveria existir um cliente cadastrado.");
        verificar(servico.buscarClientePorId(cliente.getId()) != null,
                "O cliente cadastrado deveria ser encontrado.");

        System.out.println("OK: cadastro e consulta de cliente.");
    }

    /**
     * Testa o cadastro e a listagem de produtos do cardápio.
     */
    private static void testarCadastroCardapio() {
        System.out.println("\nTeste: cadastro de item do cardápio");

        CardapioRepositoryMemoria repositorio =
                new CardapioRepositoryMemoria();
        CardapioService servico = new CardapioService(repositorio);

        Cardapio produto = new Cardapio();
        produto.setNome("Pizza de Calabresa");
        produto.setDescricao("Pizza de calabresa com queijo");
        produto.setPreco(45.90);
        produto.setCategoria("Pizza");

        servico.cadastrarCardapio(produto);

        verificar(servico.contarCardapio() == 1,
                "Deveria existir um produto no cardápio.");
        verificar(servico.listarCardapio().get(0).getNome()
                        .equals("Pizza de Calabresa"),
                "O produto cadastrado deveria aparecer na listagem.");

        System.out.println("OK: cadastro e listagem do cardápio.");
    }

    /**
     * Testa o cadastro de pedido e o fluxo de pagamento.
     */
    private static void testarPedidoEPagamento() {
        System.out.println("\nTeste: pedido e pagamento");

        PedidoRepositoryMemoria pedidoRepositorio =
                new PedidoRepositoryMemoria();
        PagamentoRepositoryMemoria pagamentoRepositorio =
                new PagamentoRepositoryMemoria();

        Pedido pedido = new Pedido();
        pedido.setIdCliente(1);
        pedido.setData(java.time.LocalDate.now().toString());
        pedido.setHora("12:00");
        pedido.setStatus("Em andamento");
        pedido.setTotal(45.90);

        int idPedido = pedidoRepositorio.cadastrarPedido(pedido);

        verificar(idPedido > 0,
                "O pedido deveria receber um ID.");
        verificar(pedidoRepositorio.buscarPorId(idPedido) != null,
                "O pedido cadastrado deveria ser encontrado.");

        PagamentoService pagamentoServico = new PagamentoService(
                pagamentoRepositorio, pedidoRepositorio);

        Pagamento pagamento = new Pagamento();
        pagamento.setIdPedido(idPedido);
        pagamento.setValor(45.90);
        pagamento.setMetodo("PIX");
        pagamento.setStatus("Pendente");

        verificar(pagamentoServico.cadastrarPagamento(pagamento),
                "O pagamento deveria ser cadastrado.");
        verificar(pagamentoServico.contarPendentes() == 1,
                "Deveria existir um pagamento pendente.");
        verificar(pagamentoServico.confirmarPagamento(idPedido),
                "O pagamento deveria ser confirmado.");
        verificar(pagamentoServico.contarPagos() == 1,
                "Deveria existir um pagamento confirmado.");

        System.out.println("OK: cadastro de pedido e confirmação de pagamento.");
    }

    /**
     * Verifica uma condição e interrompe os testes caso ela falhe.
     *
     * @param condicao resultado esperado
     * @param mensagem mensagem exibida caso o teste falhe
     */
    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError("FALHA: " + mensagem);
        }
    }
}
