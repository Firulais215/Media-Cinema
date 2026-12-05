package fje.edu.daw2.projectespring.repositoris;

import fje.edu.daw2.projectespring.models.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioRepositori extends CrudRepository<Usuario, String> {
    Usuario findByUsuario(String usuario);
}
