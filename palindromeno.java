import java.util.Scanner;

public class palindromeno {
    public static void main(String[] args) {
        int num, rev = 0, remainder, original;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        num = sc.nextInt();

        original = num; // store the original number

        // reverse the number
        while (num != 0) {
            remainder = num % 10;     // get last digit
            rev = rev * 10 + remainder; // build reversed number
            num = num / 10;           // remove last digit
        }

        // check palindrome
        if (original == rev) {
            System.out.println(original + " is a Palindrome number.");
        } else {
            System.out.println(original + " is NOT a Palindrome number.");
        }
    }
}
