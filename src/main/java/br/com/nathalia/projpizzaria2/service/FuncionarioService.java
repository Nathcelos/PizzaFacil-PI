
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Cargo;
import br.com.nathalia.projpizzaria2.model.Funcionario;
import br.com.nathalia.projpizzaria2.repository.CargoRepository;
import br.com.nathalia.projpizzaria2.repository.FuncionarioRepository;
import br.com.nathalia.projpizzaria2.repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos funcionários.
 *
 * Realiza validações dos dados, verifica os vínculos
 * com usuários e cargos e coordena as operações
 * disponibilizadas pelo repositório.
 */
public class FuncionarioService {

    /**
     * Repositório responsável pelo armazenamento
     * dos funcionários.
     */
    private final FuncionarioRepository funcionarioRepository;

    /**
     * Repositório responsável pela consulta dos cargos.
     */
    private final CargoRepository cargoRepository;

    /**
     * Repositório responsável pela consulta dos usuários.
     */
    private final UsuarioRepository usuarioRepository;

    /**
     * Construtor responsável por receber
     * as dependências necessárias.
     *
     * @param funcionarioRepository repositório de funcionários
     * @param cargoRepository repositório de cargos
     * @param usuarioRepository repositório de usuários
     */
    public FuncionarioService(
            FuncionarioRepository funcionarioRepository,
            CargoRepository cargoRepository,
            UsuarioRepository usuarioRepository) {

        if (funcionarioRepository == null
                || cargoRepository == null
                || usuarioRepository == null) {

            throw new IllegalArgumentException(
                    "Os repositórios não podem ser nulos."
            );
        }

        this.funcionarioRepository = funcionarioRepository;
        this.cargoRepository = cargoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Realiza o cadastro de um funcionário.
     *
     * Verifica os dados obrigatórios e a existência
     * do usuário e do cargo vinculados.
     *
     * @param funcionario objeto contendo os dados
     * do funcionário
     * @return true caso o cadastro seja realizado
     */
    public boolean cadastrarFuncionario(Funcionario funcionario) {

        validarFuncionario(funcionario);

        validarVinculos(funcionario);

        preencherNomeCargo(funcionario);

        return funcionarioRepository.cadastrar(funcionario);
    }

    /**
     * Retorna todos os funcionários cadastrados.
     *
     * Preenche o nome do cargo de cada funcionário
     * utilizando o repositório de cargos.
     *
     * @return lista de funcionários
     */
    public List<Funcionario> listarFuncionarios() {

        List<Funcionario> funcionarios =
                funcionarioRepository.listarTodos();

        preencherNomeCargoLista(funcionarios);

        return funcionarios;
    }

    /**
     * Atualiza os dados de um funcionário.
     *
     * Verifica se o funcionário existe antes
     * de realizar a atualização.
     *
     * @param funcionario objeto contendo os novos dados
     */
    public void alterarFuncionario(Funcionario funcionario) {

        validarFuncionario(funcionario);

        if (funcionario.getId() <= 0) {
            throw new IllegalArgumentException(
                    "O ID do funcionário deve ser válido."
            );
        }

        if (funcionarioRepository.buscarPorId(
                funcionario.getId()) == null) {

            throw new IllegalArgumentException(
                    "Funcionário não encontrado."
            );
        }

        validarVinculos(funcionario);

        preencherNomeCargo(funcionario);

        funcionarioRepository.atualizar(funcionario);
    }

    /**
     * Remove um funcionário pelo identificador.
     *
     * Verifica se o funcionário existe antes
     * de realizar a exclusão.
     *
     * @param id identificador do funcionário
     */
    public void excluirFuncionario(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do funcionário deve ser válido."
            );
        }

        if (funcionarioRepository.buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "Funcionário não encontrado."
            );
        }

        funcionarioRepository.excluir(id);
    }

    /**
     * Filtra funcionários utilizando parte do ID.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de funcionários encontrados
     */
    public List<Funcionario> filtrarFuncionarios(String filtro) {

        if (filtro == null || filtro.trim().isEmpty()) {
            return listarFuncionarios();
        }

        List<Funcionario> funcionarios =
                funcionarioRepository.filtrar(filtro.trim());

        preencherNomeCargoLista(funcionarios);

        return funcionarios;
    }

    /**
     * Retorna a quantidade de funcionários
     * cadastrados em determinado cargo.
     *
     * @param cargo nome do cargo utilizado na busca
     * @return quantidade de funcionários encontrados
     */
    public int contarFuncionariosPorCargo(String cargo) {

        if (cargo == null || cargo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome do cargo é obrigatório."
            );
        }

        return funcionarioRepository.contarPorCargo(cargo.trim());
    }

    /**
     * Retorna a quantidade total de funcionários.
     *
     * @return total de funcionários cadastrados
     */
    public int contarFuncionarios() {

        return funcionarioRepository.contar();
    }

    /**
     * Busca um funcionário pelo identificador.
     *
     * Preenche o nome do cargo antes de retornar
     * o funcionário encontrado.
     *
     * @param id identificador do funcionário
     * @return funcionário encontrado ou null
     */
    public Funcionario buscarFuncionarioPorId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do funcionário deve ser válido."
            );
        }

        Funcionario funcionario =
                funcionarioRepository.buscarPorId(id);

        if (funcionario != null) {
            preencherNomeCargo(funcionario);
        }

        return funcionario;
    }

    /**
     * Valida os dados obrigatórios do funcionário.
     *
     * @param funcionario funcionário que será validado
     */
    private void validarFuncionario(Funcionario funcionario) {

        if (funcionario == null) {
            throw new IllegalArgumentException(
                    "O funcionário não pode ser nulo."
            );
        }

        if (funcionario.getNome() == null
                || funcionario.getNome().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O nome do funcionário é obrigatório."
            );
        }

        if (funcionario.getTelefone() == null
                || funcionario.getTelefone().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O telefone do funcionário é obrigatório."
            );
        }

        if (funcionario.getDataContratacao() == null
                || funcionario.getDataContratacao().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "A data de contratação é obrigatória."
            );
        }

        if (funcionario.getIdUsuario() <= 0) {
            throw new IllegalArgumentException(
                    "O usuário vinculado deve ser válido."
            );
        }

        if (funcionario.getIdCargo() <= 0) {
            throw new IllegalArgumentException(
                    "O cargo vinculado deve ser válido."
            );
        }

        funcionario.setNome(funcionario.getNome().trim());
        funcionario.setTelefone(funcionario.getTelefone().trim());
        funcionario.setDataContratacao(
                funcionario.getDataContratacao().trim()
        );
    }

    /**
     * Verifica se o usuário e o cargo vinculados
     * ao funcionário estão cadastrados.
     *
     * @param funcionario funcionário que terá os vínculos verificados
     */
    private void validarVinculos(Funcionario funcionario) {

        if (usuarioRepository.buscarPorId(
                funcionario.getIdUsuario()) == null) {

            throw new IllegalArgumentException(
                    "O usuário informado não está cadastrado."
            );
        }

        if (buscarCargoPorId(funcionario.getIdCargo()) == null) {

            throw new IllegalArgumentException(
                    "O cargo informado não está cadastrado."
            );
        }
    }

    /**
     * Busca um cargo pelo identificador.
     *
     * @param id identificador do cargo
     * @return cargo encontrado ou null
     */
    private Cargo buscarCargoPorId(int id) {

        for (Cargo cargo : cargoRepository.listarTodos()) {

            if (cargo.getId() == id) {
                return cargo;
            }
        }

        return null;
    }

    /**
     * Preenche o nome do cargo do funcionário.
     *
     * @param funcionario funcionário que receberá o nome do cargo
     */
    private void preencherNomeCargo(Funcionario funcionario) {

        Cargo cargo = buscarCargoPorId(funcionario.getIdCargo());

        if (cargo != null) {
            funcionario.setCargo(cargo.getNome());
        }
    }

    /**
     * Preenche o nome do cargo de todos os funcionários
     * de uma lista.
     *
     * @param funcionarios lista de funcionários
     */
    private void preencherNomeCargoLista(
            List<Funcionario> funcionarios) {

        for (Funcionario funcionario : funcionarios) {
            preencherNomeCargo(funcionario);
        }
    }
}
