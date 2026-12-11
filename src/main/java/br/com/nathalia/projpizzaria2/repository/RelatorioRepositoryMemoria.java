
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Relatorio;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de relatórios.
 *
 * Utiliza uma lista para armazenar temporariamente
 * os relatórios cadastrados no sistema.
 */
public class RelatorioRepositoryMemoria
        implements RelatorioRepository {

    private final List<Relatorio> relatorios = new ArrayList<>();

    private int proximoId = 1;

    /**
     * Cadastra um novo relatório.
     *
     * @param relatorio objeto contendo os dados do relatório
     * @return true se o cadastro for realizado
     */
    @Override
    public boolean cadastrarRelatorio(Relatorio relatorio) {

        Relatorio novo = copiarRelatorio(relatorio);

        novo.setId(proximoId++);

        relatorios.add(novo);

        relatorio.setId(novo.getId());

        return true;
    }

    /**
     * Retorna todos os relatórios cadastrados.
     *
     * @return lista contendo cópias dos relatórios
     */
    @Override
    public List<Relatorio> listarRelatorios() {

        List<Relatorio> lista = new ArrayList<>();

        for (Relatorio relatorio : relatorios) {
            lista.add(copiarRelatorio(relatorio));
        }

        return lista;
    }

    /**
     * Busca um relatório pelo seu identificador.
     *
     * @param id identificador do relatório
     * @return cópia do relatório encontrado ou null
     */
    @Override
    public Relatorio buscarPorId(int id) {

        for (Relatorio relatorio : relatorios) {

            if (relatorio.getId() == id) {
                return copiarRelatorio(relatorio);
            }
        }

        return null;
    }

    /**
     * Altera os dados de um relatório cadastrado.
     *
     * @param relatorio objeto contendo os dados atualizados
     * @return true se a alteração for realizada
     */
    @Override
    public boolean alterarRelatorio(Relatorio relatorio) {

        for (int i = 0; i < relatorios.size(); i++) {

            if (relatorios.get(i).getId() == relatorio.getId()) {

                Relatorio atualizado = copiarRelatorio(relatorio);

                relatorios.set(i, atualizado);

                return true;
            }
        }

        return false;
    }

    /**
     * Exclui um relatório pelo seu identificador.
     *
     * @param id identificador do relatório
     * @return true se a exclusão for realizada
     */
    @Override
    public boolean excluirRelatorio(int id) {

        for (int i = 0; i < relatorios.size(); i++) {

            if (relatorios.get(i).getId() == id) {
                relatorios.remove(i);
                return true;
            }
        }

        return false;
    }

    /**
     * Cria uma cópia de um relatório.
     *
     * @param original relatório que será copiado
     * @return cópia do relatório
     */
    private Relatorio copiarRelatorio(Relatorio original) {

        Relatorio copia = new Relatorio();

        copia.setId(original.getId());
        copia.setTipo(original.getTipo());
        copia.setDataGeracao(original.getDataGeracao());
        copia.setPeriodoInicio(original.getPeriodoInicio());
        copia.setPeriodoFinal(original.getPeriodoFinal());

        return copia;
    }
}
