class zepto extends Thread {
    String id;
    String pname;
    int price;
    zepto(String id,String pname,int price){
        this.id=id;
        this.pname=pname;
        this.price=price;
    }
    public void run(){
        System.out.println("order confirmed with order id of zepto "+id);
        try{
            Thread.sleep(2000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("order is packing of zepto");
        try{
            Thread.sleep(2000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("order is on the way of zepto");
        System.out.println("product details of zepto");
        try{
            Thread.sleep(3000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println(pname+" "+price);


    }
}
class instmart extends Thread {
    String id;
    String pname;
    int quantity;
    instmart(String id,String pname,int quantity){
        this.id=id;
        this.pname=pname;
        this.quantity=quantity;
    }
    public void run(){
        System.out.println("order confirmed with order id of instmart "+id);
        try{
            Thread.sleep(4000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("order is shipped from instmart");
        try{
            Thread.sleep(8000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("order is delivery from instmart");
        System.out.println("product details of instamart");
        try{
            Thread.sleep(4000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println(pname+" "+quantity);


    }
}
class bigbasket extends Thread {
    String id;
    String pname;
    String color;
    bigbasket(String id,String pname,String color){
        this.id=id;
        this.pname=pname;
        this.color=color;
    }
    public void run(){
        System.out.println("order confirmed with order id of bigbasket "+id);
        try{
            Thread.sleep(6000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("order is shipped of bigbasket");
        try{
            Thread.sleep(6000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("order is delivered in 2 days from bigbasket");
        System.out.println("product details of bigbasket");
        try{
            Thread.sleep(4000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println(pname+" "+color);

    }
}
class games extends Thread{
    String gnames;
    String location;
    games(String gnames,String location){
        this.gnames=gnames;
        this.location=location;
    }
    public void run(){
        System.out.println("let set the players togther");
        try{
            Thread.sleep(7000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("let satrt the game");
        try{
            Thread.sleep(3000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println(gnames+" "+location);
    }

}

public class thread3 {
    public static void main(String[] args){
        zepto ze=new zepto("a2348huj67","watch",500);
        ze.start();
        instmart i=new instmart("rty67uji","ring",2);
        i.start();
        bigbasket b=new bigbasket("u78iy8934","kurtis","blue");
        b.start();
        games g=new games("cricket","mysore");
        g.start();
    }
}
