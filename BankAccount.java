public class BankAccount {
    private int accountNumber;
    private double balance;
    private double interestRate;
    private int months;

    /**
     * Constructs a bank account with default values.
     */
    public BankAccount() {
        this.accountNumber = 1;
        this.balance = 0.0;
        this.interestRate = 0.0;
        this.months = 0;
    }

    /**
     * Constructs a bank account with the given details.
     * 
     * @param accountNumber the account number to be set
     * @param balance       the balance to be set
     */
    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.interestRate = 0.0;
        this.months = 0;
    }

    /**
     * Retrieves the account number associated with this account.
     */
    public int getAccountNumber() {
        return accountNumber;
    }

    /**
     * Sets the account number for the account.
     *
     * @param accountNumber the account number to be set
     */
    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    /**
     * Retrieves the current balance.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the balance of the account.
     *
     * @param balance the new balance to be set
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Retrieves the account interest rate.
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the interest rate for the account.
     *
     * @param interestRate the interest rate to be set in decimal form
     */
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Retrieves the number of months the account existed.
     */
    public int getMonths() {
        return months;
    }

    /**
     * Sets the number of months for the account.
     *
     * @param months the number of months to be set
     */
    public void setMonths(int months) {
        this.months = months;
    }

    /**
     * Deposits money into the account.
     * 
     * @param amount the amount to be deposited
     */
    public void deposit(double amount) {
        this.balance += amount;
    }

    /**
     * Withdraws money from the account.
     * 
     * @param amount the amount to be withdrawn
     */
    public void withdraw(double amount) {
        this.balance -= amount;
    }

    /**
     * Calculates the interest on the account based on simple interest rate.
     */
    public double interest() {
        // A = P(1 + rt) where A = total balance, P = principal, r = interest rate, t = time in years
        // we are only concerned with the amount earned so we just multiply by the interest rate and time
        return this.balance * this.interestRate * this.months/12.0;
    }

    /**
     * Returns a string representation of the bank account.
     */
    public String toString() {
        return String.format(
                "#%d has a total balance of $%.2f. The account has been active for %d months, and with an interest rate of %f%%, the interest earned is $%.2f.",
                this.accountNumber, this.balance, this.months, this.interestRate*100, this.interest());
    }
}