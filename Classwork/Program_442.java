import java.util.*;

class Program_442
{
    public static void main(String A[])
    {
        //Non synchronised
        HashMap<Integer,String> hobj = new HashMap<Integer,String>();

        hobj.put(11 , "Amit");
        hobj.put(12 , "Amit"); //duplicate value
        hobj.put(13 , "Rohit");
        hobj.put(14 , "Pooja");
        hobj.put(13 , "RohitX"); //duplicate key //and overwritten

        System.out.println(hobj);
    }
}

//hashmap vs hashtable
//key cha datatype integer chalto ki kahihi chalto ? -> kahihi chalto
//value pan same as above

//if we dont know if we dont know datastructure is synchronized or not what we can do?
//-> write @synchronized thread