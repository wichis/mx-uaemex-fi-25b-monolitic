package uaemex.fi.isii.monotitic.service;

import org.springframework.stereotype.Service;

@Service
public class SaludoService {
    public String obtenerSaludo(String nombre) {
        if(nombre == null || nombre.isEmpty()) {
            return "¡Hola, Mundo!";
        }
        return "¡Hola!".concat(nombre);
    }
}
