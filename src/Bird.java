class Bird extends Pet {
    private double wingspan;
    private boolean canTalk;
    private boolean canFly;
    private String species;

    public Bird(String name,
                double wingspan, boolean canTalk, boolean canFly, String species) {
        super(name);
        this.wingspan = wingspan;
        this.canTalk = canTalk;
        this.canFly = canFly;
        this.species = species;
    }
    @Override
public void specialAction() {
    sing();
}

    public void sing() {
        System.out.println(getName() + "(\\_/\\\\o<) sings a cheerful tune: Tweet tweet!");
    }

    @Override
    public void sleep() {
        super.sleep();
        System.out.println(getName() + " chirps instead of snoring");
    }
    @Override
public String getExtra() {
    return wingspan + "|" + canTalk + "|" + canFly + "|" + species;
}
    @Override
    public String petInfo() {
    return "Bird{name='" + getName() +
           "', wingspan=" + wingspan +
           "cm , canTalk=" + canTalk +
           ", canFly=" + canFly +
           ", species='" + species +
           "'}";
}
}
