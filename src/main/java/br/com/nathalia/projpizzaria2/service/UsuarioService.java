
package br.com.nathalia.projpizzaria2.service;

import br.com.nathalia.projpizzaria2.model.Usuario;
import br.com.nathalia.projpizzaria2.repository.UsuarioRepository;
import java.util.List;

/**
 * Classe responsável por implementar as regras
 * de negócio relacionadas aos usuários.
 *
 * Realiza validações e coordena as operações
 * de cadastro, listagem, atualização, remoção,
 * busca e autenticação dos usuários.
 */
public class UsuarioService {

    /**
     * Repositório responsável pelo armazenamento
     * e recuperação dos usuários.
     */
    private final UsuarioRepository repository;


    /**
     * Construtor responsável por inicializar
     * o serviço com o repositório de usuários.
     *
     * @param repository repositório utilizado
     * para armazenar e consultar os usuários
     */
    public UsuarioService(UsuarioRepository repository) {

        if (repository == null) {
            throw new IllegalArgumentException(
                    "O repositório de usuários é obrigatório."
            );
        }

        this.repository = repository;
    }


    /**
     * Realiza o cadastro de um novo usuário
     * após validar suas informações.
     *
     * Verifica se o login informado já está cadastrado.
     *
     * @param usuario objeto contendo os dados do usuário
     * @return identificador gerado para o usuário cadastrado
     */
    public int cadastrarUsuario(Usuario usuario) {

        validarUsuario(usuario);

        usuario.setLogin(usuario.getLogin().trim());

        if (repository.buscarPorLogin(usuario.getLogin()) != null) {
            throw new IllegalArgumentException(
                    "Este login já está cadastrado."
            );
        }

        return repository.cadastrar(usuario);
    }


    /**
     * Retorna todos os usuários cadastrados.
     *
     * @return lista contendo os usuários cadastrados
     */
    public List<Usuario> listarUsuarios() {
        return repository.listarTodos();
    }


    /**
     * Atualiza os dados de um usuário cadastrado.
     *
     * Verifica se o usuário existe e se o novo login
     * não pertence a outro usuário.
     *
     * @param usuario objeto contendo os novos dados
     */
    public void alterarUsuario(Usuario usuario) {

        validarUsuario(usuario);
        validarId(usuario.getId());

        Usuario existente = repository.buscarPorId(usuario.getId());

        if (existente == null) {
            throw new IllegalArgumentException(
                    "Usuário não encontrado."
            );
        }

        usuario.setLogin(usuario.getLogin().trim());

        Usuario usuarioComMesmoLogin =
                repository.buscarPorLogin(usuario.getLogin());

        if (usuarioComMesmoLogin != null
                && usuarioComMesmoLogin.getId() != usuario.getId()) {

            throw new IllegalArgumentException(
                    "Este login já pertence a outro usuário."
            );
        }

        repository.atualizar(usuario);
    }


    /**
     * Remove um usuário cadastrado.
     *
     * Verifica se o usuário existe antes da remoção.
     *
     * @param id identificador do usuário
     */
    public void excluirUsuario(int id) {

        validarId(id);

        if (repository.buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "Usuário não encontrado."
            );
        }

        repository.excluir(id);
    }


    /**
     * Busca um usuário pelo identificador informado.
     *
     * @param id identificador do usuário
     * @return usuário encontrado ou null caso não exista
     */
    public Usuario buscarUsuarioPorId(int id) {

        validarId(id);

        return repository.buscarPorId(id);
    }


    /**
     * Realiza a autenticação do usuário
     * utilizando o login e a senha informados.
     *
     * @param login login informado
     * @param senha senha informada
     * @return usuário autenticado ou null caso
     * as credenciais sejam inválidas
     */
    public Usuario autenticarUsuario(String login, String senha) {

        if (login == null || login.trim().isEmpty()
                || senha == null || senha.isEmpty()) {

            return null;
        }

        return repository.autenticar(login.trim(), senha);
    }


    /**
     * Valida as informações obrigatórias
     * de um usuário antes do cadastro ou alteração.
     *
     * @param usuario objeto contendo os dados do usuário
     */
    private void validarUsuario(Usuario usuario) {

        if (usuario == null) {
            throw new IllegalArgumentException(
                    "O usuário não pode ser nulo."
            );
        }

        if (usuario.getLogin() == null
                || usuario.getLogin().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "O login do usuário é obrigatório."
            );
        }

        if (usuario.getSenha() == null
                || usuario.getSenha().isEmpty()) {

            throw new IllegalArgumentException(
                    "A senha do usuário é obrigatória."
            );
        }
    }


    /**
     * Valida o identificador informado.
     *
     * @param id identificador do usuário
     */
    private void validarId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID do usuário deve ser positivo."
            );
        }
    }
}
