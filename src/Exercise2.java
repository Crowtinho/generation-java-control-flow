import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        String animalSpecie;
        int animalAge;
        String veterinarian;
        String vaccine = "no";

        Scanner s = new Scanner(System.in);
        System.out.println("Hola, ingresa la especie (perro,gato,ave,otro)");
        animalSpecie = s.nextLine();
        System.out.println("Ingrese la edad");
        animalAge = s.nextInt();


        switch (animalSpecie){
            case "perro"-> veterinarian = "dogVeterinarian";

            case "gato"-> veterinarian = "catVeterinarian";

            case "ave"-> veterinarian = "birdVeterinarian";

            default -> veterinarian = "generalVeterinarian";
        }
        if (animalAge>5){
            vaccine = "sí";
        }

        System.out.println("el animal ha sido asignado al " + veterinarian + " y " + vaccine + " necesita vacuna");





    }
}
