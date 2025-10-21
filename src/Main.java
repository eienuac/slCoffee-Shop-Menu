import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Coffee Type with the first letter:");
        String tempStr = input.nextLine();
        switch (tempStr) {
            case "A": System.out.println("Cost of the Americano is : $3.00");break;
            case "C": System.out.println("Cost of the Cappucino is : $3.75");break;
            case "L": System.out.println("Cost of the Latte is : $2.50");break;
            case "E": System.out.println("Cost of the Espressois : $4.00");break;
        }
    }
}