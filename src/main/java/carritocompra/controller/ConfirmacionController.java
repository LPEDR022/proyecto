package carritocompra.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ConfirmacionController {

    @GetMapping("/confirmacion")
    public String mostrarConfirmacion() {
        return "confirmacion"; // templates/confirmacion.html
    }
}
