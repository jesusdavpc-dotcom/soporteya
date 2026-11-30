package co.edu.sena.adso.soporteya.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ControllerAdvice;
import co.edu.sena.adso.soporteya.config.SesionDemo;
import co.edu.sena.adso.soporteya.dto.UsuarioDTO;
import co.edu.sena.adso.soporteya.service.UsuarioService;

@ControllerAdvice(annotations = Controller.class)
public class VistaComun {

    private final UsuarioService usuarios;
    private final SesionDemo demo;

    public VistaComun(UsuarioService usuarios, SesionDemo demo) {
        this.usuarios = usuarios;
        this.demo = demo;
    }

    @ModelAttribute("yo")
    public UsuarioDTO yo(HttpSession sesion) {
        try {
            return usuarios.porEmail(demo.email(sesion));
        } catch (Exception e) {
            return null;
        }
    }

    @ModelAttribute("usuariosDemo")
    public List<UsuarioDTO> usuariosDemo() {
        try {
            return usuarios.todos();
        } catch (Exception e) {
            return List.of();
        }
    }
}