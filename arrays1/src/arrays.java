import java.sql.SQLOutput;
import java.util.*;
public class arrays{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String a=sc.next();
        try
        {
            int n=Integer.parseInt(a);
            System.out.println("Number");
        }catch(NumberFormatException e)
        {
            System.out.println("String");
        }

    }
}