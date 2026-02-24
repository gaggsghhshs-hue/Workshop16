package W16;
import java.util.Scanner;

public class Q2
{ public static void main(String[] args)
    {
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter a string:");
    String str= sc.nextLine();
    String trimmed= str.trim();
    System.out.print("Trimming:"+trimmed);
    String trimChar = trimmed.substring(10);
    System.out.println("TrimChar: " + trimChar);
     String[] words = trimmed.split("\\s+"); 
    System.out.println("Words in the string:");
    for (String word : words) {
            System.out.println(word);
        }
        sc.close();
   
    
    
    
}

}
