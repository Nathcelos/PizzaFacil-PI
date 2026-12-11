
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Usuario;
import java.util.List;

/**
 * Interface responsável por definir as operações
 * de armazenamento relacionadas aos usuários.
 *
 * Estabelece um contrato para cadastro, listagem,
 * atualização, remoção, busca e autenticação.
 */
public interface UsuarioRepository {

    /**
     * Realiza o cadastro de um novo usuário.
     *
     * @param usuario objeto contendo os dados do usuário
     * @return identificador gerado para o usuário cadastrado
     */
    int cadastrar(Usuario usuario);

    /**
     * Retorna todos os usuários cadastrados.
     *
     * @return lista contendo os usuários cadastrados
     */
    List<Usuario> listarTodos();

    /**
     * Atualiza os dados de um usuário cadastrado.
     *
     * @param usuario objeto contendo os novos dados do usuário
     */
    void atualizar(Usuario usuario);

    /**
     * Remove um usuário utilizando seu identificador.
     *
     * @param id identificador do usuário
     */
    void excluir(int id);

    /**
     * Busca um usuário pelo identificador informado.
     *
     * @param id identificador do usuário
     * @return usuário encontrado ou null caso não exista
     */
    Usuario buscarPorId(int id);

    /**
     * Busca um usuário pelo login informado.
     *
     * @param login login utilizado pelo usuário
     * @return usuário encontrado ou null caso não exista
     */
    Usuario buscarPorLogin(String login);

    /**
     * Verifica as credenciais informadas
     * e realiza a autenticação do usuário.
     *
     * @param login login informado
     * @param senha senha informada
     * @return usuário autenticado ou null caso as credenciais sejam inválidas
     */
    Usuario autenticar(String login, String senha);
}
