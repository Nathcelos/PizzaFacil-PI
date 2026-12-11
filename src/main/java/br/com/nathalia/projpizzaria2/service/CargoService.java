
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Cargo;
import br.com.nathalia.projpizzaria2.repository.CargoRepository;
import java.util.List;

/**
 * Classe responsável por implementar as regras
 * de negócio relacionadas aos cargos.
 *
 * Realiza validações e coordena as operações
 * de cadastro e listagem dos cargos.
 */
public class CargoService {

    /**
     * Repositório responsável pelo armazenamento
     * e recuperação dos cargos.
     */
    private final CargoRepository repository;


    /**
     * Construtor responsável por inicializar
     * o serviço com o repositório de cargos.
     *
     * @param repository repositório utilizado
     * para armazenar e consultar os cargos
     */
    public CargoService(CargoRepository repository) {

        if (repository == null) {
            throw new IllegalArgumentException(
                    "O repositório de cargos é obrigatório."
            );
        }

        this.repository = repository;
    }


    /**
     * Realiza o cadastro de um novo cargo
     * após validar suas informações.
     *
     * @param cargo objeto contendo os dados do cargo
     */
    public void cadastrarCargo(Cargo cargo) {
        validarCargo(cargo);
        repository.cadastrar(cargo);
    }


    /**
     * Retorna todos os cargos cadastrados.
     *
     * @return lista contendo os cargos cadastrados
     */
    public List<Cargo> listarCargos() {
        return repository.listarTodos();
    }


    /**
     * Valida as informações obrigatórias
     * de um cargo antes do cadastro.
     *
     * @param cargo objeto contendo os dados do cargo
     */
    private void validarCargo(Cargo cargo) {

        if (cargo == null) {
            throw new IllegalArgumentException(
                    "O cargo não pode ser nulo."
            );
        }

        if (cargo.getNome() == null
                || cargo.getNome().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O nome do cargo é obrigatório."
            );
        }
    }
}
