public class Fighter{

    String name;
    int damage;
    int height;
    int weight;
    double dodge;

    public Fighter(String name, int damage, int height, int weight, double dodge){
        this.name = name;
        this.damage = damage;
        this.height = height;
        this.weight = weight;
        this.dodge = dodge;

    }
    public int hit(Fighter foe){

        System.out.println(this.name+foe.name+this.damage+"hasar vurdu");
        if(foe.dodge()){
            System.out.println(foe.name+"hasar savurdu");
            return foe.health;
        }
        if(foe.health-this.damage <0){
            return 0;
        } return foe.health-this.damage;
    }

    public boolean dodge(){

        double randValue = Math.random()*100;
        return randValue <= this.dodge;
    }
}