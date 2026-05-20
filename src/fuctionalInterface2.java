import java.util.Arrays;
import java.util.List;

interface bindu{
    void viki();
}

public class fuctionalInterface2 {
    public static void main(String[] args){
        bindu obj=() -> System.out.println("good morning");
        obj.viki();
    }
}




