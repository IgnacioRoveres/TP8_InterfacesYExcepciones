package tp8_interfacesyexcepciones;

import java.io.*;
import java.util.*;

// --------------------
// PARTE 1: INTERFACES
// --------------------

// 1️⃣ Interfaz base Pagable
interface Pagable {
    double calcularTotal();
}

// 2️⃣ Clase Producto implementa Pagable
class Producto implements Pagable {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public double calcularTotal() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return nombre + " - $" + precio;
    }
}

// 3️⃣ Clase Pedido implementa Pagable
class Pedido implements Pagable {
    private List<Producto> productos;
    private String estado;
    private Cliente cliente;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        cliente.notificarCambio("El estado del pedido cambió a: " + nuevoEstado);
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Pedido de " + cliente.getNombre() + " - Total: $" + calcularTotal();
    }
}

// 4️⃣ Interfaces de Pago
interface Pago {
    void procesarPago(double monto);
}

interface PagoConDescuento extends Pago {
    double aplicarDescuento(double porcentaje);
}

// Implementaciones concretas
class PagoTarjetaCredito implements PagoConDescuento {
    private String titular;

    public PagoTarjetaCredito(String titular) {
        this.titular = titular;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        return 1 - (porcentaje / 100);
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago con tarjeta de " + titular + " realizado por $" + monto);
    }
}

class PagoPayPal implements Pago {
    private String usuario;

    public PagoPayPal(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago con PayPal de usuario " + usuario + " realizado por $" + monto);
    }
}

// 5️⃣ Interfaz Notificable
interface Notificable {
    void notificarCambio(String mensaje);
}

// Clase Cliente implementa Notificable
class Cliente implements Notificable {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void notificarCambio(String mensaje) {
        System.out.println("📩 Notificación para " + nombre + ": " + mensaje);
    }

    public String getNombre() {
        return nombre;
    }
}

// ----------------------------
// PARTE 2: EXCEPCIONES EN JAVA
// ----------------------------

class ExcepcionesEjemplos {

    // 1️⃣ División segura
    public static void divisionSegura() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese el numerador: ");
            int num = sc.nextInt();
            System.out.print("Ingrese el denominador: ");
            int den = sc.nextInt();
            int resultado = num / den;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("❌ Error: No se puede dividir por cero.");
        }
    }

    // 2️⃣ Conversión de cadena a número
    public static void conversionCadena() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese un número en texto: ");
            String texto = sc.nextLine();
            int numero = Integer.parseInt(texto);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: No es un número válido.");
        }
    }

    // 3️⃣ Lectura de archivo
    public static void lecturaArchivo() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("archivo.txt"));
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("❌ Error: Archivo no encontrado.");
        } catch (IOException e) {
            System.out.println("❌ Error al leer el archivo: " + e.getMessage());
        }
    }

    // 4️⃣ Excepción personalizada
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad inválida: " + edad);
        }
        System.out.println("Edad válida: " + edad);
    }

    // 5️⃣ Try-with-resources
    public static void tryWithResourcesDemo() {
        try (BufferedReader reader = new BufferedReader(new FileReader("archivo.txt"))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("❌ Error al usar try-with-resources: " + e.getMessage());
        }
    }
}

// Clase de excepción personalizada
class EdadInvalidaException extends Exception {
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}

// ----------------------------
// MAIN PARA PROBAR TODO
// ----------------------------

public class MainTP8 {
    public static void main(String[] args) {
        System.out.println("=== PARTE 1: INTERFACES ===");
        Cliente cliente = new Cliente("Ignacio");
        Pedido pedido = new Pedido(cliente);

        pedido.agregarProducto(new Producto("Mouse", 1500));
        pedido.agregarProducto(new Producto("Teclado", 3000));

        System.out.println(pedido);
        pedido.cambiarEstado("Pagado");

        PagoTarjetaCredito pago = new PagoTarjetaCredito("Ignacio Roveres");
        double total = pedido.calcularTotal();
        double conDescuento = total * pago.aplicarDescuento(10);
        pago.procesarPago(conDescuento);

        System.out.println("\n=== PARTE 2: EXCEPCIONES ===");

        // 1. División segura
        ExcepcionesEjemplos.divisionSegura();

        // 2. Conversión cadena → número
        ExcepcionesEjemplos.conversionCadena();

        // 3. Lectura archivo
        ExcepcionesEjemplos.lecturaArchivo();

        // 4. Excepción personalizada
        try {
            ExcepcionesEjemplos.validarEdad(-5);
        } catch (EdadInvalidaException e) {
            System.out.println("⚠️ Excepción capturada: " + e.getMessage());
        }

        // 5. Try-with-resources
        ExcepcionesEjemplos.tryWithResourcesDemo();

        System.out.println("\n✅ Programa finalizado correctamente.");
    }
}
