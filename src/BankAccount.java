public class BankAccount {
    private double balance =1000;
    public void deposit(double amount){
       if(amount > 0){
           this.balance += amount;
       }
    }
    public void withdraw(double amount){
        if(amount > 0&&amount <= balance){
            this.balance -= amount;
        }
    }
    public double getBalance(){
        return this.balance;
    }

}
