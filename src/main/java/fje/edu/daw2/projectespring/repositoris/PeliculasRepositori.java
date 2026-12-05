package fje.edu.daw2.projectespring.repositoris;

import fje.edu.daw2.projectespring.models.PeliculaMongo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PeliculasRepositori extends CrudRepository<PeliculaMongo, String> {
    PeliculaMongo findByTitle(String title);
    List<PeliculaMongo> findByUsuarioId(String usuarioId);
}
