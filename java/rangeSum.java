import java.util.Scanner;
public class rangeSum{
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
Scanner sc = new Scanner(System.in);
int a = scanner.nextInt();
int b = sc.nextInt();
int sum = 0;
for ( int i=a ; i <= b ; i++)
sum = sum + i;
System.out.println("The sum is"  +sum);
}
}