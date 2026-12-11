
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Estoque;
import br.com.nathalia.projpizzaria2.service.EstoqueService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos itens do estoque.
 *
 * Encaminha as solicitações recebidas para a camada
 * Service, sem implementar regras de negócio.
 */
public class EstoqueController {

    /**
     * Serviço responsável pelas operações
     * e regras de negócio do estoque.
     */
    private final EstoqueService estoqueService;

    /**
     * Construtor responsável por receber
     * o serviço de estoque.
     *
     * @param estoqueService serviço de estoque
     */
    public EstoqueController(EstoqueService estoqueService) {

        if (estoqueService == null) {
            throw new IllegalArgumentException(
                    "O serviço de estoque não pode ser nulo."
            );
        }

        this.estoqueService = estoqueService;
    }

    /**
     * Solicita o cadastro de um item no estoque.
     *
     * @param estoque item que será cadastrado
     */
    public void cadastrarEstoque(Estoque estoque) {

        estoqueService.cadastrarEstoque(estoque);
    }

    /**
     * Solicita a listagem dos itens do estoque.
     *
     * @return lista de itens cadastrados
     */
    public List<Estoque> listarEstoque() {

        return estoqueService.listarEstoque();
    }

    /**
     * Solicita a atualização de todos os dados de um item.
     *
     * @param estoque item com os dados atualizados
     */
    public void atualizarEstoque(Estoque estoque) {

        estoqueService.atualizarEstoque(estoque);
    }

    /**
     * Solicita a atualização parcial de um item.
     *
     * Atualiza somente quantidade, validade e observação.
     *
     * @param estoque item contendo os dados atualizados
     */
    public void atualizarEstoque2(Estoque estoque) {

        estoqueService.atualizarEstoque2(estoque);
    }

    /**
     * Solicita a exclusão de um item do estoque.
     *
     * @param id identificador do item
     */
    public void excluirEstoque(int id) {

        estoqueService.excluirEstoque(id);
    }

    /**
     * Solicita a busca de um item pelo ID.
     *
     * @param id identificador do item
     * @return item encontrado ou null
     */
    public Estoque buscarEstoquePorId(int id) {

        return estoqueService.buscarEstoquePorId(id);
    }

    /**
     * Solicita o filtro de itens pelo ID.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista de itens encontrados
     */
    public List<Estoque> filtrar(String filtro) {

        return estoqueService.filtrar(filtro);
    }

    /**
     * Solicita a contagem total dos itens do estoque.
     *
     * @return total de itens cadastrados
     */
    public int contarEstoque() {

        return estoqueService.contarEstoque();
    }

    /**
     * Solicita a contagem de itens com estoque baixo.
     *
     * @return total de itens com quantidade menor ou igual a cinco
     */
    public int contarEstoqueBaixo() {

        return estoqueService.contarEstoqueBaixo();
    }

    /**
     * Solicita a contagem de itens próximos do vencimento.
     *
     * @return total de itens que vencem nos próximos sete dias
     */
    public int contarItensVencendo() {

        return estoqueService.contarItensVencendo();
    }

    /**
     * Solicita a listagem de produtos com estoque baixo.
     *
     * @return lista de produtos com estoque baixo
     */
    public List<Estoque> listarProdutosBaixoEstoque() {

        return estoqueService.listarProdutosBaixoEstoque();
    }
}
