import java.util.Scanner;

public class simple{
      public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter a principal:");
double principal = sc.nextDouble();

System.out.println("enter a rate:");
double rate = sc.nextDouble();

System.out.println("enter a time:");
double time = sc.nextDouble();

double interest = (principal * rate * time)/100;
System.out.println("simple interest:" + interest);
sc.close();
}
}