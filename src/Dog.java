public class Dog extends Pet {
    private String breed;
    private int barkVolume;
    private boolean knowsFetch;

    public Dog(String name, int age, boolean isIndoor, String color,
               String breed, int barkVolume, boolean knowsFetch) 
               {
        super(name, age, isIndoor, color);
        this.breed = breed;
        this.barkVolume = barkVolume;
        this.knowsFetch = knowsFetch;
    }
    public void bark() {
        happiness = clamp(happiness + 5);
        System.out.println(name + " (" + breed + ") barks at volume " + barkVolume + "/10: Woof!");
    }

    @Override
    public void play() {
        super.play();
        if (knowsFetch) {
            happiness = clamp(happiness + 10);
            System.out.println(name + " brings the ball back from fetch! Extra happiness boost!");
        }
    }

    public String getBreed() { return breed; }
    public int getBarkVolume() { return barkVolume; }
    public boolean isKnowsFetch() { return knowsFetch; }
}