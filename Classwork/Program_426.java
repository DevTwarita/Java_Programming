import java.util.*;

class Program_426
{
    public static void main(String A[])
    {
        //Synchronized (Thread Safe)
       Vector <Integer> vobj = new Vector<Integer>(20);
    
        vobj.add(11);
        vobj.add(21);
        vobj.add(51);
        vobj.add(101);
        
        System.out.println(vobj);

        System.out.println(vobj.size()); //4 //how many element
        System.out.println(vobj.capacity()); //20 -> total kiti basu shakte
    }
}