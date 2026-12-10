public class Fish extends Pet {
    private String waterType;
    private int swimSpeed;
    private double tankSize; 

    public Fish(String name,
                String waterType, int swimSpeed, double tankSize) {
        super(name); 
        this.waterType = waterType;
        this.swimSpeed = swimSpeed;
        this.tankSize = tankSize;
    }
    @Override
public void specialAction() {
    blowBubbles();
}

    public void blowBubbles() {
        System.out.println(getName() + " (<°))))><) blows tiny bubbles in the " +
                           waterType + " tank (" + tankSize + " gal)!");
    }
    
    // public void water() {
    //     System.out.println("You refreshed " + getName() + "'s " + waterType + " tank water!");
    // }
    @Override
    public void sleep() {
        super.sleep();
        System.out.println(getName() + " sleeps peacefully in their tank.");
    }
    @Override
public String getExtra() {
    return waterType + "|" + swimSpeed + "|" + tankSize;
}
    @Override
    public String petInfo() {
    return "Fish{name='" + getName() +
           "', waterType='" + waterType +
           "', swimSpeed=" + swimSpeed +
           ", tankSize=" + tankSize +
           "}";
}

    public String getWaterType() { return waterType; }
    public int getSwimSpeed() { return swimSpeed; }
    public double getTankSize() { return tankSize; }
}
