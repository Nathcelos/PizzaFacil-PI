
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Cargo;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de armazenamento relacionadas aos cargos.
 *
 * Estabelece um contrato para o cadastro e a
 * listagem dos cargos disponíveis no sistema.
 */
public interface CargoRepository {

    /**
     * Realiza o cadastro de um novo cargo.
     *
     * @param cargo objeto contendo os dados do cargo
     */
    void cadastrar(Cargo cargo);

    /**
     * Retorna todos os cargos cadastrados.
     *
     * @return lista contendo os cargos cadastrados
     */
    List<Cargo> listarTodos();
}
