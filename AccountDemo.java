public class AccountDemo {
    public static void main(String[] args) {
        Account acc = new Account(100);

        try {
            acc.withdraw(50);   // works
            acc.withdraw(100);  // throws exception
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
