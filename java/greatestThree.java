import java.util.Scanner;
public class greatestThree{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
Scanner scanner= new Scanner(System.in);
Scanner sca=new Scanner(System.in);
int a = sc.nextInt();
int b = scanner.nextInt();
int c = sca.nextInt();
if(a>=b && a>=c){
System.out.println("a is greater than b and c");
}
else if(b>=a && b>=c){
System.out.println("b is greater than a and c");
}
else{
System.out.println("c is  greater than a and b");
}
}
}
