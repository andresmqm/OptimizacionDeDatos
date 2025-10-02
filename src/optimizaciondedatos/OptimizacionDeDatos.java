/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package optimizaciondedatos;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author amqm2
 */
public class OptimizacionDeDatos {
    
    static final String NOMBRE = "Teatro Moro";
    static final String[] UBICACIONES = {"VIP", "Platea", "Balcon"};
    static final double[] PRECIOS = {50000, 25000, 10000};

    
    // listas
    
    static ArrayList<Integer> ids = new ArrayList<>();
    static ArrayList<String> clientes = new ArrayList<>();
    static ArrayList<String> ubicaciones = new ArrayList<>();
    static ArrayList<Double> preciosBase = new ArrayList<>();
    static ArrayList<Double> descuentos = new ArrayList<>();
    static ArrayList<Double> totales = new ArrayList<>();

    static int contadorId = 1;
    static double ingresosTotales = 0;
    static Scanner tc = new Scanner(System.in);
    

 
    public static void main(String[] args) {
        // inicio
        
        int opcion;
        do {
            System.out.println("Bienvenido al " + NOMBRE);
            System.out.println("1. Vender entrada");
            System.out.println("2. Visualizar resumen de ventas");
            System.out.println("3. Generar boleta");
            System.out.println("4. Calcular ingresos totales");
            System.out.println("5. Eliminar venta");
            System.out.println("6. Actualizar venta");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");
            opcion = tc.nextInt();

            switch (opcion) {
                case 1: vender(); break;
                case 2: resumen(); break;
                case 3: boleta(); break;
                case 4: System.out.println("Ingresos totales: " + ingresosTotales); break;
                case 5: eliminar(); break;
                case 6: actualizar(); break;
                case 7: System.out.println("Gracias por su compra"); break;
                default: System.out.println("Opcion invalida");
            }
        } while (opcion != 7);
    }

    
    // ventas
    
    static void vender() {
        tc.nextLine(); 
        
        System.out.println("");
        System.out.print("Nombre del cliente: ");
        String cliente = tc.nextLine();

        
        System.out.println("Ubicaciones disponibles:");
        for (int i = 0; i < UBICACIONES.length; i++) {
            System.out.println((i+1) + ". " + UBICACIONES[i] + " - $" + PRECIOS[i]);
        }
        System.out.print("Elija su ubicacion: ");
        int opUbic = tc.nextInt();
        
        if (opUbic < 1 || opUbic > UBICACIONES.length) {
            System.out.println("Opcion invalida");
            return;
        }

        double precioBase = PRECIOS[opUbic - 1];
        String ubic = UBICACIONES[opUbic - 1];

        
        // descuento
        
        System.out.print("Es estudiante? (s/n): ");
        char est = tc.next().toLowerCase().charAt(0);
        
        System.out.print("Es tercera edad? (s/n): ");
        char ter = tc.next().toLowerCase().charAt(0);

        double desc = (est == 's') ? 10 : (ter == 's') ? 15 : 0;
        double total = precioBase - (precioBase * desc / 100);

        
        // agregar elelemntos a la lista
        
        ids.add(contadorId++);
        clientes.add(cliente);
        ubicaciones.add(ubic);
        preciosBase.add(precioBase);
        descuentos.add(desc);
        totales.add(total);

        ingresosTotales += total;
        System.out.println("");
        System.out.println("Venta registrada correctamente");
        System.out.println("");
    }

   
    
    // resumen
   
    static void resumen() {
        
        if (ids.isEmpty()) {
            System.out.println("No hay ventas registradas");
            return;
        }
        System.out.println("");
        System.out.println("Resumen de ventas");
        
        for (int i = 0; i < ids.size(); i++) {
            
            System.out.println("ID: " + ids.get(i) + " | Cliente: " + clientes.get(i) +
                    " | Ubicacion: " + ubicaciones.get(i) + " | Base: " + preciosBase.get(i) +
                    " | Desc: " + descuentos.get(i) + "%" + " | Total: " + totales.get(i));
          
        }
    }

    
    // boleta
    
    
    static void boleta() {
        
        if (ids.isEmpty()) {
            System.out.println("No hay ventas para generar boleta.");
            return;
        }
        int i = ids.size() - 1;
        System.out.println("");
        System.out.println( NOMBRE  );
        System.out.println("Ubicacion: " + ubicaciones.get(i));
        System.out.println("Costo base: " + preciosBase.get(i));
        System.out.println("Descuento aplicado: " + descuentos.get(i) + "%");
        System.out.println("Costo final: " + totales.get(i));
        System.out.println("Gracias por venir al " + NOMBRE);
        System.out.println("");
    }

   
    // eliminar venta 
    
    static void eliminar() {
        
        System.out.println("");
        System.out.print("Ingrese su ID : ");
        int id = tc.nextInt();
        int index = ids.indexOf(id);

        if (index != -1) {
            ingresosTotales -= totales.get(index);
            ids.remove(index);
            clientes.remove(index);
            ubicaciones.remove(index);
            preciosBase.remove(index);
            descuentos.remove(index);
            totales.remove(index);
            
            System.out.println("Venta eliminada correctamente");
            System.out.println("");
        } 
        else {
            System.out.println("ID no encontrado");
        }
    }

   
    // actualizacion
    
    static void actualizar() {
        
        System.out.println("");
        System.out.print("Ingrese el ID a actualizar: ");
        int id = tc.nextInt();
        int index = ids.indexOf(id);

        if (index != -1) {
            tc.nextLine();
            System.out.print("Nuevo nombre cliente: ");
            String cliente = tc.nextLine();

           
            for (int i = 0; i < UBICACIONES.length; i++) {
                System.out.println((i+1) + ". " + UBICACIONES[i] + " - $" + PRECIOS[i]);
            }
            
            System.out.print("Elija ubicacion: ");
            int opUbic = tc.nextInt();
            double precioBase = PRECIOS[opUbic - 1];
            String ubic = UBICACIONES[opUbic - 1];

          
            System.out.print("Es estudiante? (s/n): ");
            char est = tc.next().toLowerCase().charAt(0);
            
            System.out.print("Es tercera edad? (s/n): ");
            char ter = tc.next().toLowerCase().charAt(0);

            double desc = (est == 's') ? 10 : (ter == 's') ? 15 : 0;
            double total = precioBase - (precioBase * desc / 100);

            // listas
            
            ingresosTotales -= totales.get(index);
            clientes.set(index, cliente);
            ubicaciones.set(index, ubic);
            preciosBase.set(index, precioBase);
            descuentos.set(index, desc);
            totales.set(index, total);
            ingresosTotales += total;

            System.out.println("Venta actualizada correctamente");
            System.out.println("");
        } 
        else {
            System.out.println("Su ID no fue encontrado.");
   
        }
    }
    
}
