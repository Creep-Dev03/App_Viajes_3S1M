package service;

/**
 * Administra el padron dinamico de pasajeros mediante un ArrayList,
 * permitiendo su alta sin duplicados, busqueda por identificador y listado general.
 */

import java.util.ArrayList;
import java.util.List;
import model.Usuario;

public class UsuarioService {
    private List<Usuario> usuarios;

    public UsuarioService() {
        this.usuarios = new ArrayList<>();
    }

    /**
     * Registra un nuevo pasajero validando que no sea nulo y que su ID sea unico.
     * @param usuario Instancia de Usuario a registrar en el sistema.
     */
    public void registrarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }
        if (buscarPorId(usuario.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un usuario con el ID: " + usuario.getId());
        }
        usuarios.add(usuario);
    }

    /**
     * Localiza un usuario registrado mediante su identificador numerico.
     * @param id Identificador unico del pasajero.
     * @return El objeto Usuario correspondiente, o null si no se encuentra.
     */
    public Usuario buscarPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    public boolean existeUsuario(int id) {
        return buscarPorId(id) != null;
    }

    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }
}