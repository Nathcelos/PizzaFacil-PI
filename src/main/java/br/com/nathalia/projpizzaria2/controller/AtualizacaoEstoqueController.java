
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.AtualizacaoEstoque;
import br.com.nathalia.projpizzaria2.service.AtualizacaoEstoqueService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas às atualizações de estoque.
 *
 * Encaminha as solicitações para a camada Service.
 */
public class AtualizacaoEstoqueController {

    private final AtualizacaoEstoqueService service;

    /**
     * Construtor que recebe o serviço de atualizações.
     *
     * @param service serviço responsável pelas atualizações
     */
    public AtualizacaoEstoqueController(
            AtualizacaoEstoqueService service) {

        this.service = service;
    }

    /**
     * Cadastra uma nova atualização de estoque.
     *
     * @param atualizacao objeto contendo os dados da atualização
     * @return true se o cadastro for realizado
     */
    public boolean cadastrarAtualizacao(
            AtualizacaoEstoque atualizacao) {

        return service.cadastrarAtualizacao(atualizacao);
    }

    /**
     * Lista todas as atualizações de estoque.
     *
     * @return lista de atualizações
     */
    public List<AtualizacaoEstoque> listarAtualizacoes() {

        return service.listarAtualizacoes();
    }

    /**
     * Altera uma atualização de estoque existente.
     *
     * @param atualizacao objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    public boolean alterarAtualizacao(
            AtualizacaoEstoque atualizacao) {

        return service.alterarAtualizacao(atualizacao);
    }

    /**
     * Exclui uma atualização de estoque.
     *
     * @param id identificador da atualização
     * @return true se a exclusão for realizada
     */
    public boolean excluirAtualizacao(int id) {

        return service.excluirAtualizacao(id);
    }
}
