class x{
     public void configure(String ram,String name,String color,int price){
         System.out.println("parent configure is "+" "+ram+" "+name+" "+color+" "+price);
     }
}
class y extends x{
    public void configure(String ram,String name,String color,int price){
        System.out.println("child configure is "+" "+ram+" "+name+" "+color+" "+price);
    }

}
public class overriding2 {
    public static void main(String[] args){
        x pa=new x();
        pa.configure("12GB","vivo","blue",15000);
        y pb=new y();
        pb.configure("8GB","nokia","black",1000);


    }
}
