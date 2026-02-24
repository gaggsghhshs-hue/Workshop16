package W16;

import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String text="hello   World";
        String trimmedString= text.trim();
        String[] words=trimmedString.split("\\s");
        StringBuilder sb= new StringBuilder();
        for(int i=0;i< words.length;i++){
        String first=words[i].substring(0,1).toUpperCase();
        String rest=words[i].substring(1).toLowerCase();
        sb.append(first).append(rest).append(" ");
        }
        System.out.println(sb.toString().trim());
        

    
    }
}
