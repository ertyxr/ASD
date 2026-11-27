import java.util.ArrayList;
import java.util.List;

public class Bank {
    private static final String ACCOUNT_NOT_FOUND_MESSAGE = "Счёт с таким именем не найден: %s";
    private static final String TOTAL_BALANCE_FORMAT = "Общий баланс: %.2f%n";
    private static final String ACCOUNT_COUNT_FORMAT = "Количество клиентов: %d%n";
    private static final String ALL_ACCOUNTS_HEADER = "Все счета:";

    private static final String DEMO_TOTAL_BALANCE_MESSAGE = "Итоговый баланс банка:";
    private static final String DEMO_ACCOUNT_COUNT_MESSAGE = "Итоговое число клиентов:";

    private final List<BankAccount> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public BankAccount findByName(String depositorName) {
        for (BankAccount account : accounts) {
            if (account.getDepositorName().equals(depositorName)) {
                return account;
            }
        }

        return null;
    }

    public void closeByName(String depositorName) {
        BankAccount account = findByName(depositorName);

        if (account == null) {
            System.out.println(String.format(ACCOUNT_NOT_FOUND_MESSAGE, depositorName));
            return;
        }

        accounts.remove(account);
    }

    public void printAllAccounts() {
        System.out.println(ALL_ACCOUNTS_HEADER);

        for (BankAccount account : accounts) {
            System.out.println(account);
        }
    }

    public double getTotalBalance() {
        double total = 0.0;

        for (BankAccount account : accounts) {
            total += account.getBalance();
        }

        return total;
    }

    public int getAccountCount() {
        return accounts.size();
    }

    public void printTotalBalance() {
        System.out.printf(TOTAL_BALANCE_FORMAT, getTotalBalance());
    }

    public void printAccountCount() {
        System.out.printf(ACCOUNT_COUNT_FORMAT, getAccountCount());
    }

    public static void main(String[] arguments) {
        String firstDepositorName = "Иванов Иван";
        String firstAccountNumber = "40817810099910004312";
        double firstInitialBalance = 1500.50;

        String secondDepositorName = "Петров Пётр";
        String secondAccountNumber = "40817810099910009999";
        double secondInitialBalance = 2500.00;

        Bank bank = new Bank();

        bank.addAccount(new BankAccount(firstDepositorName, firstAccountNumber, firstInitialBalance));
        bank.addAccount(new BankAccount(secondDepositorName, secondAccountNumber, secondInitialBalance));

        bank.printAllAccounts();
        bank.printTotalBalance();
        bank.printAccountCount();

        bank.closeByName(firstDepositorName);

        System.out.println(DEMO_TOTAL_BALANCE_MESSAGE);
        bank.printTotalBalance();

        System.out.println(DEMO_ACCOUNT_COUNT_MESSAGE);
        bank.printAccountCount();
    }
}