class Student1{
    String name;
    int id;
    double cgpa;
    Student1()
    {
        this.name=name;
        this.id=id;
        this.cgpa=cgpa;
    }
    Student1( String name, int id, double cgpa)
    {
        this.name=name;
        this.id=id;
        this.cgpa=cgpa;
    }
    void display()
    {
        System.out.println("Student's name: "+name+" id: "+id+" cgpa: "+cgpa);
    }
    void updateCGPA(double newCGPA)
    {
        this.cgpa=newCGPA;
    }
}
class info{
    public static void main(String[] args) {
        Student1 s1=new Student1("MIna",001,3.56);
        Student1 s2=new Student1();
        s2.name="raju";
        s2.cgpa=3.23;
        s2.id=002;
        s1.display();
        s2.display();
        s2.updateCGPA(3.77);
        s2.display();

    }
}