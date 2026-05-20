class zomato extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("zomato order is confirmed");
        }
    }
}
class swiggy extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("swiggy order is confirmed");
        }
    }
}

public class thread1 {
    public static void main(String[] args){
        zomato z=new zomato();
        swiggy s=new swiggy();
        z.start();
        s.start();
    }
}
