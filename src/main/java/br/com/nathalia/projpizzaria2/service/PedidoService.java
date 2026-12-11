
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import br.com.nathalia.projpizzaria2.model.Cliente;
import br.com.nathalia.projpizzaria2.model.Funcionario;
import br.com.nathalia.projpizzaria2.model.ItensPedido;
import br.com.nathalia.projpizzaria2.model.Pedido;
import br.com.nathalia.projpizzaria2.model.Pagamento;

import br.com.nathalia.projpizzaria2.repository.CardapioRepository;
import br.com.nathalia.projpizzaria2.repository.ClienteRepository;
import br.com.nathalia.projpizzaria2.repository.FuncionarioRepository;
import br.com.nathalia.projpizzaria2.repository.ItensPedidoRepository;
import br.com.nathalia.projpizzaria2.repository.PedidoRepository;
import br.com.nathalia.projpizzaria2.repository.PagamentoRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos pedidos.
 *
 * Realiza validações, verifica os relacionamentos
 * com clientes e funcionários e coordena as consultas
 * e operações relacionadas aos pedidos.
 */
public class PedidoService {

    /**
     * Repositório responsável pelo armazenamento dos pedidos.
     */
    private final PedidoRepository repository;

    /**
     * Repositório responsável pelo acesso aos clientes.
     */
    private final ClienteRepository clienteRepository;

    /**
     * Repositório responsável pelo acesso aos funcionários.
     */
    private final FuncionarioRepository funcionarioRepository;

    /**
     * Repositório responsável pelo acesso aos itens dos pedidos.
     */
    private final ItensPedidoRepository itensPedidoRepository;

    /**
     * Repositório responsável pelo acesso ao cardápio.
     */
    private final CardapioRepository cardapioRepository;
    
    /**
    * Repositório responsável pelo acesso aos pagamentos.
    */
    private final PagamentoRepository pagamentoRepository;

    /**
 * Construtor responsável por receber as dependências.
 *
 * @param repository repositório dos pedidos
 * @param clienteRepository repositório dos clientes
 * @param funcionarioRepository repositório dos funcionários
 * @param itensPedidoRepository repositório dos itens dos pedidos
 * @param cardapioRepository repositório do cardápio
 * @param pagamentoRepository repositório dos pagamentos
 */
public PedidoService(
        PedidoRepository repository,
        ClienteRepository clienteRepository,
        FuncionarioRepository funcionarioRepository,
        ItensPedidoRepository itensPedidoRepository,
        CardapioRepository cardapioRepository,
        PagamentoRepository pagamentoRepository) {

    if (repository == null
            || clienteRepository == null
            || funcionarioRepository == null
            || itensPedidoRepository == null
            || cardapioRepository == null
            || pagamentoRepository == null) {
        throw new IllegalArgumentException(
                "Os repositórios não podem ser nulos.");
    }

    this.repository = repository;
    this.clienteRepository = clienteRepository;
    this.funcionarioRepository = funcionarioRepository;
    this.itensPedidoRepository = itensPedidoRepository;
    this.cardapioRepository = cardapioRepository;
    this.pagamentoRepository = pagamentoRepository;
}

    /**
     * Cadastra um novo pedido.
     *
     * @param pedido objeto contendo os dados do pedido
     * @return identificador gerado para o pedido
     */
    public int cadastrarPedido(Pedido pedido) {
        validarPedido(pedido);
        validarRelacionamentos(pedido);

        return repository.cadastrarPedido(pedido);
    }

    /**
     * Retorna todos os pedidos cadastrados.
     *
     * @return lista de pedidos
     */
    public List<Pedido> listarTodos() {
        return repository.listarTodos();
    }

    /**
     * Busca um pedido pelo identificador.
     *
     * @param id identificador do pedido
     * @return pedido encontrado ou null
     */
    public Pedido buscarPorId(int id) {
        validarId(id);
        return repository.buscarPorId(id);
    }

    /**
     * Atualiza os dados principais de um pedido.
     *
     * @param pedido objeto contendo os novos dados
     */
    public void atualizarPedido(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException(
                    "O pedido não pode ser nulo.");
        }

        validarId(pedido.getId());

        if (repository.buscarPorId(pedido.getId()) == null) {
            throw new IllegalArgumentException(
                    "Pedido não encontrado.");
        }

        validarPedido(pedido);
        validarRelacionamentos(pedido);

        repository.atualizarPedido(pedido);
    }

    /**
     * Exclui um pedido e seus itens relacionados.
     *
     * A exclusão dos pagamentos relacionados será integrada
     * ao módulo Pagamento quando ele for implementado.
     *
     * @param id identificador do pedido
     */
    public void excluirPedido(int id) {
        validarId(id);

        if (repository.buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "Pedido não encontrado.");
        }

        itensPedidoRepository.removerItensPedido(id);
        repository.excluirPedido(id);
    }

    /**
     * Filtra pedidos utilizando parte do identificador.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de pedidos encontrados
     */
    public List<Pedido> filtrar(String filtro) {
        if (filtro == null) {
            throw new IllegalArgumentException(
                    "O filtro não pode ser nulo.");
        }

        return repository.filtrar(filtro.trim());
    }

    /**
     * Conta os pedidos cadastrados na data atual.
     *
     * @return quantidade de pedidos do dia
     */
    public int contarPedidosDoDia() {
        return repository.contarPedidosPorData(
                LocalDate.now().toString());
    }

    /**
     * Conta os pedidos cadastrados em uma data informada.
     *
     * @param data data utilizada na consulta
     * @return quantidade de pedidos encontrados
     */
    public int contarPedidosHoje(String data) {
        validarData(data);

        return repository.contarPedidosPorData(data);
    }

    /**
     * Conta os pedidos cadastrados com determinado status.
     *
     * @param status status utilizado na consulta
     * @return quantidade de pedidos encontrados
     */
    public int contarPorStatus(String status) {
        validarStatus(status);

        return repository.contarPorStatus(status);
    }

    /**
     * Atualiza o status de um pedido.
     *
     * @param id identificador do pedido
     * @param status novo status
     */
    public void atualizarStatus(int id, String status) {
        validarId(id);
        validarStatus(status);

        if (repository.buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "Pedido não encontrado.");
        }

        repository.atualizarStatus(id, status.trim());
    }

    /**
     * Retorna o próximo identificador disponível.
     *
     * @return próximo identificador
     */
    public int buscarProximoIdPedido() {
        return repository.buscarProximoIdPedido();
    }

    /**
     * Busca todas as informações de um pedido,
     * incluindo cliente e itens detalhados.
     *
     * @param idPedido identificador do pedido
     * @return pedido completo ou null
     */
    public Pedido buscarPedidoCompleto(int idPedido) {
        Pedido pedido = buscarPorId(idPedido);

        if (pedido == null) {
            return null;
        }

        preencherDadosCliente(pedido);
        preencherItensPedido(pedido);
        preencherDadosPagamento(pedido);

        return pedido;
    }

    /**
     * Busca os detalhes básicos de um pedido,
     * incluindo nome e quantidade dos produtos.
     *
     * @param idPedido identificador do pedido
     * @return pedido com seus detalhes ou null
     */
    public Pedido buscarDetalhesPedido(int idPedido) {
        Pedido pedido = buscarPorId(idPedido);

        if (pedido == null) {
            return null;
        }

        Pedido detalhes = new Pedido();

        detalhes.setId(pedido.getId());
        detalhes.setHora(pedido.getHora());
        detalhes.setStatus(pedido.getStatus());
        detalhes.setObservacao(pedido.getObservacao());

        List<ItensPedido> itens = buscarItensDoPedido(idPedido);
        ArrayList<ItensPedido> itensDetalhados = new ArrayList<>();

        for (ItensPedido item : itens) {
            Cardapio produto = buscarProduto(item.getIdCardapio());

            if (produto != null) {
                item.setNomeProduto(produto.getNome());
            }

            ItensPedido detalhe = new ItensPedido();
            detalhe.setNomeProduto(item.getNomeProduto());
            detalhe.setQuantidade(item.getQuantidade());

            itensDetalhados.add(detalhe);
        }

        detalhes.setItensDetalhados(itensDetalhados);

        return detalhes;
    }

    /**
     * Retorna os pedidos utilizados na tela do caixa.
     *
     * Preenche os dados do cliente. As informações de
     * pagamento serão complementadas pelo módulo Pagamento.
     *
     * @return lista de pedidos do caixa
     */
    public List<Pedido> listarPedidosCaixa() {
        List<Pedido> lista = repository.listarTodos();

        for (Pedido pedido : lista) {
            preencherDadosCliente(pedido);
            preencherDadosPagamento(pedido);
        }

        return lista;
    }

    /**
     * Filtra pedidos utilizados na tela do caixa.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de pedidos encontrados
     */
    public List<Pedido> filtrarPedidosCaixa(String filtro) {
        List<Pedido> lista = filtrar(filtro);

        for (Pedido pedido : lista) {
            preencherDadosCliente(pedido);
            preencherDadosPagamento(pedido);
        }

        return lista;
    }

    /**
     * Retorna os pedidos exibidos na tela da cozinha.
     *
     * Preenche o texto com os nomes dos produtos do pedido.
     *
     * @return lista de pedidos da cozinha
     */
    public List<Pedido> listarPedidosCozinheiro() {
        List<Pedido> lista = repository.listarTodos();

        for (Pedido pedido : lista) {
            preencherTextoItens(pedido);
        }

        return lista;
    }

    /**
     * Filtra pedidos exibidos na tela da cozinha.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de pedidos encontrados
     */
    public List<Pedido> filtrarPedidosCozinheiro(String filtro) {
        List<Pedido> lista = filtrar(filtro);

        for (Pedido pedido : lista) {
            preencherTextoItens(pedido);
        }

        return lista;
    }

    /**
     * Conta pedidos por status na tela da cozinha.
     *
     * @param status status utilizado na consulta
     * @return quantidade de pedidos encontrados
     */
    public int contarPedidosPorStatus(String status) {
        return contarPorStatus(status);
    }

    /**
     * Atualiza o status do pedido.
     *
     * Método utilizado pelas telas de cozinha e entrega.
     *
     * @param idPedido identificador do pedido
     * @param status novo status
     */
    public void atualizarStatusPedido(int idPedido, String status) {
        atualizarStatus(idPedido, status);
    }

    /**
     * Retorna os pedidos exibidos na tela de entregas.
     *
     * Preenche os dados do cliente e o endereço.
     *
     * @return lista de entregas
     */
    public List<Pedido> listarEntregas() {
        List<Pedido> lista = repository.listarTodos();

        for (Pedido pedido : lista) {
            preencherDadosCliente(pedido);
        }

        return lista;
    }

    /**
     * Filtra entregas utilizando parte do identificador.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de entregas encontradas
     */
    public List<Pedido> filtrarEntregas(String filtro) {
        List<Pedido> lista = filtrar(filtro);

        for (Pedido pedido : lista) {
            preencherDadosCliente(pedido);
        }

        return lista;
    }

    /**
     * Conta entregas conforme o status informado.
     *
     * @param status status utilizado na consulta
     * @return quantidade de entregas encontradas
     */
    public int contarEntregasPorStatus(String status) {
        return contarPorStatus(status);
    }

    /**
     * Retorna a quantidade total de pedidos cadastrados.
     *
     * @return total de pedidos
     */
    public int contarEntregasTotais() {
        return repository.listarTodos().size();
    }

    /**
     * Retorna os pedidos mais recentes.
     *
     * @return lista com os cinco pedidos mais recentes
     */
    public List<Pedido> listarPedidosRecentes() {
        List<Pedido> lista = repository.listarPedidosRecentes(5);

        for (Pedido pedido : lista) {
            preencherDadosCliente(pedido);
        }

        return lista;
    }

    /**
     * Conta os pedidos com status Entregue em um período.
     *
     * @param inicio data inicial
     * @param fim data final
     * @return quantidade de pedidos concluídos
     */
    public int pedidosConcluidosPorPeriodo(
            String inicio, String fim) {

        validarPeriodo(inicio, fim);

        return repository.contarPorStatusEPeriodo(
                inicio, fim, "Entregue");
    }

    /**
     * Valida os dados principais de um pedido.
     *
     * @param pedido pedido que será validado
     */
    private void validarPedido(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException(
                    "O pedido não pode ser nulo.");
        }

        if (pedido.getIdCliente() <= 0) {
            throw new IllegalArgumentException(
                    "Informe um cliente válido.");
        }

        if (pedido.getIdFuncionario() <= 0) {
            throw new IllegalArgumentException(
                    "Informe um funcionário válido.");
        }

        validarData(pedido.getData());

        if (pedido.getHora() == null
                || pedido.getHora().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A hora do pedido é obrigatória.");
        }

        validarStatus(pedido.getStatus());

        if (Double.isNaN(pedido.getTotal())
                || Double.isInfinite(pedido.getTotal())
                || pedido.getTotal() < 0) {
            throw new IllegalArgumentException(
                    "O total do pedido deve ser válido.");
        }
    }

    /**
     * Verifica se o cliente e o funcionário relacionados
     * ao pedido existem.
     *
     * @param pedido pedido que terá os relacionamentos verificados
     */
    private void validarRelacionamentos(Pedido pedido) {
        Cliente cliente =
                clienteRepository.buscarPorId(pedido.getIdCliente());

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Cliente não encontrado.");
        }

        Funcionario funcionario =
                funcionarioRepository.buscarPorId(
                        pedido.getIdFuncionario());

        if (funcionario == null) {
            throw new IllegalArgumentException(
                    "Funcionário não encontrado.");
        }
    }

    /**
     * Preenche os dados do cliente relacionado ao pedido.
     *
     * @param pedido pedido que receberá os dados do cliente
     */
    private void preencherDadosCliente(Pedido pedido) {
        Cliente cliente =
                clienteRepository.buscarPorId(pedido.getIdCliente());

        if (cliente != null) {
            pedido.setNomeCliente(cliente.getNome());
            pedido.setTelefone(cliente.getTelefone());
            pedido.setEndereco(cliente.getEndereco());
            pedido.setObservacaoCliente(cliente.getObservacao());
        }
    }
    
    /**
    * Preenche os dados do pagamento relacionado ao pedido.
    *
    * @param pedido pedido que receberá os dados do pagamento
    */
    private void preencherDadosPagamento(Pedido pedido) {

    Pagamento pagamento =
            pagamentoRepository.buscarPorPedido(pedido.getId());

    if (pagamento != null) {
        pedido.setMetodoPagamento(pagamento.getMetodo());
        pedido.setStatusPagamento(pagamento.getStatus());
    }
}

    /**
     * Preenche os itens detalhados e os nomes dos produtos
     * relacionados ao pedido.
     *
     * @param pedido pedido que receberá os itens
     */
    private void preencherItensPedido(Pedido pedido) {
        List<ItensPedido> itens =
                buscarItensDoPedido(pedido.getId());

        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<ItensPedido> detalhados = new ArrayList<>();

        for (ItensPedido item : itens) {
            Cardapio produto = buscarProduto(item.getIdCardapio());

            if (produto != null) {
                item.setNomeProduto(produto.getNome());
                item.setPrecoProduto(produto.getPreco());
                nomes.add(produto.getNome());
            }

            detalhados.add(item);
        }

        pedido.setItens(nomes);
        pedido.setItensDetalhados(detalhados);
    }

    /**
     * Preenche o texto com os nomes dos produtos
     * relacionados ao pedido.
     *
     * @param pedido pedido que receberá o texto dos itens
     */
    private void preencherTextoItens(Pedido pedido) {
        List<ItensPedido> itens =
                buscarItensDoPedido(pedido.getId());

        StringBuilder texto = new StringBuilder();

        for (ItensPedido item : itens) {
            Cardapio produto = buscarProduto(item.getIdCardapio());

            if (produto != null) {
                if (texto.length() > 0) {
                    texto.append(", ");
                }

                texto.append(produto.getNome());
            }
        }

        pedido.setItensTexto(texto.toString());
    }

    /**
     * Busca os itens relacionados a um pedido.
     *
     * @param idPedido identificador do pedido
     * @return lista de itens encontrados
     */
    private List<ItensPedido> buscarItensDoPedido(int idPedido) {
        List<ItensPedido> resultado = new ArrayList<>();

        for (ItensPedido item : itensPedidoRepository.listarItensPedido()) {
            if (item.getIdPedido() == idPedido) {
                resultado.add(item);
            }
        }

        return resultado;
    }

    /**
     * Busca um produto do cardápio pelo identificador.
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
     * Valida um identificador.
     *
     * @param id identificador que será validado
     */
    private void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O identificador deve ser maior que zero.");
        }
    }

    /**
     * Valida um status.
     *
     * @param status status que será validado
     */
    private void validarStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O status é obrigatório.");
        }
    }

    /**
     * Valida uma data no formato AAAA-MM-DD.
     *
     * @param data data que será validada
     */
    private void validarData(String data) {
        if (data == null || data.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A data é obrigatória.");
        }

        try {
            LocalDate.parse(data);
        } catch (DateTimeParseException erro) {
            throw new IllegalArgumentException(
                    "A data deve utilizar o formato AAAA-MM-DD.");
        }
    }

    /**
     * Valida um período de datas.
     *
     * @param inicio data inicial
     * @param fim data final
     */
    private void validarPeriodo(String inicio, String fim) {
        validarData(inicio);
        validarData(fim);

        if (LocalDate.parse(inicio).isAfter(LocalDate.parse(fim))) {
            throw new IllegalArgumentException(
                    "A data inicial não pode ser posterior à data final.");
        }
    }
}
