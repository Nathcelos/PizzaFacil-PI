
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Cargo;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por armazenar temporariamente
 * os cargos cadastrados no sistema.
 *
 * Utiliza uma lista em memória para realizar
 * as operações de armazenamento e consulta,
 * sem necessidade de conexão com banco de dados.
 */
public class CargoRepositoryMemoria implements CargoRepository {

    /**
     * Lista utilizada para armazenar
     * os cargos cadastrados.
     */
    private final List<Cargo> cargos = new ArrayList<>();

    /**
     * Identificador utilizado para gerar
     * automaticamente o ID dos novos cargos.
     */
    private int proximoId = 1;


    /**
     * Realiza o cadastro de um novo cargo
     * na lista em memória.
     *
     * O identificador é gerado automaticamente
     * antes de adicionar o cargo à lista.
     *
     * @param cargo objeto contendo os dados do cargo
     */
    @Override
    public void cadastrar(Cargo cargo) {
        cargo.setId(proximoId++);
        cargos.add(cargo);
    }


    /**
     * Retorna todos os cargos armazenados
     * na lista em memória.
     *
     * @return lista contendo os cargos cadastrados
     */
    @Override
    public List<Cargo> listarTodos() {
        return new ArrayList<>(cargos);
    }
}
