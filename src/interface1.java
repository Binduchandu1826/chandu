interface P{
    void html();
    void node();
}
class P1 implements P{
    public void html(){
        System.out.println("hello html");
    }
    public void node(){
        System.out.println("hello node");
    }

}
public class interface1 {
    public static void main(String[] args){
        P obj=new P1();
        obj.html();
        obj.node();
    }
}
