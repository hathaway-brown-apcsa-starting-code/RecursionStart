
/**
 * Write a description of class Hanoi here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class Hanoi
{
    public static long[] times;
    public static int count;
    
    public static void moveStack (int n, char fromStack, char toStack, char tempStack)
    {
        if (n > 0)
        {
            moveStack(n - 1, fromStack, tempStack, toStack);
            moveDisk(n, fromStack, toStack);
            moveStack(n - 1, tempStack, toStack, fromStack);
        }
    }
    
    public static void moveDisk (int n, char fromStack, char toStack)
    {
        //System.out.println ("Move disk " + n + " from stack " + fromStack + " to stack " + toStack);
        if (n == count)
        {
            times[count] = System.currentTimeMillis();
            System.out.println("First move of disk " + n + " at " + elapsedTime(n));
            count++;
        }
    }
    
    public static double elapsedTime (int n)
    {
        return (times[n] - times[0]) / 1000.0;
    }
    
    public static void main(String[] args)
    {
        Scanner kbd = new Scanner(System.in);
        System.out.print("How many disks?  ");
        int disks = kbd.nextInt();
        
        times = new long[disks + 2];
        count = 0;
        times[0] = System.currentTimeMillis();
        count = 1;
        
        moveStack(disks, 'A', 'C', 'B');
        
        times[disks + 1] = System.currentTimeMillis();
        System.out.println("Total elapsed time: " + elapsedTime (disks + 1));
    }
}
