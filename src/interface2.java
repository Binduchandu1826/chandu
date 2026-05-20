interface m{
   default void person(String name){  //must call class object
      System.out.println(name);
    }
    static void dog(String color){  //don't reqiured  obj,idndirectly call the static by inteface  name
       System.out.println(color);
    }
    static void cat(String name){
       System.out.println(name);
    }
}
class n implements m {
}
public class interface2 {
    public static void main(String[] args){
        n obj=new n();
        obj.person("krishna");
        m.dog("white");
        m.cat("muddu");

    }
}
