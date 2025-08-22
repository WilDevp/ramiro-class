package com.udigital.principiossolid.srp.malaspracticas;

public class UsuarioMalos {
    private String nombre;
    private String email;

    // Responsabilidad 1: Gestión de datos del usuario
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }


    // Responsabilidad 2: Validacion
    public boolean validarEmail(String email) {
        return email.contains("@");
    }

    // Responsabilidad 3: Persistencia (Guardar)
    public void guardarEnDB(){
        // Logica de guardado en la base de datos
    }

    // Responsabilidad 4: Envío de emails
    public void enviarEmailDeBienvenida(){
        // Logica de enviar corrEo
    }
}
