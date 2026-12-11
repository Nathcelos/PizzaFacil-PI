
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Caixa;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória do repositório de caixa.
 *
 * Utiliza uma lista para armazenar temporariamente
 * os registros financeiros do sistema.
 */
public class CaixaRepositoryMemoria implements CaixaRepository {

    private final List<Caixa> caixas = new ArrayList<>();

    private int proximoId = 1;

    /**
     * Cadastra um novo registro de caixa.
     *
     * @param caixa objeto contendo os dados do caixa
     * @return true se o cadastro for realizado
     */
    @Override
    public boolean cadastrarCaixa(Caixa caixa) {

        Caixa novo = copiarCaixa(caixa);

        novo.setId(proximoId++);

        caixas.add(novo);

        caixa.setId(novo.getId());

        return true;
    }

    /**
     * Retorna todos os registros de caixa cadastrados.
     *
     * @return lista contendo cópias dos registros
     */
    @Override
    public List<Caixa> listarCaixa() {

        List<Caixa> lista = new ArrayList<>();

        for (Caixa caixa : caixas) {
            lista.add(copiarCaixa(caixa));
        }

        return lista;
    }

    /**
     * Altera os dados de um registro de caixa.
     *
     * @param caixa objeto contendo os novos dados
     * @return true se a alteração for realizada
     */
    @Override
    public boolean alterarCaixa(Caixa caixa) {

        for (int i = 0; i < caixas.size(); i++) {

            if (caixas.get(i).getId() == caixa.getId()) {

                caixas.set(i, copiarCaixa(caixa));

                return true;
            }
        }

        return false;
    }

    /**
     * Exclui um registro de caixa pelo identificador.
     *
     * @param id identificador do caixa
     * @return true se a exclusão for realizada
     */
    @Override
    public boolean excluirCaixa(int id) {

        for (int i = 0; i < caixas.size(); i++) {

            if (caixas.get(i).getId() == id) {
                caixas.remove(i);
                return true;
            }
        }

        return false;
    }

    /**
     * Cria uma cópia de um registro de caixa.
     *
     * @param original registro que será copiado
     * @return cópia do registro
     */
    private Caixa copiarCaixa(Caixa original) {

        Caixa copia = new Caixa();

        copia.setId(original.getId());
        copia.setData(original.getData());
        copia.setTotalVendas(original.getTotalVendas());
        copia.setTotalGasto(original.getTotalGasto());
        copia.setSaldoFinal(original.getSaldoFinal());

        return copia;
    }
}

