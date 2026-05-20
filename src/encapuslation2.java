class game{
    private String pname="Moni";
    private int health=70;
    private int level=6;
    public String getpname(){
        return pname;
    }
    public int  gethealth(){
        return health;
}
    public int getlevel() {
        return level;
    }
    public void setpname(String pname){
        this.pname=pname;
    }
    public void sethealth(int health){
        if(health<=20) {
            System.out.println("health is not good");
        }
        else{
            System.out.println("health is good");
        }
        this.health=health;
    }
    public void setlevel(int level){
        this.level=level;
    }
}
public class encapuslation2 {
    public static void main(String[] args){
        game g=new game();
        System.out.println("old pnmae"+" "+g.getpname());
        System.out.println("old health"+" "+g.gethealth());
        System.out.println("old level"+" "+g.getlevel());

        System.out.println();
        g.setpname("krishna");
        g.sethealth(90);
        g.setlevel(9);
        System.out.println("new pname"+" "+g.getpname());
        System.out.println("new health"+" "+g.gethealth());
        System.out.println("new level"+" "+g.getlevel());


    }
}
