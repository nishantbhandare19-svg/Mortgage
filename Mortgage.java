import java.util.Scanner;

public class Mortgage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Loan Amount  = ");
        int amount = scanner.nextInt();

        System.out.print("Enter the Annual Intrest Rate = ");
        float annualIntrestRate = scanner.nextFloat();

        System.out.print("Enter the Tenur Year = ");
        int year = scanner.nextInt();

        // Calculating EMI

        double monthlyIntrestRate = annualIntrestRate / (12 * 100);

        int yearsToPay = year * 12;

        double emi = (amount * monthlyIntrestRate * Math.pow(1 + monthlyIntrestRate, yearsToPay))
                / (Math.pow(1 + monthlyIntrestRate, yearsToPay) - 1);

        System.out.print("Your Montly EMI is = $"+ emi);
    }
}
