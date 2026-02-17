// // 1.
// abstract class Animal{
//     private String name;

//     //constructor
//     public Animal(String name) {this.name = name;}

//     //function to access private variable
//     public String getName(){
//         return name;
//     }

//     //abstract method // hiding implementation
//     public abstract void makeSound();

//     //concrete method
//     public void sleep(){
//         System.out.println(name + " is sleeping");
//     }
// }

// class Dog extends Animal{
//     public Dog(String name) {super(name); }

//     @Override //abstraction method overide
//     public void makeSound(){
//         System.out.println("Barking!");
//     }
// }

// public class Abstraction{
//     public static void main(String[] args) {
//         Animal a = new Dog("Dogesh bhai"); // reference type for abstraction
//         a.makeSound();
//         a.sleep();
//     }
// }

// 2.
//  abstract class car{
//    abstract public void fueltype();
//    public void color(){
//     System.out.println("black");
//    }
//  }

//  class tata extends car{
//     public void fueltype(){
//         System.out.println("diesel");
//     }
//  }

//  public class Abstraction{
    
//     public static void main(String[] args) {    
//         tata nexon = new tata();
//         nexon.fueltype();
//         nexon.color();
//  }
// }

abstract class bike{
    abstract public void tyretype();
    public void model(){
        System.out.println("Splendor");
    }
}

class hero extends bike{
    public void tyretype(){
        System.out.println("tubeless");
    }
}

public class Abstraction{
    public static void main(String [] args){
        hero splendor = new hero();
        splendor.tyretype();
        splendor.model();   
    }
}


