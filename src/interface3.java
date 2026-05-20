//multilevel inhertiance
interface parents{
    void parentdemo(String color);

}
interface childs extends parents{          //interface to interface=extends
    void childdemo(float height);
}
class grandchild implements childs{         //class  to interface=implements
    public void parentdemo(String color){
        System.out.println(color);
    }
    public void childdemo(float height){
        System.out.println(height);
    }
        }
        public class interface3 {
    public static void main(String[] args){
        grandchild g=new grandchild();
        g.parentdemo("brown");
        g.childdemo(5.5f);
    }
}
