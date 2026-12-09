class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    @Override //base class madhe method ahe tari detay so override
    public String toString()
    {
        return Rno+" | "+Name+" | "+Marks+" | "+City;
    }
}

class Program_418
{
    public static void main(String A[])
    {
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.Name = "Amit";
        sobj.Marks = 89.78f;
        sobj.City = "Pune";

        System.out.println(sobj); //Implicit call to toString
        
    }    
}
//frequent insertion and deletion asel tar linked list if else arraylist