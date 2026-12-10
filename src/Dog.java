public class Dog extends Pet {
    //inherits name
    //class vars
    private String breed;
    private boolean knowsFetch;

    public Dog(String name,
               String breed, boolean knowsFetch) 
               {
        super(name);
        this.breed = breed;
        this.knowsFetch = knowsFetch;
    }

    @Override
    public void specialAction() {
    bark();
}
    public void bark() {
        
        System.out.println(getName() + " (U-_-U) barks: Woof!");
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
           "', knowsFetch=" + knowsFetch +
           "}";
}
@Override
public String getExtra() {
    return breed + "|" + knowsFetch;
}
    public String getBreed() { return breed; }
   
    public boolean isKnowsFetch() { return knowsFetch; }


}