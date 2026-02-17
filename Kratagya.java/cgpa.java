import java.util.Scanner;

abstract class Cgpa {
    public abstract double Sgpa(int m1, int m2, int m3, int m4, int m5);
    public abstract void Avggpa(double cgpa1, double cgpa2);
}

class CalcGpa extends Cgpa {
    int m1, m2, m3, m4, m5;

    public CalcGpa(int m1, int m2, int m3, int m4, int m5) {
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
        this.m4 = m4;
        this.m5 = m5;
    }

    @Override
    public double Sgpa(int m1, int m2, int m3, int m4, int m5) {
        int total = m1 + m2 + m3 + m4 + m5;
        double gpa = ((double) total / 500) * 4; 
        return gpa;
    }

    @Override
    public void Avggpa(double c1, double c2) {
        double averagegpa = (c1 + c2) / 2;
        System.out.println("Your Average GPA is: " + averagegpa);
    }
}

public class cgpa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your following subject marks:");
        System.out.println("Enter marks for subject 1:");
        int m1 = sc.nextInt();
        System.out.println("Enter marks for subject 2:");
        int m2 = sc.nextInt();
        System.out.println("Enter marks for subject 3:");
        int m3 = sc.nextInt();
        System.out.println("Enter marks for subject 4:");
        int m4 = sc.nextInt();
        System.out.println("Enter marks for subject 5:");
        int m5 = sc.nextInt();
        CalcGpa firstSemester = new CalcGpa(m1, m2, m3, m4, m5);
        double cgpa1 = firstSemester.Sgpa(m1, m2, m3, m4, m5);
        System.out.println("Your GPA for the first semester is: " + cgpa1);
        System.out.println("\nEnter marks for the second semester:");
        System.out.println("Enter marks for subject 1:");
        int m6 = sc.nextInt();
        System.out.println("Enter marks for subject 2:");
        int m7 = sc.nextInt();
        System.out.println("Enter marks for subject 3:");
        int m8 = sc.nextInt();
        System.out.println("Enter marks for subject 4:");
        int m9 = sc.nextInt();
        System.out.println("Enter marks for subject 5:");
        int m10 = sc.nextInt();
        CalcGpa secondSemester = new CalcGpa(m6, m7, m8, m9, m10);
        double cgpa2 = secondSemester.Sgpa(m6, m7, m8, m9, m10);
        System.out.println("Your GPA for the second semester is: " + cgpa2);
        firstSemester.Avggpa( cgpa1 , cgpa2);
    }
}