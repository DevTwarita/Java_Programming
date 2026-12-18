import java.util.*;

class Program_432
{
    public static void main(String A[])
    {
        Queue <Integer> qobj = new LinkedList<Integer>();
        //queue cha reference actual memory linked list allocate karte
        //internally implemented as linked list - doubly linked list

        qobj.add(11); //FIRST
        qobj.add(21);
        qobj.add(51); //LAST

        //first in first out
    
        System.out.println(qobj); //[11,21,51]
        
        System.out.println(qobj.remove()); // 11

        System.out.println(qobj); // [21,51]

        System.out.println(qobj.size()); // 2

        System.out.println(qobj.isEmpty()); // false

        System.out.println(qobj.peek()); //21

        System.out.println(qobj); // [21, 51]

        qobj.clear();
    }
}