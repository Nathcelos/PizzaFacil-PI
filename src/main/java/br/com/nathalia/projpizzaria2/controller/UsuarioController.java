
package br.com.nathalia.projpizzaria2.controller;

import br.com.nathalia.projpizzaria2.model.Usuario;
import br.com.nathalia.projpizzaria2.service.UsuarioService;
import java.util.List;

/**
 * Classe responsável por controlar as operações
 * relacionadas aos usuários do sistema.
 *
 * Recebe as solicitações e encaminha as operações
 * ao serviço responsável pelas regras de negócio.
 */
public class UsuarioController {

    /**
     * Serviço responsável pelas operações
     * e validações relacionadas aos usuários.
     */
    private final UsuarioService service;


    /**
     * Construtor responsável por inicializar
     * o controlador com o serviço de usuários.
     *
     * @param service serviço utilizado para
     * executar as operações relacionadas aos usuários
     */
    public UsuarioController(UsuarioService service) {

        if (service == null) {
            throw new IllegalArgumentException(
                    "O serviço de usuários é obrigatório."
            );
        }

        this.service = service;
    }


    /**
     * Encaminha a solicitação de cadastro
     * de um novo usuário ao serviço.
     *
     * @param usuario objeto contendo os dados do usuário
     * @return identificador gerado para o usuário cadastrado
     */
    public int cadastrar(Usuario usuario) {
        return service.cadastrarUsuario(usuario);
    }


    /**
     * Solicita ao serviço a listagem
     * de todos os usuários cadastrados.
     *
     * @return lista contendo os usuários cadastrados
     */
    public List<Usuario> listar() {
        return service.listarUsuarios();
    }


    /**
     * Encaminha a solicitação de atualização
     * dos dados de um usuário ao serviço.
     *
     * @param usuario objeto contendo os novos dados
     */
    public void atualizar(Usuario usuario) {
        service.alterarUsuario(usuario);
    }


    /**
     * Encaminha a solicitação de exclusão
     * de um usuário ao serviço.
     *
     * @param id identificador do usuário
     */
    public void excluir(int id) {
        service.excluirUsuario(id);
    }


    /**
     * Solicita ao serviço a busca de um usuário
     * pelo identificador informado.
     *
     * @param id identificador do usuário
     * @return usuário encontrado ou null caso não exista
     */
    public Usuario buscarPorId(int id) {
        return service.buscarUsuarioPorId(id);
    }


    /**
     * Encaminha a solicitação de autenticação
     * do usuário ao serviço.
     *
     * @param login login informado
     * @param senha senha informada
     * @return usuário autenticado ou null caso
     * as credenciais sejam inválidas
     */
    public Usuario autenticar(String login, String senha) {
        return service.autenticarUsuario(login, senha);
    }
}
