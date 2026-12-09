class Bunny extends Pet {
    private double hopSpeed;
    private boolean isFluffy;
    private double earSize;

    public Bunny(String name, int age, boolean isIndoor, String color,
                 double hopSpeed, boolean isFluffy, double earSize) {
        super(name, age, isIndoor, color);
        this.hopSpeed = hopSpeed;
        this.isFluffy = isFluffy;
        this.earSize = earSize;
    }

    public void hop() {
        String fluff = isFluffy ? “fluffy “ : “”;
        System.out.println(name + “ (“ + fluff + “bunny) hops around!”);
    }
}