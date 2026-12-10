class Bunny extends Pet {
    private double hopSpeed;
    private boolean isFluffy;
    private double earSize;

    public Bunny(String name,
                 double hopSpeed, boolean isFluffy, double earSize) {
        super(name);
        this.hopSpeed = hopSpeed;
        this.isFluffy = isFluffy;
        this.earSize = earSize;
    }
    @Override
public void specialAction() {
    hop();
}

    public void hop() {
        System.out.println(getName() + " (> . <) hops around at " + hopSpeed );
    }
    @Override
    public void sleep() {
        super.sleep();
        System.out.println(getName() + " dreams about carrots!");
    }
@Override
public String getExtra() {
    return hopSpeed + "|" + isFluffy + "|" + earSize;
}
    @Override
    public String petInfo() {
    return "Bunny{name='" + getName() +
           "', hopSpeed=" + hopSpeed +
           "mph, isFluffy=" + isFluffy +
           ", earSize=" + earSize +
           " cm }";
}
}