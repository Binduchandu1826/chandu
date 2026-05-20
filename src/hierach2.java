class car{
    String color;
    car(String color){
        this.color=color;

    }
    public void cardetails(){
        System.out.println(color);
    }
}
class BMW extends car{
    double price;
    BMW(String color,double price){
        super(color);
        this.price=price;
    }
    public void BMWdetails(){
        System.out.println(color+" "+price);
    }
        }
class AUDI extends car{
    double price1;
    AUDI(String color,double price1){
        super(color);
        this.price1=price1;

    }
    public void AUDIdetails(){
        System.out.println(color+" "+price1);
    }
}
public class hierach2 {
    public static void main(String[] args){
        BMW b=new BMW("white",100000);
        b.BMWdetails();
    }
}
