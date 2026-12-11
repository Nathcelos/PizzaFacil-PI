
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Cliente;
import br.com.nathalia.projpizzaria2.repository.ClienteRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos clientes.
 *
 * Realiza validações dos dados e encaminha
 * as operações para o repositório.
 */
public class ClienteService {

    private final ClienteRepository repository;

    /**
     * Construtor que recebe o repositório de clientes.
     *
     * @param repository repositório responsável pelos clientes
     */
    public ClienteService(ClienteRepository repository) {

        if (repository == null) {
            throw new IllegalArgumentException(
                    "O repositório de clientes é obrigatório."
            );
        }

        this.repository = repository;
    }

    /**
     * Cadastra um novo cliente.
     *
     * Define automaticamente a data de cadastro
     * antes de encaminhar o cliente ao repositório.
     *
     * @param cliente objeto contendo os dados do cliente
     */
    public void cadastrarCliente(Cliente cliente) {

        validarCliente(cliente);

        cliente.setDataCadastro(LocalDate.now());

        repository.cadastrar(cliente);
    }

    /**
     * Retorna todos os clientes cadastrados.
     *
     * @return lista de clientes
     */
    public List<Cliente> listarClientes() {

        return repository.listarTodos();
    }

    /**
     * Busca um cliente pelo seu identificador.
     *
     * @param id identificador do cliente
     * @return cliente encontrado ou null caso não exista
     */
    public Cliente buscarClientePorId(int id) {

        validarId(id);

        return repository.buscarPorId(id);
    }

    /**
     * Altera os dados de um cliente existente.
     *
     * Preserva a data original de cadastro,
     * impedindo que ela seja modificada durante
     * a atualização das informações pessoais.
     *
     * @param cliente objeto contendo os novos dados
     */
    public void alterarCliente(Cliente cliente) {

        validarCliente(cliente);
        validarId(cliente.getId());

        Cliente existente = repository.buscarPorId(
                cliente.getId()
        );

        if (existente == null) {
            throw new IllegalArgumentException(
                    "Cliente não encontrado."
            );
        }

        cliente.setDataCadastro(existente.getDataCadastro());

        repository.atualizar(cliente);
    }

    /**
     * Exclui um cliente pelo seu identificador.
     *
     * @param id identificador do cliente
     */
    public void excluirCliente(int id) {

        validarId(id);

        if (repository.buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "Cliente não encontrado."
            );
        }

        repository.excluir(id);
    }

    /**
     * Filtra clientes pelo identificador.
     *
     * Quando o filtro está vazio, retorna todos os clientes.
     *
     * @param id texto utilizado como filtro
     * @return lista de clientes correspondentes ao filtro
     */
    public List<Cliente> filtrarClientes(String id) {

        if (id == null || id.trim().isEmpty()) {
            return listarClientes();
        }

        String filtro = id.trim();

        return repository.listarTodos()
                .stream()
                .filter(cliente ->
                    String.valueOf(cliente.getId()).contains(filtro)
                )
                .collect(Collectors.toList());
    }

    /**
     * Retorna a quantidade total de clientes cadastrados.
     *
     * @return quantidade de clientes
     */
    public int contarClientes() {

        return repository.contar();
    }

    /**
     * Retorna a quantidade de clientes cadastrados hoje.
     *
     * @return quantidade de clientes cadastrados na data atual
     */
    public int contarClientesHoje() {

        return repository.contarHoje();
    }

    /**
     * Valida os dados obrigatórios do cliente.
     *
     * @param cliente cliente que será validado
     */
    private void validarCliente(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "O cliente não pode ser nulo."
            );
        }

        if (cliente.getNome() == null
                || cliente.getNome().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O nome do cliente é obrigatório."
            );
        }

        if (cliente.getTelefone() == null
                || cliente.getTelefone().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O telefone do cliente é obrigatório."
            );
        }
    }

    /**
     * Valida o identificador do cliente.
     *
     * @param id identificador que será validado
     */
    private void validarId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do cliente deve ser positivo."
            );
        }
    }
}
