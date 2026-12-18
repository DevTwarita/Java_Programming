import java.util.*;

class Program_429
{
    public static void main(String A[])
    {
        Stack <String> sobj = new Stack <String>();

        System.out.println(sobj.capacity()); // empty stackframes 10
        
        sobj.push("Pune"); //first
        sobj.push("Mumbai");
        sobj.push("Satara");
        sobj.push("Nashik"); //last

        System.out.println(sobj);

    }
}