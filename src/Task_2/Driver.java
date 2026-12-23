package Task_2;

public class Driver {
    static void main() {
        Bank_Account  Aman_Driver = new Bank_Account(2000);

        Aman_Driver.deposit(4000);

        try {
            Aman_Driver.withdraw(5000);
            Aman_Driver.withdraw(4000);
        }catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        Aman_Driver.showBalance();
        Aman_Driver.showTransactions();

    }
}
