public class SavingsAccount extends BankAccount{
    private double minimumBalance;
    public SavingsAccount(String accountNumber, double initialBalance, double minimumBalance) throws InvalidAmountException
    {
        super(accountNumber, initialBalance);
        this.minimumBalance = minimumBalance;
    }
    @Override
    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Suma de retras trebuie să fie mai mare decât 0.");
        }
        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientFundsException("Retragere respinsă! Contul de economii trebuie să mențină un sold minim de " + minimumBalance);
        }
        super.withdraw(amount);
    }
}
