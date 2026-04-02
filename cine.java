import java.util.Scanner;


public class cine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double precioBase;
        int edad;
        double porcenjeDescuento = 0.0;
        double montoDescuento = 0.0;
        double precioFinal= 0.0;
        String categoria = "";

        System.out.println("=====================================");
        System.out.println("Sistema de venta de entradas de cine");
        System.out.println("=====================================");

        System.out.println("Ingrese el precio base de la entrada: ");
        precioBase = scanner.nextDouble();

        System.out.println("ingrese la edad del cliente: ");
        edad = scanner.nextInt();

        if (precioBase <= 0) {
            System.out.println("El precio base debe ser mayor a cero.");
            scanner.close();
            return;
        } else if (edad < 0) {
            System.out.println("La edad no puede ser negativa.");
            scanner.close();
            return;
        }
        else{
            if (edad <= 5){
                porcenjeDescuento = 90.0;
                categoria = "Infante";
            } else if (edad >= 6 && edad <= 12) {
                porcenjeDescuento = 50.0;
                categoria = "Niño";
            } else if (edad >= 13 && edad <= 17) {
                porcenjeDescuento = 15.0;
                categoria = "Adolescente";
            } else if (edad >= 18 && edad <= 64) {
                porcenjeDescuento = 0.0;
                categoria = "Adulto";
            } else {
                porcenjeDescuento = 50.0;
                categoria = "Adulto mayor";
            }
        }
        montoDescuento = (precioBase * porcenjeDescuento) / 100;
        precioFinal = precioBase - montoDescuento;
        System.out.println();
        System.out.println("======================================");
        System.out.println("Categoria: " + categoria);
        System.out.println("Edad: " + edad);
        System.out.println("Precio base: " + precioBase);
        System.out.println("Porcentaje de descuento: " + porcenjeDescuento + "%");
        System.out.println("Monto de descuento: " + montoDescuento);
        System.out.println("Precio final: " + precioFinal);

        scanner.close();
    }
}