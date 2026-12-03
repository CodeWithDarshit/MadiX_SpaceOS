import java.util.Scanner;

public class program {

  static  void main(String[] args){
    Scanner sc = new Scanner(System.in);System.out.print("Enter Decimal: ");
        long n = sc.nextLong();

        System.out.println("Binary: " + Long.toBinaryString(n));

        System.out.print("Enter Binary: ");
        String b = sc.next();

        System.out.println("Decimal: " + Long.parseLong(b, 2));

        sc.close();
  }
  
}
