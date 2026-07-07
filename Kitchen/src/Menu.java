
public class Menu {
    private int burger;
    private int souce;
    private int fries;
    public Menu (int burger, int souce,int fries){
        this.burger = burger;
        this.souce = souce ;
        this.fries = fries;
    }
    public void setBurger(int burger){
        this.burger = burger;
    }
    public int getBurger(){
        return burger;
    }
    
} 