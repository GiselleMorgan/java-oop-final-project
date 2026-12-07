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
        // Gotta work on this
    }

    @Override
    public void play() {
        super.play();
        if (knowsFetch)
        }