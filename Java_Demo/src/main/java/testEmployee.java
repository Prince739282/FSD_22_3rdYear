class employee {
    protected String name;
    protected float basic;
    protected float hra;

    employee(){
        name="NA";
        basic=0.0f;
    }
    employee(String name,float basic){
        this.name=name;
        this.basic=basic;
    }
    employee(employee e){
        name=e.name;
        basic=e.basic;
    }
    void display(){
        System.out.println("Name="+name);
        System.out.println("Basic="+basic);
        System.out.println("HRA="+hra);
    }
    void calc_HRA(){
        hra=0.2f*basic;
    }
}

class newEmployee extends employee {
    private float total;

    newEmployee(){
        super();
    }
    newEmployee(String name,float basic){
        super(name,basic);
    }
    newEmployee(newEmployee e){
        super(e.name,e.basic);
    }
    void display(){
        super.display();
        System.out.println("Total="+total);
    }
    void calc_Total(){
        total=basic+hra;
    }
}

public class testEmployee {

    public static void main(String[] args) {
        newEmployee e1,e2,e3;
        e1= new newEmployee("Ravi",10000f);
        e2= new newEmployee("Amit",20000f);
        e3= new newEmployee(e1);

        e1.calc_HRA();
        e1.calc_Total();
        e1.display();

        e2.calc_HRA();
        e2.calc_Total();
        e2.display();

        e3.calc_HRA();
        e3.calc_Total();
        e3.display();
    }
}