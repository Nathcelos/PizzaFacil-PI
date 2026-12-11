
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Cargo;
import br.com.nathalia.projpizzaria2.service.CargoService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos cargos do sistema.
 *
 * Recebe as solicitações e encaminha as operações
 * ao serviço responsável pelas regras de negócio.
 */
public class CargoController {

    /**
     * Serviço responsável pelas operações
     * e validações relacionadas aos cargos.
     */
    private final CargoService service;


    /**
     * Construtor responsável por inicializar
     * o controlador com o serviço de cargos.
     *
     * @param service serviço utilizado para
     * executar as operações relacionadas aos cargos
     */
    public CargoController(CargoService service) {

        if (service == null) {
            throw new IllegalArgumentException(
                    "O serviço de cargos é obrigatório."
            );
        }

        this.service = service;
    }


    /**
     * Encaminha a solicitação de cadastro
     * de um novo cargo ao serviço.
     *
     * @param cargo objeto contendo os dados do cargo
     */
    public void cadastrar(Cargo cargo) {
        service.cadastrarCargo(cargo);
    }


    /**
     * Solicita ao serviço a listagem
     * de todos os cargos cadastrados.
     *
     * @return lista contendo os cargos cadastrados
     */
    public List<Cargo> listar() {
        return service.listarCargos();
    }
}
