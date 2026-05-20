class market{
   private String pname="apple";
     private int price=150;

     public String getpname(){
     return pname;
     }
     public int getprice(){
         return price;
     }
     public void setpname(String pname){
         this.pname=pname;
     }
    public void setprice(int  price){
        this.price=price;

    }
}
public class encapuslation1 {
    public static void main(String[] args){
     market obj=new market();
     System.out.println("old product"+" "+obj.getpname());
        System.out.println("old price"+" "+obj.getprice());
        System.out.println();
        obj.setpname("mango");
        obj.setprice(250);
        System.out.println("new product"+" "+obj.getpname());
        System.out.println("new price"+" "+obj.getprice());


    }
}
