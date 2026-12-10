package Banking;

public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount();

        account1.setAccountNumber("ACC101");
        account1.setAccountHolder("John");
        account1.setAccountType("Savings");

        BankAccount account2 = new BankAccount(
                "ACC102", "Mary", "Current", 10000
        );

        System.out.println("ACCOUNT 1");
        account1.displayAccountDetails();

        System.out.println("\nACCOUNT 2");
        account2.displayAccountDetails();

        System.out.println("\nACCESSING INFORMATION");
        System.out.println(account1.getAccountNumber());
        System.out.println(account1.getAccountHolder());
        System.out.println(account2.getAccountType());
        System.out.println(account2.getBalance());

        System.out.println("\nUPDATING ACCOUNT INFORMATION");
        account1.setAccountHolder("John Smith");

        System.out.println("\nVALID TRANSACTIONS");
        account1.deposit(5000);
        account1.withdraw(1500);
        account2.deposit(2000);
        account2.withdraw(3000);

        System.out.println("\nINVALID TRANSACTIONS");
        account1.deposit(-500);
        account1.withdraw(-1000);
        account1.withdraw(20000);
        account2.setAccountHolder("");
        account2.setAccountNumber("");
        account2.setAccountType("Invalid");

        System.out.println("\nFINAL ACCOUNT 1");
        account1.displayAccountDetails();

        System.out.println("\nFINAL ACCOUNT 2");
        account2.displayAccountDetails();
    }
}
