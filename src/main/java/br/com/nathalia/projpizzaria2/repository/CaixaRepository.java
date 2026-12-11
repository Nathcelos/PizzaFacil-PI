
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Caixa;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de persistência dos registros de caixa.
 *
 * Define os métodos necessários para cadastrar,
 * listar, alterar e excluir registros financeiros.
 */
public interface CaixaRepository {

    /**
     * Cadastra um novo registro de caixa.
     *
     * @param caixa objeto contendo os dados do caixa
     * @return true se o cadastro for realizado
     */
    boolean cadastrarCaixa(Caixa caixa);

    /**
     * Retorna todos os registros de caixa cadastrados.
     *
     * @return lista de registros de caixa
     */
    List<Caixa> listarCaixa();

    /**
     * Altera os dados de um registro de caixa.
     *
     * @param caixa objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    boolean alterarCaixa(Caixa caixa);

    /**
     * Exclui um registro de caixa pelo identificador.
     *
     * @param id identificador do caixa
     * @return true se a exclusão for realizada
     */
    boolean excluirCaixa(int id);
}
