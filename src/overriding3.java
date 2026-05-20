class x1{
    public void configure(String ram,String name,String color,int price){
        System.out.println("parent configure is "+" "+ram+" "+name+" "+color+" "+price);
    }
}
class y1 extends x1{

}
public class overriding3 {
    public static void main(String[] args){
        x1 pa=new x1();
        pa.configure("12GB","vivo","blue",15000);

    }
}











