package com.udigital.principiossolid.srp.buenaspracticas.data;

public class ValidarUsuario {
    public boolean validarEmail(String email){
        return email != null && email.contains("@");

    }
    public boolean validarNombre(String nombre){
        return nombre != null && nombre.trim().isEmpty();
    }
}