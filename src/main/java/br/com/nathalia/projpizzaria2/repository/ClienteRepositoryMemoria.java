
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Cliente;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de clientes.
 *
 * Utiliza uma lista para armazenar temporariamente
 * os clientes cadastrados no sistema.
 *
 * Esta implementação permite realizar operações
 * sem depender de uma conexão com banco de dados.
 */
public class ClienteRepositoryMemoria implements ClienteRepository {

    private final List<Cliente> clientes = new ArrayList<>();

    private int proximoId = 1;

    /**
     * Cadastra um novo cliente.
     *
     * @param cliente objeto contendo os dados do cliente
     */
    @Override
    public void cadastrar(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "O cliente não pode ser nulo."
            );
        }

        Cliente novo = copiarCliente(cliente);

        novo.setId(proximoId++);

        clientes.add(novo);

        cliente.setId(novo.getId());
    }

    /**
     * Retorna todos os clientes cadastrados.
     *
     * @return lista contendo cópias dos clientes
     */
    @Override
    public List<Cliente> listarTodos() {

        List<Cliente> lista = new ArrayList<>();

        for (Cliente cliente : clientes) {
            lista.add(copiarCliente(cliente));
        }

        return lista;
    }

    /**
     * Busca um cliente pelo seu identificador.
     *
     * @param id identificador do cliente
     * @return cópia do cliente encontrado ou null
     */
    @Override
    public Cliente buscarPorId(int id) {

        for (Cliente cliente : clientes) {

            if (cliente.getId() == id) {
                return copiarCliente(cliente);
            }
        }

        return null;
    }

    /**
     * Atualiza os dados de um cliente existente.
     *
     * @param cliente objeto contendo os novos dados
     */
    @Override
    public void atualizar(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "O cliente não pode ser nulo."
            );
        }

        for (int i = 0; i < clientes.size(); i++) {

            if (clientes.get(i).getId() == cliente.getId()) {

                clientes.set(i, copiarCliente(cliente));

                return;
            }
        }
    }

    /**
     * Exclui um cliente pelo seu identificador.
     *
     * @param id identificador do cliente
     */
    @Override
    public void excluir(int id) {

        clientes.removeIf(cliente -> cliente.getId() == id);
    }

    /**
     * Retorna a quantidade total de clientes cadastrados.
     *
     * @return quantidade de clientes
     */
    @Override
    public int contar() {

        return clientes.size();
    }

    /**
     * Retorna a quantidade de clientes cadastrados
     * na data atual.
     *
     * @return quantidade de clientes cadastrados hoje
     */
    @Override
    public int contarHoje() {

        LocalDate hoje = LocalDate.now();

        int quantidade = 0;

        for (Cliente cliente : clientes) {

            if (hoje.equals(cliente.getDataCadastro())) {
                quantidade++;
            }
        }

        return quantidade;
    }

    /**
     * Cria uma cópia de um cliente.
     *
     * @param original cliente que será copiado
     * @return cópia do cliente
     */
    private Cliente copiarCliente(Cliente original) {

        Cliente copia = new Cliente();

        copia.setId(original.getId());
        copia.setNome(original.getNome());
        copia.setTelefone(original.getTelefone());
        copia.setEndereco(original.getEndereco());
        copia.setObservacao(original.getObservacao());
        copia.setDataCadastro(original.getDataCadastro());

        return copia;
    }
}
