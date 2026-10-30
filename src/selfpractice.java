class calculator{
    calculator()
    {

    }
    calculator(String name)
    {

    }
    int add(int a, int b)
    {
        System.out.println(a+b);
        return a+b;
    }
    double add(double a, double b)
    {
        System.out.println(a+b);
        return a+b;
    }
    int add(int a, int b, int c)
    {
        System.out.println(a+b+c);
        return a+b+c;
    }
}
class f{
    static void main() {
        calculator c1= new calculator();
        calculator c2= new calculator("Sadia");
        c1.add(3,4);
        c2.add(3.8,8.8);
        c2.add(1,2,3);
    }
}