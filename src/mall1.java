class products{
        String name;
        double price;
        products(String name,double price){
            this.name=name;
            this.price=price;
        }
        public double baseprice(){
            return price;
        }
    }
    class electronic extends products {
        electronic(String name,double price){
            super(name,price);

        }
        public double finalprice1(){
            return price*0.1;

        }
    }
    class bag extends products {
        bag(String name,double price){
            super(name,price);

        }
        public double finalprice2(){
            return price*0.15;

        }
    }
    class fashions extends products {
        fashions(String name,double price){
            super(name,price);

        }
        public double  finalprice3(){
             return price*0.2;

        }
    }
    public class mall1 {
        public static void main (String[] args){
            electronic e=new electronic("watch",2000);
            System.out.println("Electronic Base Price: " + e.baseprice());


        }

    }


