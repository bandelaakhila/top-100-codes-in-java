import java.util.Scanner;
public class sum{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter the number you want to sum the number: ");
int n = sc.nextInt();
System.out.println(n*(n+1)/2);
}
}