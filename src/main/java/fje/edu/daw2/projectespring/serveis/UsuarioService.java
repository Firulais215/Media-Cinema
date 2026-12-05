package fje.edu.daw2.projectespring.serveis;

import fje.edu.daw2.projectespring.models.Usuario;
import fje.edu.daw2.projectespring.repositoris.UsuarioRepositori;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepositori cr;

    public List<Usuario> trobarTots() {
        var it = cr.findAll();
        var usuario = new ArrayList<Usuario>();
        it.forEach(usuario::add); //equivalent a it.forEach(e -> usuaris.add(e));
        return usuario;
    }

    public Long comptar() {
        return cr.count();
    }

    public void modificarPerId(String UsuariId) {
        cr.deleteById(UsuariId);
    }

    public Usuario trobarPerId(String id){
        return cr.findById(id).get();
    }

    public Usuario trobarPerUsuario(String usuario) {
        return cr.findByUsuario(usuario);
    }


    public Usuario afegirUsuario(String usuario, String password){
        var u1 = new Usuario(usuario, password);
        return cr.save(u1);
    }
    public Usuario afegirUsuario(Usuario u){
        return cr.save(u);
    }
}
