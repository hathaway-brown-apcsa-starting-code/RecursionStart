
/**
 * Implements a MergeSort with an ArrayList of Integers
 *
 * @author (your name)
 * @version (a version number or a date)
 */

import java.util.ArrayList;

public class MergeSortCode
{
  
    // Sorts the list using a MergeSort algorithm!
    public static void mergeSort(ArrayList<Integer> list)
    {
        // Base case: list of length 1 is already sorted
        
        
        // Recursive case:
        //   Step one: split the list into two lists
        
        
        //   Step two: Sort the two lists
        
        
        //   Step three: Merge the two sorted lists back to one
        
    }
    
    
    public static void main(String[] args)
    {
        ArrayList<Integer> nums = new ArrayList<Integer>();
        for (int i = 0; i < 20; i++)
        {
            nums.add((int)(Math.random() * 100));
        }
        mergeSort(nums);
    }
}
