class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    public Student(int A, String B, float C, String D)
    {
        this.Rno = A;
        this.Name = B;
        this.Marks = C;
        this.City = D;        
    }

    @Override //base class madhe method ahe tari detay so override
    public String toString()
    {
        return Rno+" | "+Name+" | "+Marks+" | "+City;
    }    
}

class Program_419
{
    public static void main(String A[])
    {
        Student sobj1 = new Student(11, "Amit", 89.78f, "Pune");
        Student sobj2 = new Student(12, "Pooja", 78.78f, "Mumbai");
        Student sobj3 = new Student(13, "Rahul", 80.78f, "Satara");
        Student sobj4 = new Student(14, "Kalpana", 90.78f, "Pune");

        System.out.println(sobj1); //Implicit call to toString
        System.out.println(sobj2); //Implicit call to toString        
        System.out.println(sobj3); //Implicit call to toString        
        System.out.println(sobj4); //Implicit call to toString        
      
    }    
}
//frequent insertion and deletion asel tar linked list if else arraylist