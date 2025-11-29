package stringpackg;

import java.util.Scanner;

public class Bank {

 
    double balance;
    String accName, accHolderName, accNumber, branch;

    public static void main(String[] args) {
        Bank b = new Bank();  
        
        b.display();  
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter amount to deposit: ");
        double depositAmt = sc.nextDouble();
        b.deposit(depositAmt);

        System.out.println("Enter amount to withdraw: ");
        double withdrawAmt = sc.nextDouble();
        b.withdraw(withdrawAmt);
        
    }

    
    public void display() {
        Scanner sc = new Scanner(System.in);  

        System.out.println("Enter Account Name: ");
        accName = sc.nextLine();

        System.out.println("Enter Account Holder Name: ");
        accHolderName = sc.nextLine();

        System.out.println("Enter Account Number: ");
        accNumber = sc.nextLine();

        System.out.println("Enter Branch: ");
        branch = sc.nextLine();

        System.out.println("Enter Initial Bank Balance: ");
        balance = sc.nextDouble();

    
        System.out.println("Account Name       : " + accName);
        System.out.println("Account Holder Name: " + accHolderName);
        System.out.println("Account Number     : " + accNumber);
        System.out.println("Branch             : " + branch);
        System.out.println("Balance            : " + balance);
    }

    
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Updated Balance: " + balance);
    }

    
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance! Cannot withdraw " + amount);
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
            System.out.println("Updated Balance: " + balance);
        }
    }
}
