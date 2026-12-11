
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import br.com.nathalia.projpizzaria2.service.CardapioService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos itens do cardápio.
 *
 * Encaminha as solicitações recebidas para a camada
 * Service, sem implementar regras de negócio.
 */
public class CardapioController {

    /**
     * Serviço responsável pelas operações
     * e regras de negócio do cardápio.
     */
    private final CardapioService cardapioService;

    /**
     * Construtor responsável por receber
     * o serviço de cardápio.
     *
     * @param cardapioService serviço de cardápio
     */
    public CardapioController(CardapioService cardapioService) {

        if (cardapioService == null) {
            throw new IllegalArgumentException(
                    "O serviço de cardápio não pode ser nulo."
            );
        }

        this.cardapioService = cardapioService;
    }

    /**
     * Solicita o cadastro de um item no cardápio.
     *
     * @param cardapio produto que será cadastrado
     */
    public void cadastrarCardapio(Cardapio cardapio) {

        cardapioService.cadastrarCardapio(cardapio);
    }

    /**
     * Solicita a listagem dos itens do cardápio.
     *
     * @return lista de produtos cadastrados
     */
    public List<Cardapio> listarCardapio() {

        return cardapioService.listarCardapio();
    }

    /**
     * Solicita a atualização de um item do cardápio.
     *
     * @param cardapio produto com os dados atualizados
     */
    public void alterarCardapio(Cardapio cardapio) {

        cardapioService.alterarCardapio(cardapio);
    }

    /**
     * Solicita a exclusão de um item do cardápio.
     *
     * @param id identificador do produto
     */
    public void excluirCardapio(int id) {

        cardapioService.excluirCardapio(id);
    }

    /**
     * Solicita o filtro de produtos pelo nome.
     *
     * @param nome nome ou parte do nome do produto
     * @return lista de produtos encontrados
     */
    public List<Cardapio> filtrarPorNome(String nome) {

        return cardapioService.filtrarPorNome(nome);
    }

    /**
     * Solicita o filtro de produtos pela categoria.
     *
     * @param categoria categoria utilizada no filtro
     * @return lista de produtos encontrados
     */
    public List<Cardapio> filtrarPorCategoria(String categoria) {

        return cardapioService.filtrarPorCategoria(categoria);
    }

    /**
     * Solicita a contagem total de produtos cadastrados.
     *
     * @return total de itens do cardápio
     */
    public int contarCardapio() {

        return cardapioService.contarCardapio();
    }
}
