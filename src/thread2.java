class Zomato implements Runnable{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("zomato order is confirmed");
        }
    }
}
class Swiggy implements Runnable{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("swiggy order is confirmed");
        }
    }
}

public class thread2 {
    public static void main(String[] args) {
        Zomato z = new Zomato();
        Swiggy s = new Swiggy();
        Thread t1 = new Thread(z);
        Thread t2 = new Thread(s);
        t1.start();
        try {
            Thread.sleep(4000);
        }
        catch(Exception e){
            System.out.println(e);
        }
        t2.start();

    }
}
