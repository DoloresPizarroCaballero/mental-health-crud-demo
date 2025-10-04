package com.consultoriodemo.paciente.persistencia;

import com.consultoriodemo.paciente.logica.Paciente;
import com.consultoriodemo.paciente.persistencia.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dolor
 */
public class ControladoraPersistencia {

    PacienteJpaController pacienteJpa = new PacienteJpaController();
      
    public void agregarPaciente(Paciente paciente) {
    
        pacienteJpa.create(paciente);
      
    }

    public List<Paciente> traerPacientes() {
     return pacienteJpa.findPacienteEntities();
    }

    public void borrarPaciente(int idPaciente) {
        try {
             pacienteJpa.destroy(idPaciente);
        }
        catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
}

    public Paciente traerPacientes(int idPaciente) {
      return pacienteJpa.findPaciente(idPaciente);
    
    }

    public void modificarPaciente(Paciente paciente) {
        try {
            pacienteJpa.edit(paciente);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
