class vehicle{
    String no_wheels;
    String fueltype;
     public vehicle(String no_wheels,String fueltype) {
        this.no_wheels = no_wheels;
        this.fueltype = fueltype;
    }
    public void vehicledetails(){
        System.out.println(no_wheels+" "+ fueltype);
    }
}
class bike extends vehicle{
    String color;
    String regno;

   public bike(String color,String regno,String fueltype,String no_wheels){
        super(fueltype,no_wheels);
        this.color=color;
        this.regno=regno;
    }
    public void bikedetails(){
        System.out.println(color+" "+regno);
    }
}
class rider extends bike {
    int price;
   public rider(String color,int price,String no_wheels,String regno,String fueltype) {
        super(color,no_wheels,fueltype,regno);
        this.price = price;
    }

    public void riderdetails() {
        System.out.println(price+" "+color);
    }
}

public class multinherit2 {
    public static void main(String[] args){
    rider obj1=new rider("red",9000,"2","ka234f","petrol");
    obj1.riderdetails();

    }
}
