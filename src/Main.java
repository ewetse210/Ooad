public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Ewetse", "Ndala", "Mochudi");
        Account savings = new SavingsAccount("674956719", 70000, "Main Branch Mochudi");
        Account investment = new InvestmentAccount("67495626719", 2000, "Main Branch Mochudi");
        Account cheque = new ChequeAccount("67495626719", 5000, "Main Branch Mochudi", "Ewetse Ndala", "577 KGE Matsieng");

        customer.addAccount(savings);
        customer.addAccount(investment);
        customer.addAccount(cheque);

        investment.deposit(2000);;
        ((InterestBearing) investment).applyInterest();

        System.out.println("Investment Balance: " + investment.getBalance());
    }
}