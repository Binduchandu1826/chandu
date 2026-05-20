//hier

interface c1{
    void c1de(String cname,String address);
}
interface c2 extends c1{
    void c2de(String ename,double esalary,String erole);
}
interface c3 extends c1{
    void c3de(String dept,String project);
}
class company implements c2 {
    public void c1de(String cname, String address) {
        System.out.println(cname + " " + address);
    }

    public void c2de(String ename, double esalary, String erole) {
        System.out.println(ename + " " + esalary + " " + erole);
    }
}
class company1 implements c3 {
    public void c1de(String cname, String address) {
        System.out.println(cname + " " + address);
    }

    public void c3de(String dept, String project) {
        System.out.println(dept + " " + project);
    }

}

public class interface5 {
    public static void main(String[] args) {
        company c = new company();
        c.c1de("inty", "mysore");
        c.c2de("abc", 40000, "manager");
        company1 cc = new company1();
        cc.c1de("ibh", "mysore");
        cc.c3de("heyu", "weather detect");
    }
}

