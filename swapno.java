import java.util.Scanner;
public class swapno{
    public static void main(String args[])
    {
        Scanner san=new Scanner(System.in);
        System.out.println("enter the first no:");
        int a=san.nextInt();
        System.out.println("enter the second no:");
        int b=san.nextInt();
        System.out.println("before swap the number:a="+a+",b="+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("after swap the number :a="+a+",b="+b);
    }
}