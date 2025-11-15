public class Account {
    private float balance;
    public void setBalance(float balance){
       if(balance>0){
           this.balance=balance;
       }
    }
    public void deposit(float amount){
        balance+=amount;
    }
    public void withdraw(float amount){
        balance -=amount;
    }
    public float getBalance(){
        return balance;
    }
}
