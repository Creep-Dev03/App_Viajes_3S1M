package service;

import java.util.ArrayList;
import java.util.List;
import model.Usuario;

public class UsuarioService {
    private List<Usuario> usuarios;

    public UsuarioService() {
        this.usuarios = new ArrayList<>();
    }

    public void registrarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }
        if (buscarPorId(usuario.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un usuario con el ID: " + usuario.getId());
        }
        usuarios.add(usuario);
    }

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