class A {
    public void demo1()
    {
        System.out.println("Grand parents");
    }
}

class B extends A{
    public void demo2()
        {
        System.out.println("both parents and child");
    }
}
class C extends B{
    public void demo3()
    {
        System.out.println("child");
    }
}
public class multinherit1 {
    public static void main(String[] args){
        C obj=new C();
        obj.demo3();
        obj.demo2();
        obj.demo1();
    }
}
