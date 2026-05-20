package programacionIV.ejercicio6.store;

import programacionIV.ejercicio6.model.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UsuarioStore {

    private List<Usuario> usuarios = new ArrayList<>();
    private long contadorId = 1;

    public UsuarioStore() {

        List<String> rolesAdmin = new ArrayList<>();
        rolesAdmin.add("ROLE_ADMIN");

        Usuario admin = new Usuario(
                contadorId++,
                "admin",
                "admin123",
                "admin@turnos.com",
                rolesAdmin
        );

        usuarios.add(admin);

        List<String> rolesMedico = new ArrayList<>();
        rolesMedico.add("ROLE_MEDICO");

        Usuario medico = new Usuario(
                contadorId++,
                "dra_garcia",
                "medico123",
                "garcia@turnos.com",
                rolesMedico
        );

        usuarios.add(medico);
    }

    public void guardar(Usuario usuario) {
        usuario.setId(contadorId++);
        usuarios.add(usuario);
    }

    public Usuario buscarPorUsername(String username) {

        for (Usuario u : usuarios) {

            if (u.getUsername().equals(username)) {
                return u;
            }
        }

        return null;
    }

    public boolean existeUsername(String username) {

        for (Usuario u : usuarios) {

            if (u.getUsername().equals(username)) {
                return true;
            }
        }

        return false;
    }

    public boolean existeEmail(String email) {

        for (Usuario u : usuarios) {

            if (u.getEmail().equals(email)) {
                return true;
            }
        }

        return false;
    }

    public List<Usuario> obtenerTodos() {
        return usuarios;
    }
}