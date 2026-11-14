package ie.tus.gitdemo;

public class BankAccount {

    private int balance = 0;

    public int getBalance() {
        return balance;
    }
public void deposit(int amount) {
    // TODO: implement after writing test

    validateAmount(amount);
    balance += amount;
}

public void withdraw(int amount) {
	// TODO: implement after writing test

    validateAmount(amount);

    if (amount > balance) {
        throw new IllegalArgumentException("Insufficient balance");
    }

    balance -= amount;
}

private void validateAmount(int amount) {
    if (amount <= 0) {
        throw new IllegalArgumentException("Amount must be positive");
    }
}
}