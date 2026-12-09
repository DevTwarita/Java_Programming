import java.util.*;

class Program_409
{
    public static void main(String[] A)
    {
        /*reference*/ArrayList <Integer> aobj = new ArrayList <Integer>(10); //10 here is size
        
        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);

        System.out.println(aobj); //[data] this is array
        System.out.println(aobj.size()); //5
        System.out.println(aobj.contains(151)); //true or false
        System.out.println(aobj.get(2)); //2 is index //51 output
        
        aobj.remove(2);
        //51 is index //exception : Index 51 out of bounds for length 5
        //jar ekhadi data structure duplicate allow karat asel tar remove kartana index pahije
        
        System.out.println(aobj);
    }    
}