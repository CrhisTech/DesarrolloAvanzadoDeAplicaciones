package crhistech.contactos.controlador;

import crhistech.contactos.modelo.Contacto;
import crhistech.contactos.servicio.ContactoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@Controller
public class ContactoControlador {

    private static final Logger logger =
    Logger.getLogger(ContactoControlador.class.getName());

    @Autowired
    ContactoServicio contactoServicio;

    @GetMapping("/")
    public String iniciar(ModelMap modelo) {
        List<Contacto> contactos = contactoServicio.listarContactos();
        contactos.forEach(contacto -> logger.info(contacto.toString()));
        modelo.put("contactos", contactos);
        return "index"; //index.html
    }

    @GetMapping("/agregar")
    public String mostrarAgregar(){
        return  "fragmentos/agregar";//agregar.html
    }

    @PostMapping("/agregar")
    public String agregar(@ModelAttribute("contactoForm") Contacto contacto){
        logger.info(contacto.toString());
        contactoServicio.guardarContacto(contacto);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String mostrarEditar(@PathVariable(value ="id") int idContacto, ModelMap modelo) {
        Contacto contacto = contactoServicio.buscarContactoPorId(idContacto);
        logger.info(contacto.toString());
        modelo.put("contacto", contacto);
        return "/fragmentos/editar";
    }

    @PostMapping("/editar")
    public String editar(@ModelAttribute("contacto") Contacto contacto){
        logger.info(contacto.toString());
        contactoServicio.guardarContacto(contacto);
        return "redirect:/";
    }

    @GetMapping("/{id}")
    public String mostrarEliminar(@PathVariable(value ="id") int idContacto) {
        Contacto contacto = contactoServicio.buscarContactoPorId(idContacto);
        if (contacto != null) {
            contactoServicio.eliminarContacto(contacto);
        }
        return "redirect:/";
    }
}
