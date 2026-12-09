public class Fish extends Pet {
    private String waterType;
    private int swimSpeed;
    private double tankSize; 

    public Fish(String name, int age, boolean isIndoor, String color,
                String waterType, int swimSpeed, double tankSize) {
        super(name, age, true, color); 
        this.waterType = waterType;
        this.swimSpeed = swimSpeed;
        this.tankSize = tankSize;
    }

    public void blowBubbles() {
        happiness = clamp(happiness + 8);
        System.out.println(name + " (<°))))><) blows tiny bubbles in the " +
                           waterType + " tank (" + tankSize + " gal)!");
    }
    @Override
    public void water() {
        thirst = clamp(thirst - 20);
        happiness = clamp(happiness + 10);
        System.out.println("You refreshed " + name + "'s " + waterType + " tank water!");
    }

    public String getWaterType() { return waterType; }
    public int getSwimSpeed() { return swimSpeed; }
    public double getTankSize() { return tankSize; }
}