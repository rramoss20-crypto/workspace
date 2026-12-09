/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio25;

/**
 *
 * @author LENOVO
 */
import java.util.Scanner;

public class Test {
    static Scanner sc = new Scanner(System.in);

    public static int pedirDiscoDuro() {
        int disco;
        do {
            System.out.print("Introduce capacidad del disco duro (múltiplo de 5, > 0): ");
            disco = sc.nextInt();
            if (disco <= 0 || disco % 5 != 0) {
                System.out.println("Error: La capacidad debe ser mayor que 0 y múltiplo de 5.");
            }
        } while (disco <= 0 || disco % 5 != 0);
        sc.nextLine();
        return disco;
    }

    public static double pedirPrecio() {
        double precio;
        do {
            System.out.print("Introduce el precio (mayor que 0): ");
            precio = sc.nextDouble();
            if (precio <= 0) {
                System.out.println("Error: El precio debe ser mayor que 0.");
            }
        } while (precio <= 0);
        sc.nextLine();
        return precio;
    }

    public static double pedirTamanoMonitor() {
        double monitor;
        do {
            System.out.print("Introduce el tamaño del monitor en pulgadas (mayor que 14): ");
            monitor = sc.nextDouble();
            if (monitor <= 14) {
                System.out.println("Error: El monitor debe ser mayor de 14 pulgadas.");
            }
        } while (monitor <= 14);
        sc.nextLine();
        return monitor;
    }

    public static int pedirEnteroPositivo(String mensaje) {
        int valor;
        do {
            System.out.print(mensaje);
            valor = sc.nextInt();
        } while (valor <= 0);
        sc.nextLine();
        return valor;
    }

    public static double pedirDoublePositivo(String mensaje) {
        double valor;
        do {
            System.out.print(mensaje);
            valor = sc.nextDouble();
        } while (valor <= 0);
        sc.nextLine();
        return valor;
    }

    public static String pedirTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public static Servidor crearServidorParametrizado() {
        return new Servidor(
            pedirEnteroPositivo("Introduce memoria RAM (GB): "),
            pedirDiscoDuro(),
            pedirTexto("Introduce modelo de procesador: "),
            pedirTexto("Introduce modelo de tarjeta gráfica: "),
            pedirPrecio(),
            pedirTamanoMonitor(),
            pedirTexto("Introduce modelo de teclado: "),
            pedirTexto("Introduce modelo de ratón: ")
        );
    }

    public static Servidor crearServidorPorDefecto() {
        Servidor s = new Servidor();
        s.setMemoriaRAM(pedirEnteroPositivo("Introduce memoria RAM (GB): "));
        s.setCapacidadDiscoDuro(pedirDiscoDuro());
        s.setModeloProcesador(pedirTexto("Introduce modelo de procesador: "));
        s.setModeloTarjetaGrafica(pedirTexto("Introduce modelo de tarjeta gráfica: "));
        s.setPrecio(pedirPrecio());
        s.setTamanoMonitor(pedirTamanoMonitor());
        s.setModeloTeclado(pedirTexto("Introduce modelo de teclado: "));
        s.setModeloRaton(pedirTexto("Introduce modelo de ratón: "));
        return s;
    }

    public static Portatil crearPortatilParametrizado() {
        return new Portatil(
            pedirEnteroPositivo("Introduce memoria RAM (GB): "),
            pedirDiscoDuro(),
            pedirTexto("Introduce modelo de procesador: "),
            pedirTexto("Introduce modelo de tarjeta gráfica: "),
            pedirPrecio(),
            pedirTexto("Introduce la marca del portátil: "),
            pedirDoublePositivo("Introduce tamaño de pantalla (pulgadas): "),
            pedirDoublePositivo("Introduce el peso (kg): ")
        );
    }

    public static Portatil crearPortatilPorDefecto() {
        Portatil p = new Portatil();
        p.setMemoriaRAM(pedirEnteroPositivo("Introduce memoria RAM (GB): "));
        p.setCapacidadDiscoDuro(pedirDiscoDuro());
        p.setModeloProcesador(pedirTexto("Introduce modelo de procesador: "));
        p.setModeloTarjetaGrafica(pedirTexto("Introduce modelo de tarjeta gráfica: "));
        p.setPrecio(pedirPrecio());
        p.setMarca(pedirTexto("Introduce la marca del portátil: "));
        p.setTamanoPantalla(pedirDoublePositivo("Introduce tamaño de pantalla (pulgadas): "));
        p.setPeso(pedirDoublePositivo("Introduce el peso (kg): "));
        return p;
    }

    public static void main(String[] args) {
    
        System.out.println("--- Servidor 1 ---");
        Servidor s1 = crearServidorParametrizado();

        System.out.println("\n--- Servidor 2 ---");
        Servidor s2 = crearServidorParametrizado();

        System.out.println("\n--- Portátil 1 ---");
        Portatil p1 = crearPortatilParametrizado();

        System.out.println("\n--- Portátil 2 ---");
        Portatil p2 = crearPortatilParametrizado();

        System.out.println("\n--- Servidor 3 ---");
        Servidor s3 = crearServidorPorDefecto();

        System.out.println("\n--- Portátil 3 ---");
        Portatil p3 = crearPortatilPorDefecto();

        System.out.println("\n=== RESUMEN DE EQUIPOS ===");
        s1.mostrarDatos();
        s2.mostrarDatos();
        s3.mostrarDatos();
        p1.mostrarDatos();
        p2.mostrarDatos();
        p3.mostrarDatos();
    }
}

