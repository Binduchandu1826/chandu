class employee extends Thread {
    String e_id;
    String ename;
    String ecompany;
    String e_dept;
    int roll;

    employee(String e_id, String ename, String ecompany, String e_dept, int roll) {
        this.e_id = e_id;
        this.ename = ename;
        this.ecompany = ecompany;
        this.e_dept = e_dept;
        this.roll = roll;
    }

    public void run() {
        System.out.println("employee details");

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(e_id + " " + ename + " " + ecompany + " " + e_dept + " " + roll);

    }
}
class  companys extends Thread{
    String cname;
    String branch;
    String address;
    companys(String cname,String branch,String address){
        this.cname=cname;
        this.branch=branch;
        this.address=address;
    }
    public void run(){
        System.out.println("Company details");

        try{
            Thread.sleep(3000);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println();
        System.out.println(cname+" "+branch+" "+address);
    }
}


public class thread4 {
    public static void main(String[] args){
       employee e1=new employee("st234","ravi","infoys","testing",123);
       employee e2=new employee("st235","moni","wipro","developer",124);
       employee e3=new employee("st236","krishna","microsoft","training",124);
       e1.start();
       e2.start();
       e3.start();
       companys c1=new companys("infoys","banglore","mysore");
       companys c2=new companys("wipro","banglore","delhi");
       companys c3=new companys("microsoft","newyork","mysore");
       c1.start();
       c2.start();
       c3.start();



    }
}
