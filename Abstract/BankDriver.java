package Abstract;

public class BankDriver {
    public static void main(String[] args) {
        sbiBank sb =new sbiBank();
        Bank b =sb; //upcasting
        System.out.println("Current balance is = "+b.checkBal());
        System.out.println("withdrawal amount is "+b.withdraw(  1000));
        System.out.println("After withdrawal amount is ="+b.checkBal());
        System.out.println("Deposit amount is = "+b.deposit(2000));
        System.out.println("Total balance is = "+b.checkBal());
    }

}
