import java.util.Scanner;

public class Example {
    public static void main(String[] args) {
        //A Simple Hello World
        Scanner sc =new Scanner(System.in);
        System.out.println("Question-1: Arithematic Operator");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int sum=num1+num2;
        int diff=num1-num2;
        int mul=num1*num2;
        int rem=num1%num2;
        
        System.out.println("Sum="+sum);
        System.out.println("Sum="+diff);
        System.out.println("Sum="+mul);
        System.out.println("Sum="+rem);
        
        System.out.println("Question-2:Logical Operator");
        
        int cgpa=sc.nextInt();
        boolean backlogs=sc.nextBoolean();
        
        if(cgpa>=7 && backlogs==false){
            System.out.println("Eligible for placements");
        }else{
            System.out.println("Not Eligible for placements");
        }
    }
}