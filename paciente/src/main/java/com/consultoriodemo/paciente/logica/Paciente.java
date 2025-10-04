
package com.consultoriodemo.paciente.logica;

import java.io.Serializable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

/**
 *
 * @author dolor
 */
@Entity
@Table(name = "paciente")
public class Paciente implements Serializable {
    
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id; // Identificador interno
    private String nombre; // Nombre ficticio
    private String apellido;  // Apellido ficticio
    private String diagnostico; // Extraidos del DSM
    private String numCud; //  Code Identificstorio en el Certificado Único de Discapacidad (CUD)
    private String tipoIdentificacion; // Ej: "DNI", "Pasaporte", "CUIL"
    private long numeroIdentificacion; // Ej: "45789123"

    public Paciente() {
    }

    public Paciente(int id, String nombre, String apellido, String diagnostico, String numCud, String tipoIdentificacion, long numeroIdentificacion) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.diagnostico = diagnostico;
        this.numCud = numCud;
        this.tipoIdentificacion = tipoIdentificacion;
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getNumCud() {
        return numCud;
    }

    public void setNumCud(String numCud) {
        this.numCud = numCud;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public long getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(long numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }
    
   

}
