import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        BankAccount account = new BankAccount();

        System.out.println("Hello! Welcome to your bank! Please enter your account details to get started.");
        System.out.print("What is your bank account number?\n> ");
        int accountNumber = scan.nextInt();

        System.out.print("What is your current balance?\n> ");
        double balance = scan.nextDouble();
        scan.nextLine();

        account.setAccountNumber(accountNumber);
        account.setBalance(balance);

        System.out
                .print("How much money would you like to deposit? Enter 0 if you don't want to deposit anything.\n> ");
        double deposit = scan.nextDouble();
        account.deposit(deposit);

        System.out.print(
                "How much money would you like to withdraw? Enter 0 if you don't want to withdraw anything.\n> ");
        double withdraw = scan.nextDouble();
        account.withdraw(withdraw);

        System.out.print("What is your interest rate in decimal form?\n> ");
        double interestRate = scan.nextDouble();
        account.setInterestRate(interestRate);

        System.out.print("How many months have you been with the bank?\n> ");
        int months = scan.nextInt();
        account.setMonths(months);

        System.out.println(account);
        scan.close();
    }
}
