import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Ingrese el tipo de prenda 'camisa, pantalon, chaqueta'");
        String clothingItem = s.nextLine();
        System.out.println("Ingrese la cantidad de prendas");
        int clothingItemsCount = s.nextInt();
        float total = 0;

        switch (clothingItem){
            case "camisa" -> total = 5 * clothingItemsCount;
            case "pantalon" -> total = 10 * clothingItemsCount;
            case "chaqueta" -> total = 15 * clothingItemsCount;
        }

        if (clothingItemsCount > 5){
            total -= total*0.15;
        }

        System.out.println("total a pagar:" +total+" dolares");

    }
}
