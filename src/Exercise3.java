import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        int bikeHourlyRate = 1;//precio en dólares
        int motorcycleHourlyRate = 4;
        int carHourlyRate = 8;
        float total = 0;
        Scanner s = new Scanner(System.in);
        System.out.println("Ingrese el tipo de vehículo: moto,auto o bici");
        String vehicle = s.nextLine();
        System.out.println("Ingrese la hora de llegada en formato 24h");
        int arrivalTime = s.nextInt();
        System.out.println("Ingrese la cantidad de horas que estuvo el vehículo");
        int hoursCount = s.nextInt();
        switch (vehicle){
            case "moto" -> total = hoursCount * motorcycleHourlyRate;
            case "carro" -> total = hoursCount * carHourlyRate;
            case "bici" -> total = hoursCount * bikeHourlyRate;
        }

        if (arrivalTime>18){
            total += total*0.2;
        }

        System.out.println("El total es: "+total +" dólares");





    }
}
