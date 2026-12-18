import java.util.*;

class Program_437
{
    public static void main(String A[])
    {
        HashSet <Integer> hobj = new HashSet<Integer>();
        
        hobj.add(11);
        hobj.add(21);
        hobj.add(51);
        hobj.add(101);
        hobj.add(51); //no duplicates allowed

        
        System.out.println(hobj); //sequence maintained rahat nahi
    }
}