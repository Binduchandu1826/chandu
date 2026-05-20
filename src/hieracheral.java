class bank{
    String ifsc;
    bank(String ifsc){
        this.ifsc=ifsc;
    }
    public void code(){
        System.out.println(ifsc);
    }
}
class person1 extends bank{
    String name;
    String address;
    person1(String name,String address,String ifsc){
        this.name=name;
        this.address=address;
        super(ifsc);
    }
    public void details(){
        System.out.println(name+" "+address+" "+ifsc);
    }
}
class person2 extends bank{
    String name;
    double accno;
    person2(String ifsc,String name,double accno){
        this.name=name;
        this.accno=accno;
        super(ifsc);

    }
    public void perondetails(){
        System.out.println(ifsc+" "+name+" "+accno);
    }
}

public class hieracheral {
    public static void main(String[] args){
    person1 p=new person1("ramu","mysore","sbi90876");
    p.details();
    }
}
