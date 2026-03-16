package com.example.peliculas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity
@Table(name = "usuarios")

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String email;
    private String creado_en;

    public Usuario(Long id, String creado_en, String email, String nombre) {
        this.id = id;
        this.creado_en = creado_en;
        this.email = email;
        this.nombre = nombre;
    }

    public Usuario(String creado_en, String email, String nombre) {
        this.creado_en = creado_en;
        this.email = email;
        this.nombre = nombre;
    }
    public Usuario() {}

    public Long getId1() {
        return id;
    }

    public void setId1(Long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCreado_en() {
        return creado_en;
    }

    public void setCreado_en(String creado_en) {
        this.creado_en = creado_en;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\''
                ;
    }
}
