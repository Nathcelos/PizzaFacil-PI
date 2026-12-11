
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.AtualizacaoEstoque;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de atualizações
 * de estoque.
 *
 * Utiliza uma lista para armazenar temporariamente
 * as movimentações cadastradas no sistema.
 */
public class AtualizacaoEstoqueRepositoryMemoria
        implements AtualizacaoEstoqueRepository {

    private final List<AtualizacaoEstoque> atualizacoes =
            new ArrayList<>();

    private int proximoId = 1;

    /**
     * Cadastra uma nova atualização de estoque.
     *
     * @param atualizacao objeto contendo os dados da atualização
     * @return true se o cadastro for realizado
     */
    @Override
    public boolean cadastrarAtualizacao(
            AtualizacaoEstoque atualizacao) {

        AtualizacaoEstoque nova = copiarAtualizacao(atualizacao);

        nova.setId(proximoId++);

        atualizacoes.add(nova);

        atualizacao.setId(nova.getId());

        return true;
    }

    /**
     * Retorna todas as atualizações cadastradas.
     *
     * @return lista contendo cópias das atualizações
     */
    @Override
    public List<AtualizacaoEstoque> listarAtualizacoes() {

        List<AtualizacaoEstoque> lista = new ArrayList<>();

        for (AtualizacaoEstoque atualizacao : atualizacoes) {
            lista.add(copiarAtualizacao(atualizacao));
        }

        return lista;
    }

    /**
     * Altera os dados de uma atualização cadastrada.
     *
     * @param atualizacao objeto contendo os novos dados
     * @return true se a atualização for realizada
     */
    @Override
    public boolean alterarAtualizacao(
            AtualizacaoEstoque atualizacao) {

        for (int i = 0; i < atualizacoes.size(); i++) {

            if (atualizacoes.get(i).getId()
                    == atualizacao.getId()) {

                atualizacoes.set(
                        i,
                        copiarAtualizacao(atualizacao)
                );

                return true;
            }
        }

        return false;
    }

    /**
     * Exclui uma atualização pelo seu identificador.
     *
     * @param id identificador da atualização
     * @return true se a exclusão for realizada
     */
    @Override
    public boolean excluirAtualizacao(int id) {

        for (int i = 0; i < atualizacoes.size(); i++) {

            if (atualizacoes.get(i).getId() == id) {
                atualizacoes.remove(i);
                return true;
            }
        }

        return false;
    }

    /**
     * Cria uma cópia de uma atualização de estoque.
     *
     * @param original objeto que será copiado
     * @return cópia da atualização
     */
    private AtualizacaoEstoque copiarAtualizacao(
            AtualizacaoEstoque original) {

        AtualizacaoEstoque copia = new AtualizacaoEstoque();

        copia.setId(original.getId());
        copia.setIdEstoque(original.getIdEstoque());
        copia.setQuantidade(original.getQuantidade());
        copia.setData(original.getData());
        copia.setTipo(original.getTipo());

        return copia;
    }
}
