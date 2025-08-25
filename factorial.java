import java.util.Scanner;
public class factorial{


public static void main(String args[])
{
  int factorial=1;
  Scanner san=new Scanner(System.in);
  System.out.println("enter the number:");
  int num=san.nextInt();
  for(int i=1;i<=num;i++)
  {
    factorial=factorial*i;
    System.out.println("factorial number is:"+factorial);
  }
}
}