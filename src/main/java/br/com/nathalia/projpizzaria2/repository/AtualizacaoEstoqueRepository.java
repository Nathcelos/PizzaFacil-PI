
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.AtualizacaoEstoque;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de persistência das atualizações de estoque.
 *
 * Define os métodos necessários para cadastrar,
 * listar, alterar e excluir movimentações de estoque.
 */
public interface AtualizacaoEstoqueRepository {

    /**
     * Cadastra uma nova atualização de estoque.
     *
     * @param atualizacao objeto contendo os dados da atualização
     * @return true se o cadastro for realizado
     */
    boolean cadastrarAtualizacao(AtualizacaoEstoque atualizacao);

    /**
     * Retorna todas as atualizações de estoque cadastradas.
     *
     * @return lista de atualizações de estoque
     */
    List<AtualizacaoEstoque> listarAtualizacoes();

    /**
     * Altera os dados de uma atualização já cadastrada.
     *
     * @param atualizacao objeto contendo os novos dados
     * @return true se a atualização for realizada
     */
    boolean alterarAtualizacao(AtualizacaoEstoque atualizacao);

    /**
     * Exclui uma atualização de estoque pelo identificador.
     *
     * @param id identificador da atualização
     * @return true se a exclusão for realizada
     */
    boolean excluirAtualizacao(int id);
}
