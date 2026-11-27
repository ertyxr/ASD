public class BankAccount {
    private static final String DEPOSITOR_NAME_FORMAT = "Вкладчик: %s";
    private static final String ACCOUNT_NUMBER_FORMAT = "Номер счёта: %s";
    private static final String BALANCE_FORMAT = "Баланс: %.2f";
    private static final String INFORMATION_SEPARATOR = ", ";

    private static final String NEGATIVE_INITIAL_BALANCE_MESSAGE =
            "Начальный баланс не может быть отрицательным.";
    private static final String NON_POSITIVE_DEPOSIT_MESSAGE =
            "Сумма пополнения должна быть положительной.";
    private static final String NON_POSITIVE_WITHDRAWAL_MESSAGE =
            "Сумма снятия должна быть положительной.";
    private static final String INSUFFICIENT_FUNDS_MESSAGE =
            "Недостаточно средств на счёте.";

    private static final String DEMO_FULL_FORMAT = "Полная информация: %s%n";
    private static final String DEMO_SHORT_FORMAT = "Сокращённая информация: %s%n";
    private static final String DEMO_AFTER_DEPOSIT_FORMAT = "После пополнения: %s%n";
    private static final String DEMO_AFTER_WITHDRAWAL_FORMAT = "После снятия: %s%n";

    private static final double MINIMUM_INITIAL_BALANCE = 0.0;
    private static final double MINIMUM_ALLOWED_AMOUNT = 0.0;

    private final String depositorName;
    private final String accountNumber;
    private double balance;

    public BankAccount(String depositorName, String accountNumber, double initialBalance) {
        if (initialBalance < MINIMUM_INITIAL_BALANCE) {
            throw new IllegalArgumentException(NEGATIVE_INITIAL_BALANCE_MESSAGE);
        }

        this.depositorName = depositorName;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getDepositorName() {
        return depositorName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= MINIMUM_ALLOWED_AMOUNT) {
            throw new IllegalArgumentException(NON_POSITIVE_DEPOSIT_MESSAGE);
        }

        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= MINIMUM_ALLOWED_AMOUNT) {
            throw new IllegalArgumentException(NON_POSITIVE_WITHDRAWAL_MESSAGE);
        }

        if (amount > balance) {
            throw new IllegalArgumentException(INSUFFICIENT_FUNDS_MESSAGE);
        }

        balance -= amount;
    }

    @Override
    public String toString() {
        String depositorPart = String.format(DEPOSITOR_NAME_FORMAT, depositorName);
        String accountPart = String.format(ACCOUNT_NUMBER_FORMAT, accountNumber);
        String balancePart = String.format(BALANCE_FORMAT, balance);

        return depositorPart + INFORMATION_SEPARATOR + accountPart
                + INFORMATION_SEPARATOR + balancePart;
    }

    public String toShortString() {
        String depositorPart = String.format(DEPOSITOR_NAME_FORMAT, depositorName);
        String accountPart = String.format(ACCOUNT_NUMBER_FORMAT, accountNumber);

        return depositorPart + INFORMATION_SEPARATOR + accountPart;
    }

    public static void main(String[] arguments) {
        String depositorName = "Иванов Иван";
        String accountNumber = "40817810099910004312";
        double initialBalance = 1500.50;
        double depositAmount = 200.0;
        double withdrawalAmount = 500.0;

        BankAccount account = new BankAccount(depositorName, accountNumber, initialBalance);

        System.out.printf(DEMO_FULL_FORMAT, account);
        System.out.printf(DEMO_SHORT_FORMAT, account.toShortString());

        account.deposit(depositAmount);
        System.out.printf(DEMO_AFTER_DEPOSIT_FORMAT, account);

        account.withdraw(withdrawalAmount);
        System.out.printf(DEMO_AFTER_WITHDRAWAL_FORMAT, account);
    }
}