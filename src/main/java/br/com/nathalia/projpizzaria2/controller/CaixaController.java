
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Caixa;
import br.com.nathalia.projpizzaria2.service.CaixaService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos registros de caixa.
 *
 * Encaminha as solicitações para a camada Service.
 */
public class CaixaController {

    private final CaixaService service;

    /**
     * Construtor que recebe o serviço de caixa.
     *
     * @param service serviço responsável pelas operações
     */
    public CaixaController(CaixaService service) {
        this.service = service;
    }

    /**
     * Cadastra um novo registro de caixa.
     *
     * @param caixa objeto contendo os dados do caixa
     * @return true se o cadastro for realizado
     */
    public boolean cadastrarCaixa(Caixa caixa) {
        return service.cadastrarCaixa(caixa);
    }

    /**
     * Lista todos os registros de caixa.
     *
     * @return lista de registros
     */
    public List<Caixa> listarCaixa() {
        return service.listarCaixa();
    }

    /**
     * Altera um registro de caixa existente.
     *
     * @param caixa objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    public boolean alterarCaixa(Caixa caixa) {
        return service.alterarCaixa(caixa);
    }

    /**
     * Exclui um registro de caixa pelo identificador.
     *
     * @param id identificador do caixa
     * @return true se a exclusão for realizada
     */
    public boolean excluirCaixa(int id) {
        return service.excluirCaixa(id);
    }
}
