package D10A10;

public class Bankaccountthread {
    private int balance = 1000;
    public synchronized void deposit(int amount){
        balance += amount;
        System.out.println(Thread.currentThread().getName()+ "Deposit:  "+ amount + "| Balance: " + balance);
    }
    public synchronized void withdraw(int amount){
        if(balance>=amount){
            balance-=amount;
            System.out.println(Thread.currentThread().getName()+"Withdraw: "+ amount + "| Balance: " + balance);
        }else {
            System.out.println(Thread.currentThread().getName()+"Insufficient balance");
        }
    }
}
class BankUser extends Thread{
     Bankaccountthread account;
     BankUser(Bankaccountthread account, String name){
         super(name);
         this.account=account;
     }
     public void run(){
         account.deposit(400);
         account.withdraw(500);
     }
}
class BankTansection{
    public static void main(String[] args) {
        Bankaccountthread account = new Bankaccountthread();
        BankUser u1 = new BankUser(account, "Bhushan   ---> ");
        BankUser u2 = new BankUser(account, "Raj       ---> ");
        BankUser u3 = new BankUser(account, "Prathmesh ---> ");
        u1.start();
        u2.start();
        u3.start();
    }
}