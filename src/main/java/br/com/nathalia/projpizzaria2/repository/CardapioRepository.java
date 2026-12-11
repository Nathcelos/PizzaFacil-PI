
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import java.util.List;

/**
 * Interface responsável por definir
 * as operações de armazenamento dos itens do cardápio.
 *
 * Define os métodos necessários para cadastro,
 * listagem, atualização, remoção, filtros
 * e contagem dos produtos.
 */
public interface CardapioRepository {

    /**
     * Realiza o cadastro de um item no cardápio.
     *
     * @param cardapio objeto contendo os dados do produto
     */
    void cadastrar(Cardapio cardapio);

    /**
     * Retorna todos os itens cadastrados no cardápio.
     *
     * @return lista contendo os itens do cardápio
     */
    List<Cardapio> listarTodos();

    /**
     * Atualiza os dados de um item do cardápio.
     *
     * @param cardapio objeto contendo os novos dados
     */
    void atualizar(Cardapio cardapio);

    /**
     * Remove um item do cardápio pelo identificador.
     *
     * @param id identificador do produto
     */
    void excluir(int id);

    /**
     * Busca itens do cardápio pelo nome.
     *
     * Permite pesquisas parciais do nome do produto.
     *
     * @param nome nome ou parte do nome do produto
     * @return lista de itens encontrados
     */
    List<Cardapio> filtrarPorNome(String nome);

    /**
     * Filtra os itens do cardápio pela categoria.
     *
     * Quando a categoria informada for "todas",
     * retorna todos os itens cadastrados.
     *
     * @param categoria categoria utilizada no filtro
     * @return lista de itens encontrados
     */
    List<Cardapio> filtrarPorCategoria(String categoria);

    /**
     * Retorna a quantidade total de itens cadastrados.
     *
     * @return total de itens do cardápio
     */
    int contar();
}
