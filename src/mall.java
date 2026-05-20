class product{
    String name;
    double price;
    product(String name,double price){
        this.name=name;
        this.price=price;
        }
        public void Details(){
        System.out.println(price);
    }
}
class electronics extends product{
    electronics(String name,double price){
        super(name,price);

    }
    public void discount1(){
        System.out.println(price*0.1);

    }
}
class bags extends product{
    bags(String name,double price){
        super(name,price);

    }
    public void discount2(){
        System.out.println(price*0.15);

    }
}
class fashion extends product{
    fashion(String name,double price){
        super(name,price);

    }
    public void discount3(){
        System.out.println(price*0.2);

    }
}
public class mall {
    public static void main (String[] args){
        electronics obj=new electronics("watch",2000);
        obj.discount1();
    }

}
