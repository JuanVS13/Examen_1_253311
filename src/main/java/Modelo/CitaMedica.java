/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Juan Antonio Valencia Sánchez
 */
public class CitaMedica {
    private String fecha;
    private String hora;
    private Paciente paciente;
    private Medico medico;

    public CitaMedica(String fecha, String hora, Paciente paciente, Medico medico) {
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.medico = medico;
    }

    public void mostrarInfo() {
        System.out.println("Cita medica registrada:");
        System.out.println("Paciente: " + paciente.getNombre());
        System.out.println("Médico: " + medico.getNombre());
        System.out.println("Fecha: " + fecha + " Hora: " + hora);
    }
}
