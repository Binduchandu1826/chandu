interface fruits{
    void apple(String color,int price);
    void mango(String name,int price);
    static void apple1(){
        System.out.println("apple is good");

    }
    default void mango1(){
        System.out.println("mango is very sweet");


    }
}
class f implements fruits{
    public void apple(String color,int price){

        System.out.println(color+" "+price);
    }
    public void mango(String name,int price){
        System.out.println(name+" "+price);

    }
    public void mango1(){

    }
    public void apple1(){

    }
        }

        public class interface6 {
    public static void main(String[] args){
        fruits obj=new f();
        obj.apple("red",150);
        obj.mango("kesar",100);
        fruits.apple1();
    }
}
