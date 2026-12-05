package fje.edu.daw2.projectespring.controladors;

import fje.edu.daw2.projectespring.models.respuestaPelicula;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;


@Controller
public class inicioController {
    private final String api_key = "TU_API_KEY_AQUI";
    private final String url = "http://www.omdbapi.com/?";
    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/buscarPelicula")
    public String buscarPeli(@RequestParam(defaultValue = "", required = false) String pelicula,
                             HttpSession session,
                             Model model) {
            String requestUrl = url + "s=" + pelicula + "&apikey=" + api_key;

           respuestaPelicula respuesta = restTemplate.getForObject(requestUrl,respuestaPelicula.class);

            model.addAttribute("peliculas", respuesta.getSearch());

        return "buscarPelicula";
    }

    @GetMapping("/inicioUsuario")
    public String usuario(HttpSession session, Model model) {
        Object user = session.getAttribute("user");
        Object id = session.getAttribute("id");
        if (user == null || id == null) {
            return "redirect:/errorLog.html";
        }

        model.addAttribute("usuario", user);
        return "inicioUsuario";
    }

    @GetMapping("/")
    public String Iniciar(){
        return "redirect:/start.html";
    }
}
