class abc{
    public void java(){
        System.out.println("parent data");
    }
}
class b5 extends abc{
    public void react(){
        System.out.println("child1 data");
    }
}
class c5 extends abc{
    public void script(){
        System.out.println("child2 data");
    }
}
public class hierarch {
    public static void main(String[] args){
        b5 obj5=new b5();
        obj5.react();
    }
}
