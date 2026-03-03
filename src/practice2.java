import java.util.Scanner;

public class practice2{
    public static void main(String[] args) throws Exception {
        System.out.println("Calculate CGPA");
        int mark1 , mark2, mark3,totalmarks;
        double   cgpa;

        Scanner sc = new Scanner(System.in);

        System.out.println("enter marks of subject 1 : ");
        mark1 = sc.nextInt();
        System.out.println("enter marks of subject 2 : ");
        mark2 = sc.nextInt();
        System.out.println("enter marks of subject 3 : ");
        mark3 = sc.nextInt();
         

        totalmarks = mark1+mark2+mark3;

        cgpa = (totalmarks/75) ;

        System.out.println("cgpa of student is : "+cgpa);


    }
} 