
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Relatorio;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de persistência dos relatórios do sistema.
 *
 * Define os métodos necessários para cadastrar,
 * listar, buscar, alterar e excluir relatórios.
 */
public interface RelatorioRepository {

    /**
     * Cadastra um novo relatório.
     *
     * @param relatorio objeto contendo os dados do relatório
     * @return true se o cadastro for realizado
     */
    boolean cadastrarRelatorio(Relatorio relatorio);

    /**
     * Retorna todos os relatórios cadastrados.
     *
     * @return lista de relatórios
     */
    List<Relatorio> listarRelatorios();

    /**
     * Busca um relatório pelo seu identificador.
     *
     * @param id identificador do relatório
     * @return relatório encontrado ou null
     */
    Relatorio buscarPorId(int id);

    /**
     * Altera os dados de um relatório cadastrado.
     *
     * @param relatorio objeto contendo os dados atualizados
     * @return true se a alteração for realizada
     */
    boolean alterarRelatorio(Relatorio relatorio);

    /**
     * Exclui um relatório pelo seu identificador.
     *
     * @param id identificador do relatório
     * @return true se a exclusão for realizada
     */
    boolean excluirRelatorio(int id);
}
