class university{
    String uname;
    university(String uname) {
        this.uname = uname;
    }
    public void udetails(){
        System.out.println(uname);
    }
}
class college1 extends university{
    String cname;
    String address;
    college1(String cname,String address,String uname){
        this.cname=cname;
        this.address=address;
        super(uname);
    }
    public void clg1(){
        System.out.println(cname+" "+address+" "+uname);
    }
        }
class college2 extends university{
    String cname;
    int  no_dept;
    college2(String cname,int no_dept,String uname){
        this.cname=cname;
        this.no_dept=no_dept;
        super(uname);
    }
    public void clg2(){
        System.out.println(cname+" "+no_dept+" "+uname);
    }
}
class college3 extends university{
    String cname;
    double cfee;
    college3(String cname,double cfee,String uname){
        this.cname=cname;
        this.cfee=cfee;
        super(uname);
    }
    public void clg3(){
        System.out.println(cname+" "+cfee+" "+uname);
    }
}
public class universityhierach {
    public static void main(String[] args) {
        college1 c1 = new college1("pes", "mandya", "banglore unviersity");
        c1.clg1();
        college2 c2 = new college2("mit", 6, "mysore unviersity");
        c2.clg2();
        college3 c3 = new college3("mrit", 1000000, "madras  unviersity");
        c3.clg3();
    }
}
