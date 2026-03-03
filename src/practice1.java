
import java.util.Scanner;

public class practice1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("TASK TO CALCULATE 3 SUBJECT MARKS");
        int sub1 , sub2 , sub3,total;
    
        System.out.println("enter subj 1 marks : ");
        sub1 = sc.nextInt();
        System.out.println("enter sub 2 marks : ");
        sub2 = sc.nextInt();
        System.out.println("enter subj 3 marks :  ");
        sub3 = sc.nextInt();

        total = sub1+sub2+sub3 ;

        System.out.println("total marks : "+total);

    }
}



