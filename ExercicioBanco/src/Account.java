public class Account {

    private int number;
    private String holder;
    private double balance;

    public Account (int number, String holder) {
        this.number = number;
        this.holder = holder;
    }
    // construtor caso não haja depósito inicial com sobrecarga

    public Account (int number, String holder, double initialDeposit) {
        this.number = number;
        this.holder = holder;
        deposit(initialDeposit);
    }
    // construtor caso haja depósito inicial com sobrecarga


    public void deposit(double amount) {
        balance += amount;
    }
    // estrutura de depósito

    public void withdraw(double amount) {
        balance -= amount + 5.0;
    }
    // estrutura de saque

    @Override
    public String toString() {
        return "Account "
                +number
                + ", Holder: "
                +holder
                + ", Balance: $"
                + String.format("%.2f", balance);

    }

}