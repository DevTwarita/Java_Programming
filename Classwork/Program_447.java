import java.util.*;

class Program_447
{
    public static void main(String A[])
    {
        //Non synchronised
        HashMap<Integer,String> hobj = new HashMap<Integer,String>();

        hobj.put(11 , "Amit");
        hobj.put(12 , "Sagar");
        hobj.put(13 , "Rohit");
        hobj.put(14 , "Pooja");

        System.out.println(hobj);

        //int keys[] = hobj.keySet(); -> does not work

        Set keys = hobj.keySet();

        System.out.println(keys);

        /*for(Integer i : keys)
        {
            System.out.println(i);
        }
        */ //->does not work

        System.out.println(hobj.containsKey(12)); //-> true
        System.out.println(hobj.containsValue("Rohit")); //->true

    }
}