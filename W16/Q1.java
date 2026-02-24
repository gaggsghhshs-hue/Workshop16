package W16;
import java.util.Scanner;
public class Q1
{
    public static void main(String[] args)
    {
    Scanner sc= new Scanner(System.in);
    System.out.print("Enterthe first string:");
    String str1= sc.nextLine();
    System.out.print("Enter the second string:");
    String str2= sc.nextLine();
    String combined=str1.concat(str2);
    System.out.print("Combined String:"+ combined);
     System.out.print("Enter the third sting:");
    String str3= sc.nextLine();
    if(combined.equals(str3))
    {
    System.out.print("The combined string is:");
    
    }else
    {
      System.out.print("Wrong");
    }
    sc.close();
    
    
    }
    
}
