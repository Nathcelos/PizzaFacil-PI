
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Estoque;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de estoque.
 *
 * Utiliza uma lista para armazenar os itens
 * durante a execução do sistema, sem necessidade
 * de conexão com banco de dados.
 */
public class EstoqueRepositoryMemoria implements EstoqueRepository {

    /**
     * Lista responsável por armazenar
     * os itens cadastrados no estoque.
     */
    private final List<Estoque> estoques = new ArrayList<>();

    /**
     * Contador utilizado para gerar
     * automaticamente os identificadores.
     */
    private int proximoId = 1;

    /**
     * Realiza o cadastro de um novo item.
     *
     * @param estoque objeto contendo os dados do item
     */
    @Override
    public void cadastrar(Estoque estoque) {

        estoque.setId(proximoId++);

        estoques.add(estoque);
    }

    /**
     * Retorna todos os itens cadastrados.
     *
     * @return cópia da lista de itens do estoque
     */
    @Override
    public List<Estoque> listarTodos() {

        return new ArrayList<>(estoques);
    }

    /**
     * Atualiza todos os dados de um item existente.
     *
     * @param estoque objeto contendo os novos dados
     */
    @Override
    public void atualizar(Estoque estoque) {

        for (int i = 0; i < estoques.size(); i++) {

            if (estoques.get(i).getId() == estoque.getId()) {

                estoques.set(i, estoque);
                return;
            }
        }
    }

    /**
     * Atualiza somente a quantidade, validade
     * e observação de um item existente.
     *
     * Os demais dados são preservados.
     *
     * @param estoque objeto contendo os dados atualizados
     */
    @Override
    public void atualizarParcial(Estoque estoque) {

        Estoque existente = buscarPorId(estoque.getId());

        if (existente != null) {

            existente.setQuantidade(estoque.getQuantidade());
            existente.setValidade(estoque.getValidade());
            existente.setObservacao(estoque.getObservacao());
        }
    }

    /**
     * Remove um item do estoque pelo identificador.
     *
     * @param id identificador do item
     */
    @Override
    public void excluir(int id) {

        estoques.removeIf(
                estoque -> estoque.getId() == id
        );
    }

    /**
     * Busca um item pelo identificador.
     *
     * @param id identificador do item
     * @return item encontrado ou null
     */
    @Override
    public Estoque buscarPorId(int id) {

        for (Estoque estoque : estoques) {

            if (estoque.getId() == id) {
                return estoque;
            }
        }

        return null;
    }

    /**
     * Filtra os itens utilizando parte do ID.
     *
     * @param filtro texto utilizado na pesquisa
     * @return lista contendo os itens encontrados
     */
    @Override
    public List<Estoque> filtrar(String filtro) {

        List<Estoque> resultado = new ArrayList<>();

        if (filtro == null) {
            return resultado;
        }

        String texto = filtro.trim();

        for (Estoque estoque : estoques) {

            String id = String.valueOf(estoque.getId());

            if (id.contains(texto)) {
                resultado.add(estoque);
            }
        }

        return resultado;
    }

    /**
     * Retorna a quantidade total de itens cadastrados.
     *
     * @return total de itens do estoque
     */
    @Override
    public int contar() {

        return estoques.size();
    }

    /**
     * Conta os itens que possuem quantidade
     * menor ou igual a cinco.
     *
     * @return total de itens com estoque baixo
     */
    @Override
    public int contarEstoqueBaixo() {

        int total = 0;

        for (Estoque estoque : estoques) {

            if (estoque.getQuantidade() <= 5) {
                total++;
            }
        }

        return total;
    }

    /**
     * Conta os itens que vencem nos próximos sete dias.
     *
     * Considera a data atual e os sete dias seguintes,
     * incluindo as duas datas.
     *
     * @return total de itens próximos do vencimento
     */
    @Override
    public int contarItensVencendo() {

        int total = 0;

        LocalDate hoje = LocalDate.now();
        LocalDate limite = hoje.plusDays(7);

        for (Estoque estoque : estoques) {

            if (estoque.getValidade() == null
                    || estoque.getValidade().trim().isEmpty()) {
                continue;
            }

            try {

                LocalDate validade =
                        LocalDate.parse(estoque.getValidade());

                if (!validade.isBefore(hoje)
                        && !validade.isAfter(limite)) {

                    total++;
                }

            } catch (java.time.format.DateTimeParseException erro) {

                // Datas inválidas não são consideradas na contagem.
            }
        }

        return total;
    }

    /**
     * Lista os produtos com quantidade
     * menor ou igual a cinco.
     *
     * @return lista contendo os produtos com estoque baixo
     */
    @Override
    public List<Estoque> listarProdutosBaixoEstoque() {

        List<Estoque> resultado = new ArrayList<>();

        for (Estoque estoque : estoques) {

            if (estoque.getQuantidade() <= 5) {
                resultado.add(estoque);
            }
        }

        return resultado;
    }
}
