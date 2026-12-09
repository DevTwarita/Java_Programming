import java.util.*;

class Program_423
{
    public static void main(String A[])
    {
       Vector <Integer> vobj = new Vector<Integer>();
    
        vobj.add(11);
        vobj.add(21);
        vobj.add(51);
        vobj.add(101);
        vobj.add(51);
        
        System.out.println(vobj);
    }
}

//Array list vs linked list? 
//array list internally uses dynamic array
//linkedlist internally uses doubly linked list
//array list uses indexing linked list does not
//array list can be slow linked list is faster in case of insertion
//linked list needs more size than array list

//Vector is synchronized and arraylist is not synchronized
//jar ekhada class synchronized asel tar to slow work karto
//compared to class who is not synchronized

//Arraylist vs Vector?
//if your code is multithreaded use Vector or else use arraylist

//there is key and value for synchronized classes