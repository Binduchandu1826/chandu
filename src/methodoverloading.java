class abcd{
    public void add(int a,int b){
        System.out.println(a+b);
    }
    public void add(int a,int b,int c) {   //method overloading means having same method name,same class name with different parameters
        System.out.println(a+b+c);
    }
    public void sub(int a,int b,int c){
        System.out.println(a-b);
    }

}

public class methodoverloading {
    public static void main(String[] args){
       abcd obj=new abcd();
       obj.add(3,6);
       obj.add(9,8,7);

    }
}
