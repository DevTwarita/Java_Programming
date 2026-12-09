import java.util.*;

class Program_414
{
    public static void main(String[] A)
    {
        ArrayList <Integer> aobj = new ArrayList <Integer>(10);
        
        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);
        
        Iterator iobj = aobj.iterator(); // Iterator iobj = new Iterator(); asa nahi lihat here

        while(iobj.hasNext())
        {
            System.out.println(iobj.next());   
        }        
    }    
}

//Iterator and Enumerator are inbuilt classes

//If there is index we can easily access and fetch data
//but there are data structure which do not have index
//we can use iterator for such Data structures

//Iterator have two methods : hasnext and