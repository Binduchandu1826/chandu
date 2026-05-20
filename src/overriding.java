class bankinfo {
    public double loans() {
        return 8.5;
    }
}
  class vloans extends bankinfo {
      public double loans() {
          return 7.5;
      }
  }
      class eloans extends bankinfo {
          public double loans() {
              return 4.5;
          }
      }

          class ploans extends bankinfo {
              public double loans() {
                  return 19.5;
              }
          }

          public class overriding {
    public static void main(String[] args) {
        vloans v=new vloans();
        System.out.println("vehicle loans interst is " + v.loans());
        eloans e=new eloans();
        System.out.println("vehicle loans interst is " + e.loans());
        ploans p=new ploans();
        System.out.println("vehicle loans interst is  " + p.loans());
    }
}




