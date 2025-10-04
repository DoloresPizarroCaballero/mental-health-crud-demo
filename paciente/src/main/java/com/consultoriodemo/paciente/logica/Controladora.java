
package com.consultoriodemo.paciente.logica;

import com.consultoriodemo.paciente.persistencia.ControladoraPersistencia;
import java.util.List;

/**
 *
 * @author dolor
 */
public class Controladora {
    
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    public void agregarPaciente(String nombre, String apellido, String diagnostico, String numCud, String tipoIdentificacion, long numeroIdentificacion) throws Exception {
        
        // Validar datos antes de agregar
        String errores = Validador.validarPacienteCompleto(nombre, apellido, diagnostico, numCud, tipoIdentificacion, String.valueOf(numeroIdentificacion));
        if (!errores.isEmpty()) {
            throw new Exception("Errores de validación:\n" + errores);
        }
        
        // Verificar duplicados
        if (existePacienteConDocumento(tipoIdentificacion, numeroIdentificacion)) {
            throw new Exception("Ya existe un paciente con el mismo tipo y número de documento");
        }
        
        Paciente paciente = new Paciente();
        paciente.setNombre(nombre.trim());
        paciente.setApellido(apellido.trim());
        paciente.setDiagnostico(diagnostico.trim());
        paciente.setNumCud(numCud.trim());
        paciente.setTipoIdentificacion(tipoIdentificacion.trim().toUpperCase());
        paciente.setNumeroIdentificacion(numeroIdentificacion);
        
        controlPersis.agregarPaciente(paciente);
    }

    public List<Paciente> traerPacientes() {
        return controlPersis.traerPacientes();
    }

    public void borrarPaciente(int idPaciente) {
        
        controlPersis.borrarPaciente(idPaciente);
        
    }

    public Paciente traerPaciente(int idPaciente) {
        return controlPersis.traerPacientes(idPaciente);
    }

    public void modificarPaciente(Paciente paciente, String nombre, String apellido, String diagnostico, String numCud, String tipoIdentificacion, long numeroIdentificacion) throws Exception {
        
        // Validar datos antes de modificar
        String errores = Validador.validarPacienteCompleto(nombre, apellido, diagnostico, numCud, tipoIdentificacion, String.valueOf(numeroIdentificacion));
        if (!errores.isEmpty()) {
            throw new Exception("Errores de validación:\n" + errores);
        }
        
        // Verificar duplicados (excluyendo el paciente actual)
        if (existePacienteConDocumentoExcluyendo(tipoIdentificacion, numeroIdentificacion, paciente.getId())) {
            throw new Exception("Ya existe otro paciente con el mismo tipo y número de documento");
        }
       
        paciente.setNombre(nombre.trim());
        paciente.setApellido(apellido.trim());
        paciente.setDiagnostico(diagnostico.trim());
        paciente.setNumCud(numCud.trim());
        paciente.setTipoIdentificacion(tipoIdentificacion.trim().toUpperCase());
        paciente.setNumeroIdentificacion(numeroIdentificacion);
        
        //pido a persiss que modifique
        controlPersis.modificarPaciente(paciente);
    }
    
    /**
     * Verifica si ya existe un paciente con el mismo tipo y número de documento
     */
    private boolean existePacienteConDocumento(String tipoDocumento, long numeroDocumento) {
        List<Paciente> pacientes = controlPersis.traerPacientes();
        for (Paciente paciente : pacientes) {
            if (paciente.getTipoIdentificacion().equalsIgnoreCase(tipoDocumento.trim()) && 
                paciente.getNumeroIdentificacion() == numeroDocumento) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Verifica si ya existe otro paciente con el mismo tipo y número de documento (excluyendo uno específico)
     */
    private boolean existePacienteConDocumentoExcluyendo(String tipoDocumento, long numeroDocumento, int idExcluir) {
        List<Paciente> pacientes = controlPersis.traerPacientes();
        for (Paciente paciente : pacientes) {
            if (paciente.getId() != idExcluir && 
                paciente.getTipoIdentificacion().equalsIgnoreCase(tipoDocumento.trim()) && 
                paciente.getNumeroIdentificacion() == numeroDocumento) {
                return true;
            }
        }
        return false;
    }
    
}
