public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Livingstone");

        SavingsAccount savings =
                new SavingsAccount("S001", 100000, 5);

        CurrentAccount current =
                new CurrentAccount("C001", 50000, 20000);

        savings.deposit(20000);
        savings.withdraw(50000);
        savings.addInterest();

        current.withdraw(60000);

        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println(savings.generateStatement());
        System.out.println();

        System.out.println(current.generateStatement());
        System.out.println();

        System.out.println("Customer Total Worth: "
                + customer.totalWorth());
    }
}