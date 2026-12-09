public class Dog extends Pet {
    private String breed;
    private int barkVolume;
    private boolean knowsFetch;

    public Dog(String name,
               String breed, int barkVolume, boolean knowsFetch) 
               {
        super(name);
        this.breed = breed;
        this.barkVolume = barkVolume;
        this.knowsFetch = knowsFetch;
    }
    public void bark() {
        
        System.out.println(getName() + " (U・ᴥ・U) barks at volume " + barkVolume + "/10: Woof!");
    }

    @Override
    public void play() {
        super.play();
        if (knowsFetch) {
            
            System.out.println(getName() + " brings the ball back from fetch!");
        }
    }

    @Override
    public void sleep() {
        super.sleep();
        System.out.println(getName() + " catches some Zzzzs");
    }

    @Override
    public String petInfo() {
    return "Dog{name='" + getName() +
           "', breed='" + breed +
           "', barkVolume=" + barkVolume +
           ", knowsFetch=" + knowsFetch +
           "}";
}

    public String getBreed() { return breed; }
    public int getBarkVolume() { return barkVolume; }
    public boolean isKnowsFetch() { return knowsFetch; }


}