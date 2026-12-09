import java.util.*;

class Program_406
{
    public static void main(String[] A)
    {
        /*reference*/ArrayList <Integer> aobj = new ArrayList <Integer> (); //wrapper class needed as a parameter
        
        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(51); //yes duplicate works
        aobj.add(101);
        aobj.add(111);

        System.out.println(aobj); //[data] this is array
    }    
}
