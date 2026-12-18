import java.util.*;

class Program_435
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

        System.out.println(hobj.contains(51)); //->true
        System.out.println(hobj.contains(55)); //->false
        
        hobj.remove(51);

        System.out.println(hobj.contains(51)); //->false
    }
}

//it uses hash table internally
//hashing is the technique which is used to fetch the data fastest
//hash? ->
//binary tree -> gives fastest lookup 
//red black tree -> worlds fastest lookup