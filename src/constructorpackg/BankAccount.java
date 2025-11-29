package constructorpackg;

public class BankAccount {
    int accountNum;
    String accountHolderName;
    double balance;

    // Parameterized constructor
    public BankAccount(int accountNum, String accountHolderName, double balance) {
        this.accountNum = accountNum;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

   
    public void display() {
        System.out.println("Account Number       : " + accountNum);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance            : " + balance);
        System.out.println("-------------------------------");
    }

    public static void main(String[] args) {
    	BankAccount account1=new BankAccount(78876876, "sree", 5000);
    	account1.display();

       

    
    }
}
