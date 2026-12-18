import java.util.*;

class Program_431
{
    public static void main(String A[])
    {
        Stack <String> sobj = new Stack <String>();
        
        System.out.println(sobj.empty());// rikama ahe ka? -> true

        sobj.push("Pune"); //first
        sobj.push("Mumbai");
        sobj.push("Satara");
        sobj.push("Nashik"); //last

        //LIFO - last in first out for stack

        System.out.println(sobj.empty());// rikama ahe ka? -> false

        System.out.println(sobj);

        System.out.println(sobj.search("Satara"));// is it there? returns Index -> 2

        System.out.println(sobj.search("Sangali")); // -1

        sobj.clear();
    }
}