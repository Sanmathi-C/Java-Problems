import java.util.Scanner;
public class armstrongno{
    public static void main(String args[])
    {
        int arm=0,no,d,a;
        Scanner san=new Scanner(System.in);
        System.out.println("enter the number:");
        no=san.nextInt();//enter the user input
        d=no;//store the original value
        while(no>0)
        {
            a=no%10;//get last digit
            no=no/10;//remove last digit
            arm=arm+a*a*a;//add cube of digit
        }
        if(arm==d)
        {
            System.out.println("armstrong number");
        }
        else
        {
            System.out.println("not armstrong number");
        }
    }
}