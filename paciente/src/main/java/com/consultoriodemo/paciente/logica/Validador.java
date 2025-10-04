package com.consultoriodemo.paciente.logica;

import java.util.regex.Pattern;

/**
 * Clase para validaciones de datos de pacientes
 * @author dolor
 */
public class Validador {
    
    // Patrones de validación
    private static final Pattern PATRON_SOLO_NUMEROS = Pattern.compile("^[0-9]+$");
    private static final Pattern PATRON_NOMBRE_APELLIDO = Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");
    private static final Pattern PATRON_DNI = Pattern.compile("^[0-9]{7,8}$");
    private static final Pattern PATRON_CUD = Pattern.compile("^[0-9]{11}$");
    private static final Pattern PATRON_PASAPORTE = Pattern.compile("^[a-zA-Z0-9]{6,9}$");
    
    /**
     * Valida el nombre o apellido
     */
    public static boolean validarNombreApellido(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return false;
        }
        String textoLimpio = texto.trim();
        return textoLimpio.length() >= 2 && 
               textoLimpio.length() <= 50 && 
               PATRON_NOMBRE_APELLIDO.matcher(textoLimpio).matches();
    }
    
    /**
     * Valida el diagnóstico
     */
    public static boolean validarDiagnostico(String diagnostico) {
        if (diagnostico == null || diagnostico.trim().isEmpty()) {
            return false;
        }
        String diagnosticoLimpio = diagnostico.trim();
        return diagnosticoLimpio.length() >= 5 && diagnosticoLimpio.length() <= 200;
    }
    
    /**
     * Valida el número CUD
     */
    public static boolean validarCUD(String cud) {
        if (cud == null || cud.trim().isEmpty()) {
            return false;
        }
        String cudLimpio = cud.trim();
        return PATRON_CUD.matcher(cudLimpio).matches();
    }
    
    /**
     * Valida el tipo de documento
     */
    public static boolean validarTipoDocumento(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            return false;
        }
        String tipoLimpio = tipo.trim().toUpperCase();
        return tipoLimpio.equals("DNI") || 
               tipoLimpio.equals("CUIL") || 
               tipoLimpio.equals("PASAPORTE") ||
               tipoLimpio.equals("CUIT");
    }
    
    /**
     * Valida el número de documento según su tipo
     */
    public static boolean validarNumeroDocumento(String numero, String tipo) {
        if (numero == null || numero.trim().isEmpty()) {
            return false;
        }
        
        String numeroLimpio = numero.trim();
        String tipoLimpio = tipo.trim().toUpperCase();
        
        // Verificar que no tenga puntos ni guiones
        if (numeroLimpio.contains(".") || numeroLimpio.contains("-")) {
            return false;
        }
        
        switch (tipoLimpio) {
            case "DNI":
                return PATRON_DNI.matcher(numeroLimpio).matches();
            case "CUIL":
            case "CUIT":
                return (numeroLimpio.length() == 10 || numeroLimpio.length() == 11) && PATRON_SOLO_NUMEROS.matcher(numeroLimpio).matches();
            case "PASAPORTE":
                return PATRON_PASAPORTE.matcher(numeroLimpio).matches();
            default:
                return false;
        }
    }
    
    /**
     * Limpia el número de documento removiendo puntos y guiones
     */
    public static String limpiarNumeroDocumento(String numero) {
        if (numero == null) {
            return "";
        }
        return numero.replaceAll("[.-]", "").trim();
    }
    
    /**
     * Valida todos los campos de un paciente
     */
    public static String validarPacienteCompleto(String nombre, String apellido, String diagnostico, 
                                                String cud, String tipoDocumento, String numeroDocumento) {
        
        StringBuilder errores = new StringBuilder();
        
        if (!validarNombreApellido(nombre)) {
            errores.append("• Nombre: Debe tener entre 2 y 50 caracteres, solo letras y espacios\n");
        }
        
        if (!validarNombreApellido(apellido)) {
            errores.append("• Apellido: Debe tener entre 2 y 50 caracteres, solo letras y espacios\n");
        }
        
        if (!validarDiagnostico(diagnostico)) {
            errores.append("• Diagnóstico: Debe tener entre 5 y 200 caracteres\n");
        }
        
        if (!validarCUD(cud)) {
            errores.append("• CUD: Debe tener exactamente 11 dígitos\n");
        }
        
        if (!validarTipoDocumento(tipoDocumento)) {
            errores.append("• Tipo de Documento: Debe ser DNI, CUIL, PASAPORTE o CUIT\n");
        }
        
        if (!validarNumeroDocumento(numeroDocumento, tipoDocumento)) {
            errores.append("• Número de Documento: Formato inválido para " + tipoDocumento + 
                          " (sin puntos ni guiones)\n");
        }
        
        return errores.toString();
    }
}
