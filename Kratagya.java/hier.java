class Person{
    String name;
    int age;
    public Person(String name , int a){
        this.name = name ;
        this.age = a;
    }
    void display(){
        System.out.println("my name is "+name+"("+age+")");
    }
}
class Student extends Person{
  String course;
  int reg_num;
  public Student(String pname , int page , String c , int num){
    super(pname, page);
    this.course = c;
    this.reg_num = num;
  }
  @Override
  void display(){
System.out.println("My name is "+name+"("+age+")");
System.out.println("I am student and my course is " +course+ "("+reg_num+")");
  }
}

class Teacher extends Person{
    String branch;
    double salary;

    public Teacher(String pname, int page, String b , double sal ){
      super(pname,page);
      this.branch = b;
      this.salary = sal;

    }
    @Override
    void display(){
        System.out.println("my name is " +name+ "("+age+")");
        System.out.println("I am taecher of branch "+branch+ " and my salary is "+salary);
    }
}

class Staff extends Person{
    String design;
    String department;
public Staff(String pname, int page,  String dep, String des){
    super(pname,page);
    this.design = des;
    this.department = dep;
}
@Override
void display(){
    System.out.println("my name is "+name+"("+age+")");
    System.out.println("I am staff of VGU and my designition is "+design+" deparment is "+department);
    
}

}
public class hier {

    public static void main(String[] args) {
        Student s = new Student("kamal", 15,"B.tech",3215);
        Teacher t = new Teacher("Jitesh", 20, "Maths", 20000);
        Staff st =  new Staff("Honey", 22, "Manager", "HR");
        s.display();
        t.display();
        st.display();
    }
}
