import java.util.Scanner;
public class reverseno{
    public static void main(String args[])
    {
        int no,rev=0,r,a;
        Scanner san=new Scanner(System.in);
        System.out.println("enter the numbers:");
        no=san.nextInt();
        a=no;
        while(no>0)
        {
            r=no%10;
            rev=rev*10+r;
            no=no/10;
        }
        System.out.println("Reversed Number:" +rev);
    }
}