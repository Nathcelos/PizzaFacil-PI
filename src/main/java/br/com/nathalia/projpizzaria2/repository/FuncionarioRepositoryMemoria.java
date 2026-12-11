
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Funcionario;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de funcionários.
 *
 * Utiliza uma lista para armazenar os funcionários
 * durante a execução do sistema, sem necessidade
 * de conexão com banco de dados.
 */
public class FuncionarioRepositoryMemoria
        implements FuncionarioRepository {

    /**
     * Lista responsável por armazenar
     * os funcionários cadastrados.
     */
    private final List<Funcionario> funcionarios =
            new ArrayList<>();

    /**
     * Contador utilizado para gerar
     * automaticamente os identificadores.
     */
    private int proximoId = 1;

    /**
     * Realiza o cadastro de um funcionário.
     *
     * @param funcionario objeto contendo os dados
     * do funcionário
     * @return true caso o cadastro seja realizado
     */
    @Override
    public boolean cadastrar(Funcionario funcionario) {

        funcionario.setId(proximoId++);

        funcionarios.add(funcionario);

        return true;
    }

    /**
     * Retorna todos os funcionários cadastrados.
     *
     * @return cópia da lista de funcionários
     */
    @Override
    public List<Funcionario> listarTodos() {

        return new ArrayList<>(funcionarios);
    }

    /**
     * Atualiza os dados de um funcionário existente.
     *
     * @param funcionario objeto contendo os novos dados
     */
    @Override
    public void atualizar(Funcionario funcionario) {

        for (int i = 0; i < funcionarios.size(); i++) {

            if (funcionarios.get(i).getId()
                    == funcionario.getId()) {

                funcionarios.set(i, funcionario);
                return;
            }
        }
    }

    /**
     * Remove um funcionário pelo identificador.
     *
     * @param id identificador do funcionário
     */
    @Override
    public void excluir(int id) {

        funcionarios.removeIf(
                funcionario -> funcionario.getId() == id
        );
    }

    /**
     * Filtra funcionários utilizando parte do ID.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista contendo os funcionários encontrados
     */
    @Override
    public List<Funcionario> filtrar(String filtro) {

        List<Funcionario> resultado = new ArrayList<>();

        if (filtro == null) {
            return resultado;
        }

        for (Funcionario funcionario : funcionarios) {

            String id = String.valueOf(funcionario.getId());

            if (id.contains(filtro.trim())) {
                resultado.add(funcionario);
            }
        }

        return resultado;
    }

    /**
     * Conta os funcionários que possuem
     * determinado nome de cargo.
     *
     * @param cargo nome do cargo utilizado na busca
     * @return quantidade de funcionários encontrados
     */
    @Override
    public int contarPorCargo(String cargo) {

        int total = 0;

        if (cargo == null) {
            return total;
        }

        for (Funcionario funcionario : funcionarios) {

            if (cargo.equalsIgnoreCase(funcionario.getCargo())) {
                total++;
            }
        }

        return total;
    }

    /**
     * Retorna a quantidade total de funcionários.
     *
     * @return total de funcionários cadastrados
     */
    @Override
    public int contar() {

        return funcionarios.size();
    }

    /**
     * Busca um funcionário pelo identificador.
     *
     * @param id identificador do funcionário
     * @return funcionário encontrado ou null
     */
    @Override
    public Funcionario buscarPorId(int id) {

        for (Funcionario funcionario : funcionarios) {

            if (funcionario.getId() == id) {
                return funcionario;
            }
        }

        return null;
    }
}
