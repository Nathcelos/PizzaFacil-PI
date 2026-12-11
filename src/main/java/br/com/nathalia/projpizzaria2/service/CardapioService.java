
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import br.com.nathalia.projpizzaria2.repository.CardapioRepository;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos itens do cardápio.
 *
 * Realiza validações dos dados e coordena
 * as operações disponibilizadas pelo repositório.
 */
public class CardapioService {

    /**
     * Repositório responsável pelo armazenamento
     * dos itens do cardápio.
     */
    private final CardapioRepository cardapioRepository;

    /**
     * Construtor responsável por receber
     * o repositório de cardápio.
     *
     * @param cardapioRepository repositório de cardápio
     */
    public CardapioService(CardapioRepository cardapioRepository) {

        if (cardapioRepository == null) {
            throw new IllegalArgumentException(
                    "O repositório de cardápio não pode ser nulo."
            );
        }

        this.cardapioRepository = cardapioRepository;
    }

    /**
     * Realiza o cadastro de um item no cardápio.
     *
     * Valida os dados antes de encaminhar
     * o cadastro ao repositório.
     *
     * @param cardapio objeto contendo os dados do produto
     */
    public void cadastrarCardapio(Cardapio cardapio) {

        validarCardapio(cardapio);

        cardapioRepository.cadastrar(cardapio);
    }

    /**
     * Retorna todos os itens cadastrados no cardápio.
     *
     * @return lista contendo os itens do cardápio
     */
    public List<Cardapio> listarCardapio() {

        return cardapioRepository.listarTodos();
    }

    /**
     * Atualiza os dados de um item do cardápio.
     *
     * Verifica se o item existe antes de realizar
     * a atualização.
     *
     * @param cardapio objeto contendo os novos dados
     */
    public void alterarCardapio(Cardapio cardapio) {

        validarCardapio(cardapio);

        if (cardapio.getId() <= 0) {
            throw new IllegalArgumentException(
                    "O ID do produto deve ser válido."
            );
        }

        if (buscarPorId(cardapio.getId()) == null) {
            throw new IllegalArgumentException(
                    "Produto não encontrado no cardápio."
            );
        }

        cardapioRepository.atualizar(cardapio);
    }

    /**
     * Remove um item do cardápio pelo identificador.
     *
     * Verifica se o produto existe antes de removê-lo.
     *
     * @param id identificador do produto
     */
    public void excluirCardapio(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do produto deve ser válido."
            );
        }

        if (buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "Produto não encontrado no cardápio."
            );
        }

        cardapioRepository.excluir(id);
    }

    /**
     * Filtra os itens do cardápio pelo nome.
     *
     * Permite pesquisas parciais.
     *
     * @param nome nome ou parte do nome do produto
     * @return lista de itens encontrados
     */
    public List<Cardapio> filtrarPorNome(String nome) {

        if (nome == null || nome.trim().isEmpty()) {
            return listarCardapio();
        }

        return cardapioRepository.filtrarPorNome(nome.trim());
    }

    /**
     * Filtra os itens do cardápio pela categoria.
     *
     * Quando a categoria for "todas",
     * retorna todos os itens cadastrados.
     *
     * @param categoria categoria utilizada no filtro
     * @return lista de itens encontrados
     */
    public List<Cardapio> filtrarPorCategoria(String categoria) {

        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A categoria deve ser informada."
            );
        }

        return cardapioRepository.filtrarPorCategoria(
                categoria.trim()
        );
    }

    /**
     * Retorna a quantidade total de itens cadastrados.
     *
     * @return total de itens do cardápio
     */
    public int contarCardapio() {

        return cardapioRepository.contar();
    }

    /**
     * Busca um item do cardápio pelo identificador.
     *
     * Método auxiliar utilizado nas validações
     * de atualização e exclusão.
     *
     * @param id identificador do produto
     * @return produto encontrado ou null
     */
    private Cardapio buscarPorId(int id) {

        for (Cardapio cardapio : cardapioRepository.listarTodos()) {

            if (cardapio.getId() == id) {
                return cardapio;
            }
        }

        return null;
    }

    /**
     * Valida os dados obrigatórios do item do cardápio.
     *
     * @param cardapio produto que será validado
     */
    private void validarCardapio(Cardapio cardapio) {

        if (cardapio == null) {
            throw new IllegalArgumentException(
                    "O item do cardápio não pode ser nulo."
            );
        }

        if (cardapio.getNome() == null
                || cardapio.getNome().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O nome do produto é obrigatório."
            );
        }

        if (cardapio.getDescricao() == null
                || cardapio.getDescricao().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "A descrição do produto é obrigatória."
            );
        }

        if (cardapio.getPreco() <= 0
                || Double.isNaN(cardapio.getPreco())
                || Double.isInfinite(cardapio.getPreco())) {

            throw new IllegalArgumentException(
                    "O preço do produto deve ser maior que zero."
            );
        }

        if (cardapio.getCategoria() == null
                || cardapio.getCategoria().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "A categoria do produto é obrigatória."
            );
        }

        cardapio.setNome(cardapio.getNome().trim());
        cardapio.setDescricao(cardapio.getDescricao().trim());
        cardapio.setCategoria(cardapio.getCategoria().trim());
    }
}
