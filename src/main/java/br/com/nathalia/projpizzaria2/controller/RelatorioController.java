
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Relatorio;
import br.com.nathalia.projpizzaria2.service.RelatorioService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos relatórios do sistema.
 *
 * Encaminha as solicitações para a camada Service.
 */
public class RelatorioController {

    private final RelatorioService service;

    /**
     * Construtor que recebe o serviço de relatórios.
     *
     * @param service serviço responsável pelos relatórios
     */
    public RelatorioController(RelatorioService service) {
        this.service = service;
    }

    /**
     * Cadastra um novo relatório.
     *
     * @param relatorio objeto contendo os dados do relatório
     * @return true se o cadastro for realizado
     */
    public boolean cadastrarRelatorio(Relatorio relatorio) {
        return service.cadastrarRelatorio(relatorio);
    }

    /**
     * Lista todos os relatórios cadastrados.
     *
     * @return lista de relatórios
     */
    public List<Relatorio> listarRelatorios() {
        return service.listarRelatorios();
    }

    /**
     * Busca um relatório pelo identificador.
     *
     * @param id identificador do relatório
     * @return relatório encontrado ou null
     */
    public Relatorio buscarPorId(int id) {
        return service.buscarPorId(id);
    }

    /**
     * Altera os dados de um relatório cadastrado.
     *
     * @param relatorio objeto contendo os dados atualizados
     * @return true se a alteração for realizada
     */
    public boolean alterarRelatorio(Relatorio relatorio) {
        return service.alterarRelatorio(relatorio);
    }

    /**
     * Exclui um relatório pelo identificador.
     *
     * @param id identificador do relatório
     * @return true se a exclusão for realizada
     */
    public boolean excluirRelatorio(int id) {
        return service.excluirRelatorio(id);
    }
}
