// interface support multiple inhertiance

interface parent1{
    void parentdemo(String color);

}
interface parent2{
    void childdemo(float height);
}
class childde implements parent1,parent2{
    public void parentdemo(String color){
        System.out.println(color);
    }
    public void childdemo(float height){
        System.out.println(height);
    }
}
public class interface4 {
    public static void main(String[] args){
        childde g=new childde();
        g.parentdemo("brown");
        g.childdemo(5.5f);
    }
}
