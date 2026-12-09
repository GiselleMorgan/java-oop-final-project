public class Cat extends Pet {
    private String breed;
    private boolean hasBell;

    public Cat(String name, int age, boolean isIndoor, String color,
               String breed, boolean hasBell) {
        super(name, age, isIndoor, color);
        this.breed = breed;
        this.hasBell = hasBell;
    }

    public void meow() {
        happiness = clamp(happiness + 5);
        String bellSound = hasBell ? " (jingle jingle)" : "";
        System.out.println(name +  (" + breed + ") + bellSound + ": Meow~");
    }   

    @Override
    public void sleep() {
        super.sleep();
        System.out.println(name + " curls up into a cozy loaf and purrs.");
    }
    public String getBreed() { return breed; }
    public boolean isHasBell() { return hasBell; }
}