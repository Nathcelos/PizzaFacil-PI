
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Caixa;
import br.com.nathalia.projpizzaria2.repository.CaixaRepository;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos registros de caixa.
 *
 * Realiza validações dos dados e encaminha
 * as operações para o repositório.
 */
public class CaixaService {

    private final CaixaRepository caixaRepository;

    /**
     * Construtor que recebe o repositório de caixa.
     *
     * @param caixaRepository repositório responsável pelos registros
     */
    public CaixaService(CaixaRepository caixaRepository) {
        this.caixaRepository = caixaRepository;
    }

    /**
     * Cadastra um novo registro de caixa.
     *
     * @param caixa objeto contendo os dados do caixa
     * @return true se o cadastro for realizado
     */
    public boolean cadastrarCaixa(Caixa caixa) {

        validarCaixa(caixa);

        return caixaRepository.cadastrarCaixa(caixa);
    }

    /**
     * Retorna todos os registros de caixa cadastrados.
     *
     * @return lista de registros de caixa
     */
    public List<Caixa> listarCaixa() {

        return caixaRepository.listarCaixa();
    }

    /**
     * Altera os dados de um registro de caixa.
     *
     * @param caixa objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    public boolean alterarCaixa(Caixa caixa) {

        if (caixa == null || caixa.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Registro de caixa inválido."
            );
        }

        validarCaixa(caixa);

        return caixaRepository.alterarCaixa(caixa);
    }

    /**
     * Exclui um registro de caixa pelo identificador.
     *
     * @param id identificador do caixa
     * @return true se a exclusão for realizada
     */
    public boolean excluirCaixa(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Identificador do caixa inválido."
            );
        }

        return caixaRepository.excluirCaixa(id);
    }

    /**
     * Valida os dados de um registro de caixa.
     *
     * @param caixa objeto que será validado
     */
    private void validarCaixa(Caixa caixa) {

        if (caixa == null) {
            throw new IllegalArgumentException(
                    "O registro de caixa não pode ser nulo."
            );
        }

        if (caixa.getData() == null) {
            throw new IllegalArgumentException(
                    "Informe a data do caixa."
            );
        }

        if (!valorValido(caixa.getTotalVendas())
                || caixa.getTotalVendas() < 0) {

            throw new IllegalArgumentException(
                    "O total de vendas deve ser um valor válido e não negativo."
            );
        }

        if (!valorValido(caixa.getTotalGasto())
                || caixa.getTotalGasto() < 0) {

            throw new IllegalArgumentException(
                    "O total de gastos deve ser um valor válido e não negativo."
            );
        }

        if (!valorValido(caixa.getSaldoFinal())) {
            throw new IllegalArgumentException(
                    "O saldo final deve ser um valor válido."
            );
        }
    }

    /**
     * Verifica se um valor numérico é finito.
     *
     * @param valor número que será verificado
     * @return true se o valor for válido
     */
    private boolean valorValido(double valor) {

        return !Double.isNaN(valor)
                && !Double.isInfinite(valor);
    }
}
