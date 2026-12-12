class account {
    protected String holder;
    protected float balance;
    protected float interest;

    account(){
        holder="NA";
        balance=0.0f;
    }
    account(String holder,float balance){
        this.holder=holder;
        this.balance=balance;
    }
    account(account a){
        holder=a.holder;
        balance=a.balance;
    }
    void display(){
        System.out.println("Holder="+holder);
        System.out.println("Balance="+balance);
        System.out.println("Interest="+interest);
    }
    void calc_Interest(){
        interest=0.05f*balance;
    }
    void withdraw(float amt){                       // CHANGED: new method
        if(amt<=balance){
            balance=balance-amt;
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
}

class newAccount extends account {
    private float total;

    newAccount(){
        super();
    }
    newAccount(String holder,float balance){
        super(holder,balance);
    }
    newAccount(newAccount a){
        super(a.holder,a.balance);
    }
    void display(){
        super.display();
        System.out.println("Total="+total);
    }
    void calc_Total(){
        total=balance+interest;
    }
}

public class testAccount {

    public static void main(String[] args) {
        newAccount a1,a2,a3;
        a1= new newAccount("Neha",10000f);
        a2= new newAccount("Karan",20000f);
        a3= new newAccount(a1);

        a1.calc_Interest();
        a1.calc_Total();
        a1.display();

        a2.withdraw(5000f);                         // CHANGED: use withdraw
        a2.calc_Interest();
        a2.calc_Total();
        a2.display();

        a3.calc_Interest();
        a3.calc_Total();
        a3.display();
    }
}