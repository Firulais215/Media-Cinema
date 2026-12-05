package fje.edu.daw2.projectespring.controladors;

import fje.edu.daw2.projectespring.models.Usuario;
import fje.edu.daw2.projectespring.serveis.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UsuariosController {
    @Autowired
    private UsuarioService cs;

    @PostMapping("/accederUsuario")
    public String accederUsuario(
            @RequestParam String usuario,
            @RequestParam String password,
            HttpSession session,
            Model model) {

         Usuario user1 = cs.trobarPerUsuario(usuario);

        if (user1 != null) {

            if (user1.getPassword().equals(password)) {
                session.setAttribute("id", user1.getId());
                session.setAttribute("user", user1.getUsuario());
                return "redirect:/inicioUsuario";
            }
        }

        return "redirect:/errorLog.html";
    }

    @PostMapping("/crearUsuario")
    public String crearUsuario(
            @RequestParam String usuario,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        Usuario user1 = cs.afegirUsuario(usuario,password);

        if (user1 != null) {
            if (user1.getPassword().equals(password)) {
                session.setAttribute("id", user1.getId());
                session.setAttribute("user", user1.getUsuario());
                return "redirect:/inicioUsuario";
            }
        }

        return "redirect:/errorLog.html";
    }

    @GetMapping("/cerrarSesion")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/start.html";
    }
}
