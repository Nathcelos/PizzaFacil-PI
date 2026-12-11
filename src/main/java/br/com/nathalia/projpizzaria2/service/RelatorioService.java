
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Relatorio;
import br.com.nathalia.projpizzaria2.repository.RelatorioRepository;
import java.time.LocalDate;
import java.util.List;

/**
 * Classe responsável pelas regras de negócio
 * relacionadas aos relatórios do sistema.
 *
 * Realiza validações e encaminha as operações
 * para o repositório.
 */
public class RelatorioService {

    private final RelatorioRepository relatorioRepository;

    /**
     * Construtor que recebe o repositório de relatórios.
     *
     * @param relatorioRepository repositório de relatórios
     */
    public RelatorioService(
            RelatorioRepository relatorioRepository) {

        this.relatorioRepository = relatorioRepository;
    }

    /**
     * Cadastra um novo relatório.
     *
     * @param relatorio objeto contendo os dados do relatório
     * @return true se o cadastro for realizado
     */
    public boolean cadastrarRelatorio(Relatorio relatorio) {

        validarRelatorio(relatorio);

        if (relatorio.getDataGeracao() == null) {
            relatorio.setDataGeracao(LocalDate.now());
        }

        return relatorioRepository.cadastrarRelatorio(relatorio);
    }

    /**
     * Retorna todos os relatórios cadastrados.
     *
     * @return lista de relatórios
     */
    public List<Relatorio> listarRelatorios() {

        return relatorioRepository.listarRelatorios();
    }

    /**
     * Busca um relatório pelo seu identificador.
     *
     * @param id identificador do relatório
     * @return relatório encontrado ou null
     */
    public Relatorio buscarPorId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Identificador do relatório inválido."
            );
        }

        return relatorioRepository.buscarPorId(id);
    }

    /**
     * Altera os dados de um relatório cadastrado.
     *
     * @param relatorio objeto contendo os dados atualizados
     * @return true se a alteração for realizada
     */
    public boolean alterarRelatorio(Relatorio relatorio) {

        if (relatorio == null) {
            throw new IllegalArgumentException(
                    "O relatório não pode ser nulo."
            );
        }

        if (relatorio.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Identificador do relatório inválido."
            );
        }

        if (relatorioRepository.buscarPorId(relatorio.getId()) == null) {
            return false;
        }

        validarRelatorio(relatorio);

        return relatorioRepository.alterarRelatorio(relatorio);
    }

    /**
     * Exclui um relatório pelo seu identificador.
     *
     * @param id identificador do relatório
     * @return true se a exclusão for realizada
     */
    public boolean excluirRelatorio(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Identificador do relatório inválido."
            );
        }

        return relatorioRepository.excluirRelatorio(id);
    }

    /**
     * Valida os dados de um relatório.
     *
     * @param relatorio objeto que será validado
     */
    private void validarRelatorio(Relatorio relatorio) {

        if (relatorio == null) {
            throw new IllegalArgumentException(
                    "O relatório não pode ser nulo."
            );
        }

        if (relatorio.getTipo() == null
                || relatorio.getTipo().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o tipo do relatório."
            );
        }

        if (relatorio.getPeriodoInicio() == null) {
            throw new IllegalArgumentException(
                    "Informe a data inicial do período."
            );
        }

        if (relatorio.getPeriodoFinal() == null) {
            throw new IllegalArgumentException(
                    "Informe a data final do período."
            );
        }

        if (relatorio.getPeriodoInicio().isAfter(
                relatorio.getPeriodoFinal())) {

            throw new IllegalArgumentException(
                    "A data inicial não pode ser posterior à data final."
            );
        }
    }
}
