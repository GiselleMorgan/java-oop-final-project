public class Cat extends Pet {
    private String breed;
    private boolean hasBell;

    public Cat(String name, String breed, boolean hasBell) {
        super(name);
        this.breed = breed;
        this.hasBell = hasBell;
    }
    @Override
public void specialAction() {
    meow();
}

    public void meow() {
        String bellSound = hasBell ? " (jingle jingle)" : "";
        System.out.println(getName() + "(=^･ω･^=)" + bellSound + ": Meow~");
    }   

    @Override
    public void sleep() {
        super.sleep();
        System.out.println(getName() + " curls up into a cozy loaf and purrs. =^._.^=");
    }
    @Override
public String getExtra() {
    return breed + "|" + hasBell;
}
    public String getBreed() { return breed; }
    public boolean isHasBell() { return hasBell; }

    @Override
    public String petInfo() {
    return "Cat{name='" + getName() +
           "', breed='" + breed +
           "', hasBell=" + hasBell +
           "}";
}
}
