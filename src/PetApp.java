import java.util.Scanner;

public class PetApp {

    // welcome message
    public PetApp() {
        System.out.println("Welcome to our Pet App!");
    }

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    UserDB.createTable();   // table for users
    PetDB.createTable();    // table for pets
    new PetApp();           // welcome message

    // log in or create a profile
    System.out.print("Enter your name: ");
    String userName = input.nextLine();
    User user = UserDB.getUser(userName);
    if (user == null) {
        user = new User(userName);
        System.out.println("New profile created for " + userName + "!");
    } else {
        user.setPets(PetDB.getPets(userName));   // load their saved pets
        System.out.println("Welcome back! " + user);
    }

    // only make a pet automatically if they have none
    if (user.getPets().isEmpty()) {
        user.addPet(createPet(input));
    } else {
        System.out.print("Adopt a new pet? (y/n): ");
        if (input.nextLine().trim().equalsIgnoreCase("y")) {
            user.addPet(createPet(input));
        }
    }

    PetMenu.run(input, user);   // the game happens here

    UserDB.saveUser(user);
    PetDB.savePets(user);       // saves each pet's hunger and energy too
}

    // Asks the user what kind of pet they want, then builds the right subclass
    private static Pet createPet(Scanner input) {
        int choice = 0;
        while (choice < 1 || choice > 5) {
            System.out.println("What kind of pet would you like?");
            System.out.println("1) Dog");
            System.out.println("2) Cat");
            System.out.println("3) Bunny");
            System.out.println("4) Fish");
            System.out.println("5) Bird");
            System.out.print("Choice: ");
            choice = input.nextInt();
            input.nextLine(); 
            if (choice < 1 || choice > 5) {
                System.out.println("Please enter 1, 2, 3, 4 or 5.");
            }
        }

        System.out.print("Name your pet: ");
        String petName = input.nextLine();
        String par1 = "";
        boolean par2 = true;
        double par3 = 0.0;
        boolean par4 = true;
        double par5 = 0.0;
        int par6 = 0;

        if (choice == 1){
        System.out.print("Breed: ");
        par1 = input.nextLine();
        System.out.print("Knows how to fetch? (true or false): ");
        par2 = input.nextBoolean();
        } else if (choice == 2){
        System.out.print("Breed: ");
        par1 = input.nextLine();
        System.out.print("Has a bell? (true or false): ");
        par2 = input.nextBoolean();
        }  else if (choice == 5){
            System.out.print("Species ");
        par1 = input.nextLine();
        System.out.print("Can fly? (true or false): ");
        par4 = input.nextBoolean();
        System.out.print("Can talk? (true or false): ");
        par2 = input.nextBoolean();
        System.out.print("Wingspan: ");
        par3 = input.nextDouble();
        }
        else if (choice == 3){
        System.out.print("Hop Speed (mph): ");
        par3 = input.nextDouble();
        System.out.print("Is fluffy? (true or false): ");
        par4 = input.nextBoolean();
        System.out.print("Ear size (cm): ");
        par5 = input.nextDouble();
        } else {
        System.out.print("Saltwater or Freshwater: ");
        par1 = input.nextLine();
        System.out.print("Swim speed (mph): ");
        par6 = input.nextInt();
        System.out.print("Tank size (gal): ");
        par5 = input.nextDouble();
        }

        Pet pet; //polymorphic variable that can refer to a Pet
    switch (choice) {
    case 1:  pet = new Dog(petName, par1, par2);  break; //create Dog obj
    case 2:  pet = new Cat(petName, par1, par2);  break; //create Cat obj
    case 5:  pet = new Bird(petName,par3, par2, par4, par1); break; //create Bird obj
    case 3:  pet = new Bunny(petName, par3, par4, par5); break; //create Bunny obj
    default: pet = new Fish(petName, par1, par6, par5); break; //create Fish obj
    
}
    return pet;
    }
}