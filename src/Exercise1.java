import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Ingrese el total de la compra");
        float  totalPurchase = s.nextFloat();
        System.out.println("Ingrese la cantidad de productos comprados");
        int totalProducts = s.nextInt();
        s.nextLine();
        System.out.println("Tiene membresía y n?");
        String membership = s. nextLine();

        if (membership.equalsIgnoreCase("y")){
            totalPurchase -=  (totalPurchase * 0.1);
        }
        if (totalProducts > 10){
            totalPurchase -=  (totalPurchase * 0.05);
        }
        System.out.println("Total a pagar: " + totalPurchase);
    }
}
