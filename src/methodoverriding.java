class aa{
    public void demo10(){
        System.out.println("parent mobile");
    }
}     //method overriding means having same name,same or different parameters within in both parent and child class
class bb extends aa{
    public void demo10(){
        System.out.println("child mobile");
    }

        }
        public class methodoverriding {
    public static void main(String[] args){
        bb obj=new bb();
        obj.demo10();
    }
}
