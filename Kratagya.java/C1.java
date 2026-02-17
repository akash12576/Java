class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Person's name is: " + name  + " and age is:" + age);
    }

    void classname() {
        System.out.println("Class name is Person");
    }
}

class Schoolstudent extends Person {
    String board;

    public Schoolstudent(String board, String name, int age) {
        super(name, age);
        this.board = board;
    }

    @Override
    void display() {
        System.out.println("board name is:" + board);

    }

    int classname(int a) {
        System.out.println("This is a method created in school student class");
        return a;
    }

}

class Collegestudent extends Schoolstudent {
    int clgid;
    String degree;

    public Collegestudent(int clgid, String degree,String board, String name, int age ) {
        super(board, name, age);
        this.clgid = clgid;
        this.degree = degree;
    }

    @Override
    void display() {
        System.out.println("clgid: " + clgid + " degree: " + degree);
    }

    String classname(String x) {
        System.out.println("This is a method created in college student class");
        return x; 
    }
}

class Construction extends Person {
    String cpname;

    public Construction(String cpname, String name, int age) {
        super(name, age);
        this.cpname = cpname;
    }

    @Override
    void display() {
        System.out.println("Company name:" + cpname);
    }
    double classname (double y){
        System.out.println("This is a method created in construction class");
        return y;
    }
}

class Worker extends Construction {
    double salary;

    public Worker(double salary, String cpname, String name, int age) {
        super(cpname, name, age);
        this.salary = salary;
    }

    @Override
    void display() {
        System.out.println("Wage of worker is: " + salary);
    }
    float classname(float u){
        System.out.println("This is a method created in Worker class");
        return u;
    }
}
public class C1{
    public static void main(String[] args){
        Person p = new Person("Aryan" , 19);
        Schoolstudent s = new Schoolstudent("CBSE","Aryan",19);
        Collegestudent c = new Collegestudent(123,"B.tech","CBSE","Aryan",19);
        Construction co =  new Construction ("Aryan Co.","Aryan" , 19);
        Worker w = new Worker (15000.00,"Aryan Co.","Aryan" , 19);

      p.display();
      p.classname();
      s.display();
      s.classname(1);
      c.display();
      c.classname("hi");
      co.display();
      co.classname(15);
      w.display();
      w.classname(1);

    }
}














