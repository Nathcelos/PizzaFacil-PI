
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Relatorio;
import br.com.nathalia.projpizzaria2.repository.RelatorioRepositoryMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RelatorioServiceTest {

    private RelatorioService service;

    @BeforeEach
    void setUp() {
        service = new RelatorioService(
                new RelatorioRepositoryMemoria()
        );
    }

    @Test
    void deveCadastrarRelatorioComDataAtual() {

        Relatorio relatorio = new Relatorio();
        relatorio.setTipo("Vendas");
        relatorio.setPeriodoInicio(LocalDate.of(2026, 12, 1));
        relatorio.setPeriodoFinal(LocalDate.of(2026, 12, 14));

        boolean resultado = service.cadastrarRelatorio(relatorio);

        assertTrue(resultado);
        assertEquals(LocalDate.now(), relatorio.getDataGeracao());
        assertEquals(1, relatorio.getId());

        System.out.println(
                "OK - Cadastro de relatório: cadastrado com sucesso e data de geração atual."
        );
    }

    @Test
    void naoDeveCadastrarRelatorioComPeriodoInvertido() {

        Relatorio relatorio = new Relatorio();
        relatorio.setTipo("Vendas");
        relatorio.setPeriodoInicio(LocalDate.of(2026, 12, 14));
        relatorio.setPeriodoFinal(LocalDate.of(2026, 12, 1));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrarRelatorio(relatorio)
        );

        System.out.println(
                "OK - Validação de período: sistema rejeitou datas invertidas."
        );
    }

    @Test
    void naoDeveBuscarRelatorioComIdInvalido() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.buscarPorId(0)
        );

        System.out.println(
                "OK - Busca de relatório: sistema rejeitou identificador inválido."
        );
    }
}
