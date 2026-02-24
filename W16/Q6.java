package W16;
public class Q6
{
      public static void main(String[] args) {
        String text="hello";
        String trimmedWord= text.trim();
        StringBuilder sb= new StringBuilder();
        for(int i=trimmedWord.length()-1;i>=0;i--)
        {
        sb.append(trimmedWord.charAt(i));
        }
        String reversed = sb.toString();
        System.out.println("Reversed string: " + reversed);
        
        

        
        }
}
  