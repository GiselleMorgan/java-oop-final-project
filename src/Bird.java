class Bird extends Pet {
    private double wingspan;
    private boolean canTalk;
    private boolean canFly;
    private String species;

    public Bird(String name, int age, boolean isIndoor, String color,
                double wingspan, boolean canTalk, boolean canFly, String species) {
        super(name, age, isIndoor, color);
        this.wingspan = wingspan;
        this.canTalk = canTalk;
        this.canFly = canFly;
        this.species = species;
    }

    public void sing() {
        System.out.println(name + “ (“ + species + “) sings a cheerful tune: Tweet tweet!”);
    }
}
