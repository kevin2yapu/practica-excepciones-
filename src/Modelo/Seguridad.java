/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
// STEP 1: Creación de la excepción personalizada
class PasswordCortaException extends Exception {
    public PasswordCortaException() {
        super("¡ERROR!: La contraseña debe tener al menos 8 caracteres.");
    }
}

// STEP 2: El programa principal
public class Seguridad {

    // Método que evalúa la contraseña y advierte que puede fallar (throws)
    public static void validarPassword(String texto) throws PasswordCortaException {
        if (texto.length() < 8) {
            throw new PasswordCortaException(); // Lanza el error si no cumple la regla
        }
        System.out.println("Contraseña segura. ¡Acceso permitido!");
    }

    public static void main(String[] args) {
        String miClave = "12345"; // Clave de 5 dígitos (provocará el error)

        try {
            System.out.println("Evaluando contraseña...");
            validarPassword(miClave); // Intentamos ejecutar el método
            
        } catch (PasswordCortaException e) {
            // El escudo: atrapa el error y evita que el programa se rompa
            System.out.println(e.getMessage()); 
        }
        
        System.out.println("Fin del programa. Todo terminó de forma segura.");
    }
}

