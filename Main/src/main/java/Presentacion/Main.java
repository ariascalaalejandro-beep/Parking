/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Presentacion;

import dominio.*;
import logica.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * 
 * @author
 *   Drakyc AlarkaSG
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParkingManager pm = new ParkingManager();
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();

        int opcion;
        do {
            System.out.println("\n=== MENÚ PARQUEADERO ===");
            System.out.println("1. Registrar Auto");
            System.out.println("2. Registrar Moto");
            System.out.println("3. Registrar Bicicleta");
            System.out.println("4. Generar Ticket");
            System.out.println("5. Listar Vehículos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Placa: "); String placa = sc.nextLine();
                    System.out.print("Marca: "); String marca = sc.nextLine();
                    System.out.print("Modelo: "); int modelo = sc.nextInt();
                    System.out.print("Número de puertas: "); int puertas = sc.nextInt();
                    vehiculos.add(new Auto(placa, marca, modelo, puertas));
                }
                case 2 -> {
                    System.out.print("Placa: "); String placa = sc.nextLine();
                    System.out.print("Marca: "); String marca = sc.nextLine();
                    System.out.print("Cilindraje: "); int cil = sc.nextInt();
                    vehiculos.add(new Moto(placa, marca, cil));
                }
                case 3 -> {
                    System.out.print("Placa: "); String placa = sc.nextLine();
                    System.out.print("Tipo: "); String tipo = sc.nextLine();
                    System.out.print("¿Tiene cambios? (s/n): ");
                    boolean cambios = sc.nextLine().equalsIgnoreCase("s");
                    vehiculos.add(new Bicicleta(placa, tipo, cambios));
                }
                case 4 -> {
                    if (vehiculos.isEmpty()) {
                        System.out.println("No hay vehículos registrados.");
                        break;
                    }
                    System.out.print("Ingrese placa para generar ticket: ");
                    String placa = sc.nextLine();
                    Vehiculo v = vehiculos.stream()
                                          .filter(x -> x.getPlaca().equalsIgnoreCase(placa))
                                          .findFirst().orElse(null);
                    if (v == null) {
                        System.out.println("Vehículo no encontrado.");
                    } else {
                        Ticket t = pm.generarTicket(LocalDateTime.now(),
                                                    LocalDateTime.now().plusHours(2), v);
                        pm.imprimirTicket(t);
                    }
                }
                case 5 -> {
                    if (vehiculos.isEmpty())
                        System.out.println("No hay vehículos registrados.");
                    else {
                        System.out.println("\n=== LISTA DE VEHÍCULOS ===");
                        vehiculos.forEach(System.out::println);
                    }
                }
                case 6 -> System.out.println("Saliendo del sistema...");
                default -> {}
            }
        } while (opcion != 6);
    }
}

