
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.AtualizacaoEstoque;
import br.com.nathalia.projpizzaria2.repository.AtualizacaoEstoqueRepository;
import br.com.nathalia.projpizzaria2.repository.EstoqueRepository;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas às atualizações de estoque.
 *
 * Realiza validações dos dados e encaminha
 * as operações para o repositório.
 */
public class AtualizacaoEstoqueService {

    private final AtualizacaoEstoqueRepository atualizacaoRepository;
    private final EstoqueRepository estoqueRepository;

    /**
     * Construtor que recebe as dependências necessárias.
     *
     * @param atualizacaoRepository repositório de atualizações
     * @param estoqueRepository repositório de estoque
     */
    public AtualizacaoEstoqueService(
            AtualizacaoEstoqueRepository atualizacaoRepository,
            EstoqueRepository estoqueRepository) {

        this.atualizacaoRepository = atualizacaoRepository;
        this.estoqueRepository = estoqueRepository;
    }

    /**
     * Cadastra uma nova atualização de estoque.
     *
     * @param atualizacao objeto contendo os dados da movimentação
     * @return true se o cadastro for realizado
     */
    public boolean cadastrarAtualizacao(
            AtualizacaoEstoque atualizacao) {

        validarAtualizacao(atualizacao);

        return atualizacaoRepository.cadastrarAtualizacao(
                atualizacao
        );
    }

    /**
     * Retorna todas as atualizações cadastradas.
     *
     * @return lista de atualizações
     */
    public List<AtualizacaoEstoque> listarAtualizacoes() {

        return atualizacaoRepository.listarAtualizacoes();
    }

    /**
     * Altera uma atualização de estoque existente.
     *
     * @param atualizacao objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    public boolean alterarAtualizacao(
            AtualizacaoEstoque atualizacao) {

        if (atualizacao == null || atualizacao.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Atualização de estoque inválida."
            );
        }

        validarAtualizacao(atualizacao);

        return atualizacaoRepository.alterarAtualizacao(
                atualizacao
        );
    }

    /**
     * Exclui uma atualização de estoque pelo identificador.
     *
     * @param id identificador da atualização
     * @return true se a exclusão for realizada
     */
    public boolean excluirAtualizacao(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Identificador da atualização inválido."
            );
        }

        return atualizacaoRepository.excluirAtualizacao(id);
    }

    /**
     * Valida os dados de uma atualização de estoque.
     *
     * @param atualizacao objeto que será validado
     */
    private void validarAtualizacao(
            AtualizacaoEstoque atualizacao) {

        if (atualizacao == null) {
            throw new IllegalArgumentException(
                    "A atualização de estoque não pode ser nula."
            );
        }

        if (atualizacao.getIdEstoque() <= 0) {
            throw new IllegalArgumentException(
                    "Selecione um produto válido do estoque."
            );
        }

        if (estoqueRepository.buscarPorId(
                atualizacao.getIdEstoque()) == null) {

            throw new IllegalArgumentException(
                    "O produto informado não foi encontrado no estoque."
            );
        }

        if (atualizacao.getQuantidade() <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero."
            );
        }

        if (atualizacao.getData() == null) {
            throw new IllegalArgumentException(
                    "Informe a data da atualização."
            );
        }

        if (atualizacao.getTipo() == null
                || atualizacao.getTipo().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o tipo da movimentação."
            );
        }
    }
}

