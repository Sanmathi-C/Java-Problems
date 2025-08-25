import java.util.Scanner;
public class noofdigits{
    public static void main(String args[])
    {
        int no=0,a=0;
        Scanner san=new Scanner(System.in);
        System.out.println("enter any number:");
        no=san.nextInt();
        if(no<0)
        {
            no=no* -1;
        }
        else if(no==0)
        {
            no=1;
        }
        while(no>0)
        {
            no=no/10;
            a++;
        }
        System.out.println("number of digits in given number:" +a);    }
}