import java.util.Scanner;
public class primeno
{
    public static void main(String args[])
    {
        Scanner san=new Scanner(System.in);
        System.out.println("enter the number:");
        int number=san.nextInt();
        if(isprime(number))
        {
            System.out.println(number+"is a prime number");

        }
        else{
            System.out.println(number+"is not a prime number");

        }
        
    }
    public static boolean isprime(int num)
    {
        for(int i=2;i<=num/2;i++)
        {
            if(num%i==0)
            {
                return false;
            }
        }
            return true;
        
    }
}
