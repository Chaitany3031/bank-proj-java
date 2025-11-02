package app;

import java.util.Scanner;

import service.BankService;
import service.impl.BankServiceImpl;

public class Main {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    BankService bankService = new BankServiceImpl();
    boolean run = true;
    System.out.println("Welcome to console Bank");
    while(run){
        System.out.println("""
                1) Open Account
                2) Deposit
                3) Withdraw
                4) Transfer
                5) Account Statement
                6) List Accounts
                7) Search Accounts by Customer Name
                0) Exit
            """);
            System.out.print("CHOOSE: ");
            String choice = sc.nextLine().trim();
            System.out.println("CHOICE: " + choice);
            switch (choice) {
                case "1" -> openAccount(sc,bankService);
                case "2" -> deposit(sc);
                case "3" -> withdraw(sc);
                case "4" -> transfer(sc);
                case "5" -> statement(sc);
                case "6" -> listAccounts(sc);
                case "7" -> searchAccounts(sc);
                case "0" -> run = false;
        }
        sc.close();
    
}
}
private static Object openAccount(Scanner sc , BankService bankService) {
    // TODO Auto-generated method stub
    System.out.print("Customer name: ");
    String name = sc.nextLine().trim();
    System.out.print("Customer email");
    String email = sc.nextLine().trim();
    System.out.print("Account Type (SAVINGS/CURRENT): ");
    String type = sc.nextLine().trim();
    System.out.print("Initial Depoist (optional,blank for 0): ");
    String bal = sc.nextLine().trim();
    Double str = Double.valueOf(bal);
    bankService.openAccount(name, email, type);
    throw new UnsupportedOperationException("Unimplemented method 'openAccount'");
}

private static Object deposit(Scanner sc) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'deposit'");
}

private static Object withdraw(Scanner sc) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'withdraw'");
}

private static Object transfer(Scanner sc) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'transfer'");
}

private static Object statement(Scanner sc) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'statement'");
}

private static Object listAccounts(Scanner sc) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'listAccounts'");
}

private static Object searchAccounts(Scanner sc) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'searchAccounts'");
}












}
