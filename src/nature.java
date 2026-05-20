class animal{
    String acolor;
    animal(String acolor){
        this.acolor=acolor;
    }
    public void domestic(){
        System.out.println(acolor);
    }
}
class animal1 extends animal{
    String name;
    int age;
    animal1(String name,int age,String acolor){
    this.name=name;
    this.age=age;
    super(acolor);
}
public void an1(){
    System.out.println(name+" "+age+" "+acolor);
    }
}
class animal2 extends animal{
    String breed;
    animal2(String breed,String acolor){
        this.breed=breed;
        super(acolor);
    }
    public void an2(){
        System.out.println(breed+" "+acolor);
    }
}
public class nature {
    public static void main(String[]  args){
        animal1 a11=new animal1("tiger",45,"yellow");
        a11.an1();
        animal2 a12=new animal2("golden doodle","white");
        a12.an2();


    }
}
