import models.Auto;
import models.AutoEconomico;
import models.AutoLujo;
import models.Alquiler;
import service.AgenciaAlquiler;

import java.util.Scanner;

public class GestorAlquiler{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AgenciaAlquiler agencia = new AgenciaAlquiler();

        // Agregar algunos autos disponibles
        agencia.agregarAuto(new AutoEconomico("Toyota Corolla", "ABC123", 25.0));
        agencia.agregarAuto(new AutoEconomico("Nissan Versa", "DEF456", 22.0));
        agencia.agregarAuto(new AutoLujo("BMW X5", "GHI789", 80.0));
        agencia.agregarAuto(new AutoLujo("Mercedes Benz", "JKL012", 95.0));

        boolean salir = false;

        while (!salir){
            System.out.println("\n===== Sistema de Alquiler de Autos =====");
            System.out.println("1. Ver autos disponibles");
            System.out.println("2. Alquilar auto");
            System.out.println("3. Devolver auto");
            System.out.println("4. Ver alquileres activos");
            System.out.println("5. Ver reporte de ingresos");
            System.out.println("6. Salir");
            System.out.print("Elija una opcion: ");
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar Buffer

            switch (opcion){
                case 1:
                    System.out.println("\n--- Autos Disponibles ---");
                    for (String info: agencia.obtenerAutosDisponibles()){
                        System.out.println(info);
                    }
                    break;
                case 2:
                    System.out.print("Ingrese la placa del auto a alquilar: ");
                    String placa = scanner.nextLine();
                    System.out.print("Nombre del cliente: ");
                    String cliente = scanner.nextLine();
                    System.out.print("Dias de alquiler: ");
                    int dias = scanner.nextInt();
                    scanner.nextLine();

                    if(agencia.alquilarAuto(placa, cliente, dias)) {
                        System.out.println("*****************************");
                        System.out.println("Auto alquilado exitosamente!");
                        System.out.println("*****************************");
                    } else {
                        System.out.println("No se pudo alquilar el auto. Verifique la placa.");
                    }
                    break;
                case 3:
                    System.out.print("Ingrese la placa del auto a devolver: ");
                    String placaDevolver = scanner.nextLine();

                    if(agencia.devolverAuto(placaDevolver)) {
                        System.out.println("*****************************");
                        System.out.println("Auto devuelto exitosamente!");
                        System.out.println("*****************************");
                    } else {
                        System.out.println("No se encontro el auto alquilado con esa placa.");
                    }
                    break;
                case 4:
                    System.out.println("\n--- Alquileres Activos ---");
                    for (String alquiler: agencia.obtenerAlquileresActivos()){
                        System.out.println(alquiler);
                    }
                    break;
                case 5:
                    System.out.println("*****************************");
                    System.out.println("\n--- Reporte de Ingresos ---");
                    System.out.println("*****************************");
                    System.out.println("Total ingresos: $" + agencia.obtenerIngresosTotales());
                    System.out.println("*****************************");
                    for (String historial: agencia.obtenerReporteIngresos()){
                        System.out.println(historial);
                    }
                    break;
                case 6:
                    salir = true;
                    System.out.println("Gracias por usar el sistema de alquiler!");
                    break;
                default:
                    System.out.println("Opcion invalida. Ingrese de nuevo");
            }
        }
        scanner.close();
    }
}
