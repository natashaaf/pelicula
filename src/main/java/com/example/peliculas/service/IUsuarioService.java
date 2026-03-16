package com.example.peliculas.service;

import com.example.peliculas.model.Usuario;

import java.util.List;

public interface IUsuarioService {
    public List<Usuario> findAll();
    public Usuario findById(Long id);
    public void save(String nombre, String email);
    public void deleteById(Long id);
}
