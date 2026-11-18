class Student{
    String name;
    int age;
//    private static Student obj= new Student();
private static Student obj;
    Student(){
        name="XYZ";
        age=19;
        System.out.println("Object Created");

    }
    Student(String name,int age){
        this.name=name;
        this.age=age;
        System.out.println("Object Created");
    }
    static Student getObject(){
        if(obj==null) obj=new Student();
        return obj;

    }


}
public class testSingleton{
    public static void main(String[] args){
        Student s1,s2;
        //s1=new Student();
        //s2=new Student("Prince",22 );
        s1 =Student.getObject();
        s2=Student.getObject();
        System.out.println("s1:"+s1);
        System.out.println("s2"+s2);
        if(s1==s2){
            System.out.println("Both object are same");
        }
        else{
            System.out.println("Both object are different");
        }
    }
}
