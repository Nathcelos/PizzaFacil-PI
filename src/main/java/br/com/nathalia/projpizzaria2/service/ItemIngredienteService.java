
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Cardapio;
import br.com.nathalia.projpizzaria2.model.Estoque;
import br.com.nathalia.projpizzaria2.model.ItemIngrediente;
import br.com.nathalia.projpizzaria2.repository.CardapioRepository;
import br.com.nathalia.projpizzaria2.repository.EstoqueRepository;
import br.com.nathalia.projpizzaria2.repository.ItemIngredienteRepository;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos itens ingredientes.
 *
 * Realiza validações dos dados e verifica
 * os vínculos entre os produtos do cardápio
 * e os ingredientes cadastrados no estoque.
 */
public class ItemIngredienteService {

    /**
     * Repositório responsável pelo armazenamento
     * dos itens ingredientes.
     */
    private final ItemIngredienteRepository itemIngredienteRepository;

    /**
     * Repositório responsável pela consulta
     * dos produtos do cardápio.
     */
    private final CardapioRepository cardapioRepository;

    /**
     * Repositório responsável pela consulta
     * dos itens do estoque.
     */
    private final EstoqueRepository estoqueRepository;

    /**
     * Construtor responsável por receber
     * os repositórios necessários.
     *
     * @param itemIngredienteRepository repositório de itens ingredientes
     * @param cardapioRepository repositório de cardápio
     * @param estoqueRepository repositório de estoque
     */
    public ItemIngredienteService(
            ItemIngredienteRepository itemIngredienteRepository,
            CardapioRepository cardapioRepository,
            EstoqueRepository estoqueRepository) {

        if (itemIngredienteRepository == null
                || cardapioRepository == null
                || estoqueRepository == null) {

            throw new IllegalArgumentException(
                    "Os repositórios não podem ser nulos."
            );
        }

        this.itemIngredienteRepository = itemIngredienteRepository;
        this.cardapioRepository = cardapioRepository;
        this.estoqueRepository = estoqueRepository;
    }

    /**
     * Realiza o cadastro de um item ingrediente.
     *
     * Verifica os dados informados e a existência
     * do produto e do ingrediente vinculados.
     *
     * @param itemIngrediente objeto contendo os dados do vínculo
     */
    public void cadastrarItemIngrediente(
            ItemIngrediente itemIngrediente) {

        validarItemIngrediente(itemIngrediente);

        validarVinculos(itemIngrediente);

        itemIngredienteRepository.cadastrar(itemIngrediente);
    }

    /**
     * Retorna todos os vínculos cadastrados
     * entre os produtos e os ingredientes.
     *
     * @return lista contendo os itens ingredientes
     */
    public List<ItemIngrediente> listarItemIngrediente() {

        return itemIngredienteRepository.listarTodos();
    }

    /**
     * Atualiza os dados de um item ingrediente.
     *
     * Verifica se o vínculo existe e se os novos
     * dados possuem referências válidas.
     *
     * @param itemIngrediente objeto contendo os novos dados
     */
    public void alterarItemIngrediente(
            ItemIngrediente itemIngrediente) {

        validarItemIngrediente(itemIngrediente);

        validarId(itemIngrediente.getId());

        verificarExistencia(itemIngrediente.getId());

        validarVinculos(itemIngrediente);

        itemIngredienteRepository.atualizar(itemIngrediente);
    }

    /**
     * Remove um vínculo entre cardápio e estoque.
     *
     * Verifica se o vínculo existe antes de removê-lo.
     *
     * @param id identificador do item ingrediente
     */
    public void excluirItemIngrediente(int id) {

        validarId(id);

        verificarExistencia(id);

        itemIngredienteRepository.excluir(id);
    }

    /**
     * Busca um item ingrediente pelo identificador.
     *
     * Método auxiliar para consultas e validações.
     *
     * @param id identificador do item ingrediente
     * @return item ingrediente encontrado ou null
     */
    public ItemIngrediente buscarPorId(int id) {

        validarId(id);

        return itemIngredienteRepository.buscarPorId(id);
    }

    /**
     * Valida os dados obrigatórios do item ingrediente.
     *
     * @param itemIngrediente vínculo que será validado
     */
    private void validarItemIngrediente(
            ItemIngrediente itemIngrediente) {

        if (itemIngrediente == null) {
            throw new IllegalArgumentException(
                    "O item ingrediente não pode ser nulo."
            );
        }

        if (itemIngrediente.getIdCardapio() <= 0) {
            throw new IllegalArgumentException(
                    "O produto do cardápio deve ser informado."
            );
        }

        if (itemIngrediente.getIdEstoque() <= 0) {
            throw new IllegalArgumentException(
                    "O ingrediente do estoque deve ser informado."
            );
        }

        double quantidade = itemIngrediente.getQtdNecessaria();

        if (quantidade <= 0
                || Double.isNaN(quantidade)
                || Double.isInfinite(quantidade)) {

            throw new IllegalArgumentException(
                    "A quantidade necessária deve ser maior que zero."
            );
        }

        if (itemIngrediente.getMedida() == null
                || itemIngrediente.getMedida().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "A unidade de medida é obrigatória."
            );
        }

        itemIngrediente.setMedida(
                itemIngrediente.getMedida().trim()
        );
    }

    /**
     * Verifica se o produto do cardápio e o ingrediente
     * do estoque estão cadastrados.
     *
     * @param itemIngrediente vínculo que terá suas referências verificadas
     */
    private void validarVinculos(
            ItemIngrediente itemIngrediente) {

        if (!cardapioExiste(itemIngrediente.getIdCardapio())) {

            throw new IllegalArgumentException(
                    "O produto informado não está cadastrado no cardápio."
            );
        }

        Estoque estoque = estoqueRepository.buscarPorId(
                itemIngrediente.getIdEstoque()
        );

        if (estoque == null) {
            throw new IllegalArgumentException(
                    "O ingrediente informado não está cadastrado no estoque."
            );
        }
    }

    /**
     * Verifica se existe um produto com o ID informado
     * no cardápio.
     *
     * @param id identificador do produto
     * @return true caso o produto exista
     */
    private boolean cardapioExiste(int id) {

        for (Cardapio cardapio : cardapioRepository.listarTodos()) {

            if (cardapio.getId() == id) {
                return true;
            }
        }

        return false;
    }

    /**
     * Verifica se o vínculo está cadastrado.
     *
     * @param id identificador do item ingrediente
     */
    private void verificarExistencia(int id) {

        if (itemIngredienteRepository.buscarPorId(id) == null) {

            throw new IllegalArgumentException(
                    "Item ingrediente não encontrado."
            );
        }
    }

    /**
     * Valida o identificador do item ingrediente.
     *
     * @param id identificador que será validado
     */
    private void validarId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do item ingrediente deve ser válido."
            );
        }
    }
}
