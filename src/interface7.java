interface i{
    default void sql(){
        System.out.println("demo");
    }
    static void react(){
        System.out.println("react");
    }

}class j implements i {
}
public class interface7{
public static void main(String[] args){
j obj=new j();
obj.sql();
i.react();
}
}