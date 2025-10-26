package carritocompra.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import carritocompra.service.CarritoService;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private CarritoService carritoService;

    @GetMapping
    public String mostrarCheckout(Model model) {
        model.addAttribute("carrito", carritoService.obtenerCarrito());
        model.addAttribute("total", carritoService.calcularTotal());
        return "checkout"; // busca templates/checkout.html
    }

    @PostMapping("/confirmar")
    public String confirmarPedido(@RequestParam String nombre,
                                  @RequestParam String apellido,
                                  @RequestParam String email,
                                  @RequestParam String telefono,
                                  @RequestParam String direccion,
                                  @RequestParam String ciudad,
                                  @RequestParam String pais,
                                  @RequestParam String metodoPago,
                                  RedirectAttributes redirectAttributes) {

        carritoService.vaciar();
        redirectAttributes.addFlashAttribute("mensaje", "¡Compra realizada con éxito!");
        return "redirect:/confirmacion";
    }
}
