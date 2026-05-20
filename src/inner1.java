class outer{
     class inner{
        public void demo(){
            System.out.println("inner class");
        }
    }
}
public class inner1 {
    public static void main(String[] args){
        outer o=new outer();
        outer.inner i=o.new inner(); //if we want access the inner class to access the inner method
        i.demo();
    }

}
