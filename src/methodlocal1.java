class mn{
    void a(){
        class nm{
          void b(){
              System.out.println("method local class");
          }
        }
        nm o=new nm();
        o.b();
    }
}
public class methodlocal1 {
    public static void main(String[] args){
        mn obj=new mn();
        obj.a();
    }
}
