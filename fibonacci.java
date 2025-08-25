import java.util.Scanner;
public class fibonacci{
    public static void main(String args[])
    {
        Scanner san=new Scanner(System.in);
        System.out.println("enter the number:");
        int number=san.nextInt();
        int first=0,second=1,next;
        System.out.println("fibonacci series is:");
        for(int i=0;i<=number;i++)
        {
            System.out.println(first+"");
            next=second+first;
            first=second;
            second=next;
        }
    }
}