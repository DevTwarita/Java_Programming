import java.util.*;

class Program_410
{
    public static void main(String[] A)
    {
        /*reference*/ArrayList <String> aobj = new ArrayList <String>(10); //10 here is size
        
        aobj.add("PPA");
        aobj.add("LB");
        aobj.add("Python");
        aobj.add("LSP");
        aobj.add("Angular");

        System.out.println(aobj); //[data] this is array
        System.out.println(aobj.size()); //5
        System.out.println(aobj.contains("LSP")); //true or false
        System.out.println(aobj.get(2)); //2 is index //51 output
        
        aobj.remove(2);
        //51 is index //exception : Index 51 out of bounds for length 5
        //jar ekhadi data structure duplicate allow karat asel tar remove kartana index pahije
        
        System.out.println(aobj);
    }    
}