import java.util.Scanner;
public class num{
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
System.out.println("enter a number: ");
double number=scanner.nextDouble();
if (number>0){
System.out.println("positive number");
}
else if (number < 0){
System.out.println("negative number ");
}
else{
System.out.println("zero");
}
scanner.close();
}
}