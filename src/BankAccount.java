public class BankAccount {
    private String accountNumber;
    private double balance;
    public BankAccount(String accountNumber,double initialBalance) throws InvalidAmountException
    {
        if(initialBalance<0)
        {
            throw new InvalidAmountException("Soldul initial nu poate fi negativ");
        }
        this.accountNumber=accountNumber;
        this.balance=initialBalance;
    }

    public void deposit(double amount) throws InvalidAmountException
    {
        if(amount<=0)
        {
            throw new InvalidAmountException("suma depusa trebuie sa fie pozitiva");
        }
        balance+=amount;
        System.out.println("S-au depus " + amount + " în contul " + accountNumber + ". Sold nou: " + this.balance);
    }

    public void withdraw(double amount) throws InvalidAmountException,InsufficientFundsException
    {
        if(amount<=0)
        {
            throw new InvalidAmountException("Suma de retras trebuie să fie mai mare decât 0.");
        }
        if(amount>balance)
        {
            throw new InsufficientFundsException("Fonduri insuficiente! Sold curent: " +balance);
        }
        balance-=amount;
        System.out.println("S-au retras " + amount + " din contul " + accountNumber + ". Sold nou: " +balance);
    }
    public double getBalance()
    {
        return balance;
    }
    public String getAccountNumber()
    {
        return accountNumber;
    }
}
