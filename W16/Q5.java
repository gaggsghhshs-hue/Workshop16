package W16;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter the initial string: ");
        String firstString = sc.nextLine();

        
        StringBuilder sb = new StringBuilder(firstString);

      
        System.out.print("Enter the second string to append: ");
        String secondString = sc.nextLine();

       
        sb.append(secondString);

    
        System.out.print("Enter an integer to append: ");
        int number = sc.nextInt();
        sb.append(number);

        System.out.print("Enter a special character to append: ");
        char specialChar = sc.next().charAt(0);
        sb.append(specialChar);

      
        System.out.println("Final modified string: " + sb.toString());

      
    }
}
