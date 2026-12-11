
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Funcionario;
import br.com.nathalia.projpizzaria2.service.FuncionarioService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos funcionários.
 *
 * Encaminha as solicitações recebidas para a camada
 * Service, sem implementar regras de negócio.
 */
public class FuncionarioController {

    /**
     * Serviço responsável pelas operações
     * e regras de negócio dos funcionários.
     */
    private final FuncionarioService funcionarioService;

    /**
     * Construtor responsável por receber
     * o serviço de funcionários.
     *
     * @param funcionarioService serviço de funcionários
     */
    public FuncionarioController(
            FuncionarioService funcionarioService) {

        if (funcionarioService == null) {
            throw new IllegalArgumentException(
                    "O serviço de funcionários não pode ser nulo."
            );
        }

        this.funcionarioService = funcionarioService;
    }

    /**
     * Solicita o cadastro de um funcionário.
     *
     * @param funcionario funcionário que será cadastrado
     * @return true caso o cadastro seja realizado
     */
    public boolean cadastrarFuncionario(Funcionario funcionario) {

        return funcionarioService.cadastrarFuncionario(funcionario);
    }

    /**
     * Solicita a listagem dos funcionários.
     *
     * @return lista de funcionários cadastrados
     */
    public List<Funcionario> listarFuncionarios() {

        return funcionarioService.listarFuncionarios();
    }

    /**
     * Solicita a atualização de um funcionário.
     *
     * @param funcionario funcionário com os dados atualizados
     */
    public void alterarFuncionario(Funcionario funcionario) {

        funcionarioService.alterarFuncionario(funcionario);
    }

    /**
     * Solicita a exclusão de um funcionário.
     *
     * @param id identificador do funcionário
     */
    public void excluirFuncionario(int id) {

        funcionarioService.excluirFuncionario(id);
    }

    /**
     * Solicita o filtro de funcionários pelo ID.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de funcionários encontrados
     */
    public List<Funcionario> filtrarFuncionarios(String filtro) {

        return funcionarioService.filtrarFuncionarios(filtro);
    }

    /**
     * Solicita a contagem de funcionários por cargo.
     *
     * @param cargo nome do cargo
     * @return quantidade de funcionários encontrados
     */
    public int contarFuncionariosPorCargo(String cargo) {

        return funcionarioService.contarFuncionariosPorCargo(cargo);
    }

    /**
     * Solicita a contagem total de funcionários.
     *
     * @return total de funcionários cadastrados
     */
    public int contarFuncionarios() {

        return funcionarioService.contarFuncionarios();
    }

    /**
     * Solicita a busca de um funcionário pelo ID.
     *
     * @param id identificador do funcionário
     * @return funcionário encontrado ou null
     */
    public Funcionario buscarFuncionarioPorId(int id) {

        return funcionarioService.buscarFuncionarioPorId(id);
    }
}
