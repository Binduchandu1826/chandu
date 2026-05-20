class spaces{
    public void area(int side)
    {
        System.out.println("area of square is  "+side*side);
    }
    public void area(int l,int b)
    {
        System.out.println("area of rectangle is "+l*b);
    }
    public void area(double r)
    {
        System.out.println("area of circle is "+3.14*r);
    }
}
public class overloading1 {
    public static void main(String[] args){
        spaces s=new spaces();
        s.area(8,9);
        s.area(7);
        s.area(4.6);
    }

}
