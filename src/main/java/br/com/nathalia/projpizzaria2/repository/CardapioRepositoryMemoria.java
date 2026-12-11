
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de cardápio.
 *
 * Utiliza uma lista para armazenar os produtos
 * durante a execução do sistema, sem necessidade
 * de conexão com banco de dados.
 */
public class CardapioRepositoryMemoria
        implements CardapioRepository {

    /**
     * Lista responsável por armazenar
     * os itens cadastrados no cardápio.
     */
    private final List<Cardapio> cardapios =
            new ArrayList<>();

    /**
     * Contador utilizado para gerar
     * automaticamente os identificadores.
     */
    private int proximoId = 1;

    /**
     * Realiza o cadastro de um item no cardápio.
     *
     * @param cardapio objeto contendo os dados do produto
     */
    @Override
    public void cadastrar(Cardapio cardapio) {

        cardapio.setId(proximoId++);

        cardapios.add(cardapio);
    }

    /**
     * Retorna todos os itens cadastrados.
     *
     * @return cópia da lista de itens do cardápio
     */
    @Override
    public List<Cardapio> listarTodos() {

        return new ArrayList<>(cardapios);
    }

    /**
     * Atualiza os dados de um item existente.
     *
     * @param cardapio objeto contendo os novos dados
     */
    @Override
    public void atualizar(Cardapio cardapio) {

        for (int i = 0; i < cardapios.size(); i++) {

            if (cardapios.get(i).getId() == cardapio.getId()) {

                cardapios.set(i, cardapio);
                return;
            }
        }
    }

    /**
     * Remove um item do cardápio pelo identificador.
     *
     * @param id identificador do produto
     */
    @Override
    public void excluir(int id) {

        cardapios.removeIf(
                cardapio -> cardapio.getId() == id
        );
    }

    /**
     * Busca itens do cardápio pelo nome.
     *
     * A pesquisa não diferencia letras maiúsculas
     * e minúsculas e permite correspondências parciais.
     *
     * @param nome nome ou parte do nome do produto
     * @return lista de itens encontrados
     */
    @Override
    public List<Cardapio> filtrarPorNome(String nome) {

        List<Cardapio> resultado = new ArrayList<>();

        if (nome == null) {
            return resultado;
        }

        String filtro = nome.trim().toLowerCase();

        for (Cardapio cardapio : cardapios) {

            if (cardapio.getNome() != null
                    && cardapio.getNome().toLowerCase()
                            .contains(filtro)) {

                resultado.add(cardapio);
            }
        }

        return resultado;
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
    @Override
    public List<Cardapio> filtrarPorCategoria(String categoria) {

        if (categoria == null) {
            return new ArrayList<>();
        }

        if (categoria.equalsIgnoreCase("todas")) {
            return listarTodos();
        }

        List<Cardapio> resultado = new ArrayList<>();

        for (Cardapio cardapio : cardapios) {

            if (cardapio.getCategoria() != null
                    && cardapio.getCategoria().equalsIgnoreCase(
                            categoria.trim())) {

                resultado.add(cardapio);
            }
        }

        return resultado;
    }

    /**
     * Retorna a quantidade total de itens cadastrados.
     *
     * @return total de itens do cardápio
     */
    @Override
    public int contar() {

        return cardapios.size();
    }
}
