class Axisbank{
    String acholdername;
    private double balance;
    public Axisbank(String name, double amount){
        this.acholdername=name;
        this.balance=amount;
    }

    public double getbalance(){
        return balance;
    }
    public void deposite(double amt){
        if (amt>0){
            balance+=amt;
            System.out.println("Deposited: "+amt);
        }else{
            System.out.println("Invalid amount");
        }
    }
    public void withdraw(double amt){
        if(amt>0 && amt<=balance){
            balance-=amt;
            System.out.println("withdrawn balaance: "+amt);
        }else{
            System.out.println("invalid Amount");
        }
    }
}
public class main {
    public static void main(String[] args){
        Axisbank a=new Axisbank("Dharmesh jagrat",50000);
        System.out.println("Current balance: "+a.getbalance());
        a.deposite(1950);
        System.out.println("Current balance: "+a.getbalance());
        a.withdraw(1950);
        System.out.println("Current balance: "+a.getbalance());
    }
}