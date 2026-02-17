
class SectionG1{
   int add(int a, int b){
    return (a+b);
   }

  double marks(double a, double b){
   return ((a/b)*100);
    }

char gradeCalculate(int G){
  if (G > 90) {
    return 'A';
  } else if (G >80) {
    return 'B';
  } else if(G > 70){
    return 'C';
  }
  else if( G>60){
    return 'F';
  }else{
    return 'z';
  }
}
}


public class MethodOverloading{
  public static void main(String[] args){
  SectionG1 p = new SectionG1();
  System.out.println(p.gradeCalculate(72));
  System.out.println(p.add(12,15));
  System.out.println(p.marks(50,100));

}
  }
