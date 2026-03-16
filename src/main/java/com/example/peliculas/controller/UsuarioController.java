package com.example.peliculas.controller;

import com.example.peliculas.model.Usuario;
import com.example.peliculas.service.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsuarioController {

    @Autowired
    private IUsuarioService usuarioService;

    @GetMapping("/usuarios")
    public List<Usuario> getUsuarios() {
        return usuarioService.findAll();
    }

    @GetMapping("/usuarios{id}")
    public Usuario getUsuarioById(@PathVariable Long id) {
        return usuarioService.findById(id);
    }

    @GetMapping("/usuarios/")
    public void saveUsuario(@RequestParam String nombre, @RequestParam String email) {
        usuarioService.save(nombre, email);
    }

    @GetMapping("/usuarios/delete/{id}")
    public void deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteById(id);
    }
}
