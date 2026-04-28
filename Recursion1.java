
/**
 * Some examples of Recursion to explore!
 *
 * @author  Michael Buescher @ Hathaway Brown
 * @version 2026
 */
public class Recursion1
{
    // This is what happens when you don't get it right
    public static void songThatNeverEnds()
    {
        System.out.println("This is the song that never ends");
        System.out.println(" And it goes on and on my friends!");
        System.out.println("  Some people started singing it not knowing what it was");
        System.out.println("   And they'll continue singing it forever just because");
        
        songThatNeverEnds();
    }
    
    // Why does this work when songThatNeverEnds doesn't?
    public static void bottlesOfBeer(int n)
    {
        if (n >= 1)
        {
            System.out.println(n + " bottles of beer on the wall - ");
            System.out.println(n + " bottles of beer!");
            System.out.println("You take two down, pass them around, ");
            System.out.println((n - 1) + " bottles of beer on the wall!");
            
            bottlesOfBeer(n - 1);
        }   
    }
    
    // What happens here?
    // Modify this by moving the print statement to the beginning. What happens?
    // Now have the print statement at the beginning AND the end. What happens?
    public static void sayWhat(int n)
    {
        if (n >= 10)
        {
            sayWhat(n / 10);
        }
        System.out.print((n % 10) + " ");
    }
    
    // What does this code count?
    // Modify it so that it counts ...
    //     The sum of the digits
    //     The number of 7's in n
    //     The number of odd numbers in n
    public static int countWhat(int n)
    {
        if ((n / 10) == 0)
        {
            return 1;
        }
        else
        {
            return 1 + countWhat(n / 10);
        }
    }
    
        
    // Write a method that counts the number of occurrences of target in str
    public static int countWhatString(String str, String target)
    {
        return 0;
    }
    
    // Write a recursive method that implements Euler's algorithm for finding
    // the greatest common factor of two numbers.
    //  -- If they are equal, that's the gcf
    //  -- otherwise, subtract the smaller from the larger and find THEIR gcf
    public static int gcf (int a, int b)
    {
        return 0;
    }
    
    public static void main (String[] args)
    {
        //songThatNeverEnds();
        bottlesOfBeer(99);
    }
}
