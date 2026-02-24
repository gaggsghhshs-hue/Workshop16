package W16;
import java.util.Scanner;
public class Q3
{
    public static void main(String[] args)
    {
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter a string:");
    String str= sc.nextLine();
    System.out.print("Enter the index to retrieve character: ");
    int index = sc.nextInt();
    sc.nextLine(); 
        if (index >= 0 && index < str.length()) {
            char ch = str.charAt(index);
            System.out.println("Character at index " + index + " is: " + ch);
        } else {
            System.out.println("Invalid index!");
        }
         System.out.print("Enter a character to find its first occurrence: ");
        char searchChar = sc.nextLine().charAt(0);
        int charIndex = str.indexOf(searchChar);
        if (charIndex != -1) {
            System.out.println("First occurrence of '" + searchChar + "' is at index: " + charIndex);
        } else {
            System.out.println("Character not found in the string.");
        }
         System.out.print("Enter a word to check in the string: ");
        String word = sc.nextLine();
        if (str.contains(word)) {
            int wordIndex = str.indexOf(word);
            System.out.println("The string contains \"" + word + "\" at index: " + wordIndex);
        } else {
            System.out.println("The string does not contain \"" + word + "\".");
        }

        
        sc.close();

    
}}
