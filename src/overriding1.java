class parent {
    public void family(String a) {
        System.out.println("parent mobile " + a);
    }
}

class child extends parent {
    public void family(String a) {
        System.out.println("child mobile " + a);
    }
}

public class overriding1 {
    public static void main(String[] args){
     child c=new child();
     c.family("vv");
    }
}
