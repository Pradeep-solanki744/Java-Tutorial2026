import java.util.*;

public class userinput
{
    public static void main (System [] args)
    {
        try (Scanner Sc = new Scanner (System.in)) {
            int a = Sc. nextInt();
            int b = Sc. nextInt();
            int sum = a+b;
            System.out.println(sum);
        }

    }

}