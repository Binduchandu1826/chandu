//lambda expression(->)
interface inn{
void vini(int a,int b);

    }

public class lambda2 {
    public static void main(String[] args) {
        inn obj = (int a,int b) -> System.out.println("developers"+" "+a+" "+b);
        obj.vini(5,6);
    }
}
