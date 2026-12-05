package fje.edu.daw2.projectespring.serveis;

import fje.edu.daw2.projectespring.models.PeliculaMongo;
import fje.edu.daw2.projectespring.repositoris.PeliculasRepositori;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PeliculasMongoService {
    @Autowired
    private PeliculasRepositori pr;

    public List<PeliculaMongo> trobarTots() {
        var it = pr.findAll();
        var pelicula = new ArrayList<PeliculaMongo>();
        it.forEach(pelicula::add);
        return pelicula;
    }

    public Long comptar() {
        return pr.count();
    }

    public void modificarPerId(String peliculaId) {
        pr.deleteById(peliculaId);
    }

    public PeliculaMongo trobarPerId(String id){
        return pr.findById(id).get();
    }

    public PeliculaMongo trobarPerTitle(String Title) {
        return pr.findByTitle(Title);
    }

    public List<PeliculaMongo> findByUsuarioId(String userId){
        return pr.findByUsuarioId(userId);
    }


    public void afegirPelicula(String id, String title, String year, String imdbID, String type, String poster, String userId) {
        var u1 = new PeliculaMongo(id,title, year,imdbID,type,poster,userId);
        pr.save(u1);
    }
    public void afegirPelicula(PeliculaMongo u){
        pr.save(u);
    }
}
