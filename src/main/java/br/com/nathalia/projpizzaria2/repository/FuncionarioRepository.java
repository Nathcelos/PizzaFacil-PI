
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Funcionario;
import java.util.List;

/**
 * Interface responsável por definir
 * as operações de armazenamento dos funcionários.
 *
 * Define os métodos necessários para cadastro,
 * listagem, atualização, remoção, filtros
 * e consultas de funcionários.
 */
public interface FuncionarioRepository {

    /**
     * Realiza o cadastro de um novo funcionário.
     *
     * @param funcionario objeto contendo os dados
     * do funcionário
     * @return true caso o cadastro seja realizado
     * com sucesso
     */
    boolean cadastrar(Funcionario funcionario);

    /**
     * Retorna todos os funcionários cadastrados.
     *
     * @return lista contendo os funcionários
     */
    List<Funcionario> listarTodos();

    /**
     * Atualiza os dados de um funcionário.
     *
     * @param funcionario objeto contendo os novos dados
     * do funcionário
     */
    void atualizar(Funcionario funcionario);

    /**
     * Remove um funcionário utilizando seu ID.
     *
     * @param id identificador do funcionário
     */
    void excluir(int id);

    /**
     * Filtra funcionários utilizando parte do ID.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de funcionários encontrados
     */
    List<Funcionario> filtrar(String filtro);

    /**
     * Retorna a quantidade de funcionários
     cadastrados em determinado cargo.
     *
     * @param cargo nome do cargo utilizado na busca
     * @return quantidade de funcionários encontrados
     */
    int contarPorCargo(String cargo);

    /**
     * Retorna a quantidade total de funcionários.
     *
     * @return total de funcionários cadastrados
     */
    int contar();

    /**
     * Busca um funcionário pelo identificador.
     *
     * @param id identificador do funcionário
     * @return funcionário encontrado ou null
     */
    Funcionario buscarPorId(int id);
}
