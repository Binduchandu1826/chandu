 abstract class banktran{
    String  t_id;
    int amount;
    banktran(String t_id,int amount){
        this.t_id=t_id;
        this.amount=amount;
    }
     abstract void display();

}

class store extends banktran{
    String  sname;
    store(String sname,String t_id,int amount){
        this.sname=sname;
        super(t_id,amount);
    }
    public void display()
    {
        System.out.println("Sent sucessfully");
    }
    public void show1(String sname,String t_id,int amount){
        System.out.println(t_id+" "+amount+" "+sname);
    }
}
class refund extends banktran{
    refund( String  t_id,int amount){
        super(t_id,amount);
    }
    public void display()
    {
        System.out.println("Sent sucessfully");
    }
    public void show2(String  t_id,int amount){
        System.out.println("item is missed");
    }

}
public class abstract3 {
    public static void main(String[] args){
        store se=new store("dmart","w4567",120);
        se.display();
        se.show1("dmart","w4567",120);
        refund re=new refund("rty678",1230);
        re.display();
        re.show2("ty6789",789);


    }
}
