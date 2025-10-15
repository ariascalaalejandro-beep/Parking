/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import dominio.IFacturable;
import dominio.Ticket;
import dominio.Vehiculo;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Maneja el cálculo de tarifas y generación de tickets
 */
public class ParkingManager {

    private static int contador = 1;

    public Ticket generarTicket(LocalDateTime entrada, LocalDateTime salida, IFacturable vehiculo) {
        Ticket t = new Ticket();
        double costo = calcularCosto(entrada, salida, vehiculo);

        t.setId("T" + contador++);
        t.setHoraEntrada(entrada.toString());
        t.setHoraSalida(salida.toString());
        t.setTipoVehiculo(vehiculo.getType());
        t.setPlaca(((Vehiculo) vehiculo).getPlaca());
        t.setRecargo(vehiculo.getRecargo());
        t.setCostoTotal(costo);

        return t;
    }

    public double calcularCosto(LocalDateTime entrada, LocalDateTime salida, IFacturable vehiculo) {
        long horas = Duration.between(entrada, salida).toHours();
        if (horas == 0) horas = 1;
        return (vehiculo.getTarifa() * horas) + vehiculo.getRecargo();
    }

    public void imprimirTicket(Ticket t) {
        System.out.println("\n===== TICKET DE PARQUEO =====");
        System.out.println("ID: " + t.getId());
        System.out.println("Placa: " + t.getPlaca());
        System.out.println("Tipo: " + t.getTipoVehiculo());
        System.out.println("Entrada: " + t.getHoraEntrada());
        System.out.println("Salida: " + t.getHoraSalida());
        System.out.println("Recargo: $" + t.getRecargo());
        System.out.println("Total a pagar: $" + t.getCostoTotal());
        System.out.println("==============================\n");
    }
}

