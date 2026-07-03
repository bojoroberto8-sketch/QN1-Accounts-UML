public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Bojo Roberto");

        SavingsAccount savings = new SavingsAccount("S001", 100000, 5);

        CurrentAccount current = new CurrentAccount("C001", 50000, 30000);

        customer.addAccount(savings);
        customer.addAccount(current);

        savings.deposit(20000);
        savings.withdraw(50000);
        savings.addInterest();

        current.withdraw(70000);

        customer.displayAccounts();

        System.out.println("Total Worth = UGX "
                + customer.totalWorth());
    }
}
    

