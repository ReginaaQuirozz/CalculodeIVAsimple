import java.util.Scanner;
public class Costo_Iva {
    public static final double IVA : 0.16;
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa el primer precio");
        double precio1 = entrada.nextDouble();
        System.out.print("Ingresa el segundo precio");
        double precio2 = entrada.nextDouble();
        System.out.print("Ingresa el tercer precio");
        double precio3 = entrada.nextDouble();
        double subtotal = precio1 + precio2 + precio3;
        double ivaCalculado = subtotal * IVA;
        double total = subtotal + ivaCalculado;
    System.out.println("Subtotal: $"+ subtotal);
    System.out.println("IVA: $"+ ivaCalculado);
    System.out.println("Total a pagar: $"+ total);
entrada.close();
    }

}
