import java.util.*;

class Program_430
{
    public static void main(String A[])
    {
        Stack <String> sobj = new Stack <String>();
        
        sobj.push("Pune"); //first
        sobj.push("Mumbai");
        sobj.push("Satara");
        sobj.push("Nashik"); //last

        System.out.println(sobj);

        System.out.println(sobj.pop());
        
        System.out.println(sobj);

        System.out.println(sobj.peek()); //value of the last element
        
        System.out.println(sobj);
    }
}