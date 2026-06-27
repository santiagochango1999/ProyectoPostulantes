/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.galaxytraining.apps.proyectopostulantes.util;

import java.util.regex.Pattern;

/**
 *
 * @author Det-Pc
 */
public class Validador {
     // =========================
    // NOMBRES Y APELLIDOS
    // =========================
    public static boolean validarNombre(String texto) {
        return texto != null &&
               texto.trim().length() >= 3 &&
               texto.trim().length() <= 60;
    }

    // =========================
    // DNI (8 dígitos exactos)
    // =========================
    public static boolean validarDni(String dni) {
        return dni != null && dni.matches("\\d{8}");
    }

    // =========================
    // CORREO ELECTRÓNICO
    // =========================
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static boolean validarCorreo(String correo) {
        return correo != null && EMAIL_PATTERN.matcher(correo).matches();
    }

    // =========================
    // TELÉFONO (fijo o celular)
    // Permite: números, -, (), espacio
    // =========================
    public static boolean validarTelefono(String telefono) {
        return telefono != null &&
               telefono.matches("^[0-9()\\- ]+$");
    }

    // =========================
    // SEXO (F o M)
    // =========================
    public static boolean validarSexo(String sexo) {
        return sexo != null &&
               (sexo.equalsIgnoreCase("F") ||
                sexo.equalsIgnoreCase("M"));
    }

    // =========================
    // VALIDAR CAMPOS OBLIGATORIOS
    // (útil para nombres y apellidos)
    // =========================
    public static boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
