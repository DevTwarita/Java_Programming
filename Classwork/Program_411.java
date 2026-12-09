import java.util.*;

class Program_411
{
    public static void main(String[] A)
    {
        /*reference*/ArrayList <Float> aobj = new ArrayList <Float>(); //10 here is size
        
        aobj.add(10.2f);
        aobj.add(20.5f);
        aobj.add(30.5f);
        aobj.add(40.5f);
        aobj.add(50.5f);

        System.out.println(aobj); //[data] this is array
        System.out.println(aobj.size()); //5
        System.out.println(aobj.contains(70.5)); //true or false
        System.out.println(aobj.get(2)); //2 is index //51 output
        
        aobj.remove(2);
        //51 is index //exception : Index 51 out of bounds for length 5
        //jar ekhadi data structure duplicate allow karat asel tar remove kartana index pahije
        
        System.out.println(aobj);
    }    
}