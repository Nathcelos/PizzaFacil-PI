
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Estoque;
import br.com.nathalia.projpizzaria2.repository.EstoqueRepositoryMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstoqueServiceTest {

    private EstoqueService service;

    @BeforeEach
    void setUp() {
        service = new EstoqueService(
                new EstoqueRepositoryMemoria()
        );
    }

    private Estoque criarEstoque(String nome, int quantidade,
            String validade) {

        Estoque estoque = new Estoque();
        estoque.setNome(nome);
        estoque.setQuantidade(quantidade);
        estoque.setValidade(validade);
        estoque.setFornecedor("Fornecedor Teste");
        estoque.setCategoria("Ingrediente");

        return estoque;
    }

    @Test
    void deveContarItensComEstoqueBaixo() {

        service.cadastrarEstoque(
                criarEstoque("Queijo", 5, "2027-12-31")
        );

        service.cadastrarEstoque(
                criarEstoque("Calabresa", 6, "2027-12-31")
        );

        service.cadastrarEstoque(
                criarEstoque("Tomate", 0, "2027-12-31")
        );

        int total = service.contarEstoqueBaixo();

        assertEquals(2, total);

        System.out.println(
                "OK - Estoque baixo: esperado 2 | obtido " + total
        );
    }

    @Test
    void naoDeveCadastrarEstoqueComQuantidadeNegativa() {

        Estoque estoque = criarEstoque(
                "Queijo", -5, "2027-12-31"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrarEstoque(estoque)
        );

        System.out.println(
                "OK - Validação de quantidade: sistema rejeitou valor negativo."
        );
    }

    @Test
    void naoDeveCadastrarEstoqueComValidadeInvalida() {

        Estoque estoque = criarEstoque(
                "Calabresa", 10, "31/12/2027"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrarEstoque(estoque)
        );

        System.out.println(
                "OK - Validação de validade: sistema rejeitou data inválida."
        );
    }
}
