/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.CitaMedica;
import Modelo.Medico;
import Modelo.Paciente;
import javax.swing.JOptionPane;

/**
 *
 * @author Juan Antonio Valencia Sánchez
 */
public class ControlRegistrarCita {
    public Paciente buscarPaciente(String nss) {
        
        if (nss.equals("223020")) {
            return new Paciente("223020", "Rodrigo Pereira", 35, "64-28-08-90-10", "Av. Constitución #42");
        }
        return null;
    }

    public void registrarCita(String nss, String fecha, String hora, Medico medico) {
        Paciente p = buscarPaciente(nss);

        if (p == null) {
            JOptionPane.showMessageDialog(null, "Paciente no encontrado");
            return;
        }

        if (!medico.verificarDisponibilidad(fecha, hora)) {
            JOptionPane.showMessageDialog(null, "El médico no está disponible en ese horario");
            return;
        }

        CitaMedica cita = new CitaMedica(fecha, hora, p, medico);
        cita.mostrarInfo();

        JOptionPane.showMessageDialog(null, "Cita registrada con éxito");
    }
}
