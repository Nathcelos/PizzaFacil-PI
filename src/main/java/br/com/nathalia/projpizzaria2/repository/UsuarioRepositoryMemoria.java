
package br.com.nathalia.projpizzaria2.repository;

import br.com.nathalia.projpizzaria2.model.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por armazenar temporariamente
 * os usuários cadastrados no sistema.
 *
 * Utiliza uma lista em memória para realizar
 * as operações de armazenamento, consulta,
 * atualização, remoção e autenticação,
 * sem necessidade de conexão com banco de dados.
 */
public class UsuarioRepositoryMemoria implements UsuarioRepository {

    /**
     * Lista utilizada para armazenar
     * os usuários cadastrados.
     */
    private final List<Usuario> usuarios = new ArrayList<>();

    /**
     * Identificador utilizado para gerar
     * automaticamente o ID dos novos usuários.
     */
    private int proximoId = 1;


    /**
     * Realiza o cadastro de um novo usuário
     * na lista em memória.
     *
     * O identificador é gerado automaticamente
     * antes de adicionar o usuário à lista.
     *
     * @param usuario objeto contendo os dados do usuário
     * @return identificador gerado para o usuário cadastrado
     */
    @Override
    public int cadastrar(Usuario usuario) {
        usuario.setId(proximoId++);
        usuarios.add(copiarUsuario(usuario));

        return usuario.getId();
    }


    /**
     * Retorna todos os usuários armazenados
     * na lista em memória.
     *
     * @return lista contendo cópias dos usuários cadastrados
     */
    @Override
    public List<Usuario> listarTodos() {
        List<Usuario> resultado = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            resultado.add(copiarUsuario(usuario));
        }

        return resultado;
    }


    /**
     * Atualiza os dados de um usuário
     * utilizando seu identificador.
     *
     * @param usuario objeto contendo os novos dados do usuário
     */
    @Override
    public void atualizar(Usuario usuario) {
        for (int i = 0; i < usuarios.size(); i++) {

            if (usuarios.get(i).getId() == usuario.getId()) {
                usuarios.set(i, copiarUsuario(usuario));
                return;
            }
        }
    }


    /**
     * Remove um usuário da lista em memória
     * utilizando seu identificador.
     *
     * @param id identificador do usuário
     */
    @Override
    public void excluir(int id) {
        usuarios.removeIf(usuario -> usuario.getId() == id);
    }


    /**
     * Busca um usuário pelo identificador informado.
     *
     * @param id identificador do usuário
     * @return cópia do usuário encontrado ou null caso não exista
     */
    @Override
    public Usuario buscarPorId(int id) {
        for (Usuario usuario : usuarios) {

            if (usuario.getId() == id) {
                return copiarUsuario(usuario);
            }
        }

        return null;
    }


    /**
     * Busca um usuário pelo login informado.
     *
     * @param login login utilizado pelo usuário
     * @return cópia do usuário encontrado ou null caso não exista
     */
    @Override
    public Usuario buscarPorLogin(String login) {
        for (Usuario usuario : usuarios) {

            if (usuario.getLogin().equals(login)) {
                return copiarUsuario(usuario);
            }
        }

        return null;
    }


    /**
     * Verifica o login e a senha informados
     * para realizar a autenticação do usuário.
     *
     * @param login login informado
     * @param senha senha informada
     * @return cópia do usuário autenticado ou null
     * caso as credenciais sejam inválidas
     */
    @Override
    public Usuario autenticar(String login, String senha) {
        for (Usuario usuario : usuarios) {

            if (usuario.getLogin().equals(login)
                    && usuario.getSenha().equals(senha)) {

                return copiarUsuario(usuario);
            }
        }

        return null;
    }


    /**
     * Cria uma cópia de um usuário,
     * preservando todos os seus atributos.
     *
     * @param usuario usuário que será copiado
     * @return novo objeto contendo os mesmos dados
     */
    private Usuario copiarUsuario(Usuario usuario) {

        Usuario copia = new Usuario();

        copia.setId(usuario.getId());
        copia.setLogin(usuario.getLogin());
        copia.setSenha(usuario.getSenha());
        copia.setIdCargo(usuario.getIdCargo());
        copia.setNomeFuncionario(usuario.getNomeFuncionario());
        copia.setIdFuncionario(usuario.getIdFuncionario());

        return copia;
    }
}
