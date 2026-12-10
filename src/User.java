import java.util.ArrayList;
import java.util.List;

public class User{
    //class vars
    private String name;
    private int numberOfPets;
    private int strikes;
     private List<Pet> pets = new ArrayList<>();

    //constructor for new user
    public User(String name){
        this(name, 0, 0); //calls other constructor
    }
    //this constructor is used when loading an existing user from database
    public User(String name, int numberOfPets, int strikes){
        this.name = name;
        this.numberOfPets = numberOfPets;
        this.strikes = strikes;
    }
    // creates any kind of Pet (polymorphic)
    public void addPet(Pet pet) {
        pets.add(pet);
        numberOfPets++;
        System.out.println(name + " adopted " + pet.getName() + "!");
    }

    public void addStrike(){
        strikes++;
        System.out.println(name + " now has " + strikes + " strike(s).");
    }

    //getters
    public String getName(){
        return name;
    }
    public int getNumberOfPets(){
        return numberOfPets;
    }
    public int getStrikes(){
        return strikes;
    }

    public String printInfo(){
        return name +  " | pets: " + numberOfPets + " | strikes: " + strikes;
    }
}