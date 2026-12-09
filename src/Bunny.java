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

    public void hop() {
        String fluff = isFluffy ? “fluffy “ : “”;
        System.out.println(name + “ (> . <) hops around!”);
    }
}