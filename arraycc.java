import java.util.*;
public class arraycc {
    public static void main(String args[])
    {
       int marks[]=new int[100];
       Scanner SC =new Scanner(System.in);
       marks [0] = Sc.nextInt();
       marks [1] = sc.nextInt();
       marks [2] = sc.nextInt();
       
       System .out.println("phy: "+ marks[0]);
       System .out.println("chem: "+ marks[1]);
       System .out.println("eng: "+ marks[2]);


       // update operation 
       //marks[2]=65;
       //System.out.println("chem" + marks[2]);
     
      // marks change
       //marks[2] = marks[2] + 3;
       //System.out.println("eng:" + marks[2]);
    }
    
}        