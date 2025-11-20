package exercice6;

public class BankAccount {
    private String iban;
    private long balanceInCents;

    public BankAccount(String iban, long initialBalance) {
        if (iban == null || iban.isBlank())
            throw new IllegalArgumentException("IBAN invalide");
        if (initialBalance < 0)
            throw new IllegalArgumentException("Solde négatif");

        this.iban = iban;
        this.balanceInCents = initialBalance;
    }

    public void deposit(long amount) {
        if (amount <= 0) throw new IllegalArgumentException("Montant invalide");
        balanceInCents += amount;
    }

    public void withdraw(long amount) {
        if (amount <= 0 || amount > balanceInCents)
            throw new IllegalArgumentException("Retrait impossible");
        balanceInCents -= amount;
    }

    public long getBalanceInCents() {
        return balanceInCents;
    }

    public String getFormattedBalance() {
        return (balanceInCents / 100.0) + " EUR";
    }
}
