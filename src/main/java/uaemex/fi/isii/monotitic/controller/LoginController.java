package uaemex.fi.isii.monotitic.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class LoginController {

    @GetMapping("login")
    public String login() {

        // Lógica del controlador (si es necesario)
        //leer el password y username para autenticar

        return "login";
    }

    // Nuevo método para procesar el formulario de login
    @PostMapping("login")
    public String handleLogin(
            @RequestParam(name="username") String username,
            @RequestParam(name = "password") String password,
            Model model,
            HttpSession session) {

        // Validación de ejemplo (reemplazar por autenticación real)
        if ("admin".equals(username) && "password".equals(password)) {
            // Autenticación exitosa: almacenar usuario en sesión y redirigir
            session.setAttribute("user", username);
            return "redirect:/welcome";
        }

        // En caso de error, devolver la vista de login con un mensaje y conservar el username
        model.addAttribute("error", "Usuario y/o contrasena inválidos");
        model.addAttribute("username", username);
        return "public-page";
    }
}
