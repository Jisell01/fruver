// ANALISIS
/*
* Descripcion: Calcular el total de una compra
* Entradas: 2, cantidad manzanas, cantidad bananos
* Salidas: subtotal de cada producto,sin descuento, total, con descuento
*/
import java.util.Scanner;

public class Fruver {

    public static void main(String[] args) {
        final double MANZANA_PRECIO= 1000;
        final double BANANO_PRECIO= 800;
        final double DESCUENTO= 0.1;
        Scanner entrada = new Scanner(System.in); 

        double cantidad1, cantidad2;

        System.out.println("Por favor ingrese la cantidad de manzanas: ");
        cantidad1 = entrada.nextDouble();
        entrada.nextLine();

        System.out.println("Por favor ingrese la cantidad de bananos: ");
        Cantidad2 = entrada.nextDouble();
        entrada.nextLine();

        double multiplicacion1, multiplicacion2, suma, descuento;

        multiplicacion1 = multiplicar(MANZANA_PRECIO, cantidad1)
        multiplicacion2 = multiplicar(BANANO_PRECIO, cantidad2)
        suma = sumar(multiplicacion1, multiplicacion2)
        descuento = multiplicar(suma, DESCUENTO)

        System.out.println("El subtotal de manzanas es: " + multiplicacion1);
        System.out.println("El subtotal de bananos es: " + multiplicacion2);
        System.out.println("El total sin descuento es: " + suma);
        System.out.println("El total con descuento es: " + descuento);

    }  

    public static double multiplicar(double a, double b)  {
        double multiplicacion1 = a * b;
        return multiplicacion1;
    }

    public static double multiplicar(double a, double b){
        double multiplicacion2 = a*b;
        return multiplicacion2;

    }

    public static double sumar(double a, double b){
        double suma=a*b;
        return a + b;
    }
    public static double multiplicar(double a, double b){
        double descuento=a*b;
        return descuento;
    }
}