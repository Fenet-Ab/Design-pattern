//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var account = new Account();
        account.setBalance(500);
        account.deposit(500);
        account.withdraw(200);
        System.out.println(account.getBalance());


    }
}