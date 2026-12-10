public abstract class Pet{
    //class vars (name, weight)
    //assigned by user
    private String name;

    //scaled needs
    private int hunger;
    private int energy;


    //constructor
    public Pet(String name){
        this.name = name;
        this.hunger = 5;
        this.energy = 10;
    }

    //class methods (feed, play, rest)

    //the feed method subtracts from the hunger level, if hunger will be
    // less than 0, hunger = 0,
    public void feed(){
        if (hunger - 3 < 0){
            hunger = 0;
        } else {
            hunger-=3;
        }
        System.out.println(name + "snacks happily! Hunger: " + hunger);
    }

     public void play() {
        if (energy < 2) {
            System.out.println(name + " is too tired to play. Let them rest!");
            return;
        }
        energy -= 3;

        if (hunger + 2 > 10){ //playing makes pet more hungry
            hunger = 10;
        } else {
            hunger+=2;
        }
        System.out.println(name + " had fun playing with you! Energy: " + energy + ", Hunger: " + hunger);
    }

    public void sleep(){ //sleeping adds 5 to energy, capping at 10
        if (energy + 5 > 10){
            energy = 10;
        } else {
           energy+=5;
        }
    }

    
    public String petInfo() {
    return "Pet{name='" + getName() + "'}";
}

    //getter methods
    public String getType() { return getClass().getSimpleName(); }  // "Dog", "Cat"...
public String getExtra() { return ""; }                         // subclasses override this

public void setStats(int hunger, int energy) {                  // restores saved stats
    this.hunger = hunger;
    this.energy = energy;
}
    
    public String getName(){
        return name;
    }
    public int getHunger(){
        return hunger;
    }
    public int getEnergy(){
        return energy;
    }
}