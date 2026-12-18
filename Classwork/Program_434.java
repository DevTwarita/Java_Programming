import java.util.*;

class Program_434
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

//for hashset -> jya data structures madhe duplicate allowed nastat tithe ordering maintained naste
//jithe order maintain nahi hot tithe index dili jat nai or it is not needed as we dont know where the data is stored at!
//array list, linkedlist, hashset, vector can be compared but stack and queue is not comparable with hashset
//fast lookup -> contains()