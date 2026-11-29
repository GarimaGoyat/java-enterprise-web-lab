class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class InvalidAmountException extends Exception {

    public InvalidAmountException(String message) {
        super(message);
    }
}

class AccountNotFoundException extends Exception {

    public AccountNotFoundException(String message) {
        super(message);
    }
}

class BankAccount {

    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Deposit must be greater than zero");
        }

        balance += amount;
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount)
            throws InvalidAmountException,
                   InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal must be greater than zero");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        balance -= amount;
        System.out.println("Withdrawal successful.");
    }

    public double getBalance() {
        return balance;
    }
}

public class q5 {

    static BankAccount findAccount(String accountNumber)
            throws AccountNotFoundException {

        if (!accountNumber.equals("ACC1001")) {
            throw new AccountNotFoundException(
                    "Account not found");
        }

        return new BankAccount("ACC1001", 5000);
    }

    static void performTransactions()
            throws AccountNotFoundException,
                   InvalidAmountException,
                   InsufficientBalanceException {

        BankAccount account = findAccount("ACC1001");

        account.deposit(1000);
        System.out.println("Balance: " + account.getBalance());

        account.withdraw(2000);
        System.out.println("Balance: " + account.getBalance());

        // This will generate InsufficientBalanceException
        account.withdraw(10000);
    }

    public static void main(String[] args) {

        try {
            performTransactions();

        } catch (AccountNotFoundException e) {
            System.out.println("Account Error: " + e.getMessage());

        } catch (InvalidAmountException e) {
            System.out.println("Amount Error: " + e.getMessage());

        } catch (InsufficientBalanceException e) {
            System.out.println("Balance Error: " + e.getMessage());
        }
    }
}