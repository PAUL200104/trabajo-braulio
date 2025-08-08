import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner tipoTarjeta = new Scanner(System.in);

        System.out.printf("Tipo de tarjeta");
        System.out.printf("1. Pacificard");
        System.out.printf("2. Black");
        System.out.printf("3. Gold");
        int tarjeta = tipoTarjeta.nextInt();

        System.out.println("Ingrese el monto:");
        int monto = tipoTarjeta.nextInt();

        double descuento = 0;
        double montoFinal = monto - descuento;

        switch (tarjeta) {
            case 1:
                descuento = monto * 0.10;
                break;
            case 2:
                descuento = monto * 0.08;
                break;
            case 3:
                descuento = monto * 0.05;
                break;
            default:
                System.out.println("Tipo de tarjeta no válido.");
                return;
        }
        System.out.println("Descuento: S/ " + descuento + " - " + " Monto final a pagar: S/. " + montoFinal);

        tipoTarjeta.close();
    }
}
