package fje.edu.daw2.projectespring.controladors;

import fje.edu.daw2.projectespring.models.PeliculaMongo;
import fje.edu.daw2.projectespring.repositoris.PeliculasRepositori;
import fje.edu.daw2.projectespring.serveis.PeliculasMongoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class peliculasController {
    @Autowired
    private PeliculasRepositori pr;
    @Autowired
    private PeliculasMongoService peliculasMongoService;


    @PostMapping("/guardarPelicula")
    public String guardarPelicula(@ModelAttribute PeliculaMongo pelicula,
                                  HttpSession session,
                                  Model model){
        Object idSesion = session.getAttribute("id");
        if (idSesion == null) {
            return "redirect:/peliculasError.html";
        }

        String id = String.valueOf(idSesion);

        pelicula.setUsuarioId(id);
        pr.save(pelicula);
        return "redirect:/misPeliculas";
    }

    @GetMapping("/misPeliculas")
    public String misPeliculas(HttpSession session, Model model){
        Object idSesion = session.getAttribute("id");
        if (idSesion == null) {
            return "redirect:/peliculasError.html";
        }

        String id = String.valueOf(idSesion);

        List<PeliculaMongo> peliculas =
                peliculasMongoService.findByUsuarioId(id);

        model.addAttribute("misPeliculas", peliculas);

        return "misPeliculas";
    }
}
