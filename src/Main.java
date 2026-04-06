public class Main {
    public static void main(String[] args) {
        try
        {
            BankAccount regularAccount = new BankAccount("RO12345", 1000.0);
            SavingsAccount savingsAccount = new SavingsAccount("RO98765", 5000.0, 500.0);
            regularAccount.deposit(200.0);
            regularAccount.withdraw(150.0);
            savingsAccount.withdraw(1000.0);
            System.out.println("incercare depunere suma negativa:");
            regularAccount.deposit(-50.0);
        }
        catch(InvalidAmountException e)
        {
            System.out.println(e.getMessage());
        }
        catch(InsufficientFundsException e)
        {
            System.out.println(e.getMessage());
        }

        try
        {
            SavingsAccount testSavings = new SavingsAccount("RO00000", 1000.0, 500.0);
            System.out.println("Încercare retragere ce scade sub limita minimă:");
            testSavings.withdraw(600.0);
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}