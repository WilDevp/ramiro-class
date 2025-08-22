package com.udigital.principiossolid.srp.buenaspracticas.model;

public class Usuario {
    // Atributos
    private String nombre;
    private String email;

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }



    // Getter and Setter

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }
}


