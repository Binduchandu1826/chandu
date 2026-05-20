interface in{
    void vini();

    }


public class lambda1 {
    public static void main(String[] args){
        in obj=() -> System.out.println("developers");
        obj.vini();
    }
}

//-> lambda expression is used to reduce the code
//it is a features of java8