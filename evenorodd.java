import java.util.Scanner;
public class evenorodd{
    public static void main(String args[])
    {
        Scanner san=new Scanner(System.in);
        System.out.println("enter the number:");
        int number=san.nextInt();
        if(number%2==0)
        {
            System.out.println("it is even number");

        }
        else
        {
            System.out.println("it is odd number");
        }
    }
}