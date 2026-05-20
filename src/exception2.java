public class exception2 {
    public static void main(String[] args) {
        int[] a = {1, 4, 7, 8};
        try {

            System.out.println(a[8]);
            //System.out.println(a[1]);
        }
        catch (Exception e) {
            System.out.println(e);
        }
        finally{  //it executes whether exception is occures or not
            System.out.println("hello");
        }
        //we can use multiple catch for one try block

        //catch (Exception e){
            //System.out.println("modification not able");
        }
    }

