import java.util.Random;

public class Zoo {
   
   /*
    *
    *
    * ZOO CLASS (35, 7 points each)
    *  1) Three private instance variables of type Cage declared (not instantiated inline)
    *  2) No-arg constructor: instantiates ALL cages; each starts with a random Animal
    *  3) Two-arg/overloaded constructor(s): demonstrates constructor overloading
    *  4) howManyAnimals(): returns the total number of Animal objects ever created using Animal class data
    *  5) putAnimalInCage(Cage, Animal): replaces the cage’s animal ONLY if that Cage belongs to this Zoo; returns boolean
    *
    * CAGE CLASS (35, 7 points each)
    *  6) Private instance variable of type Animal
    *  7) No-arg constructor: puts a random Animal in the cage
    *  8) Constructor with Animal parameter: puts that Animal in the cage
    *  9) Accessors/mutators for the Animal field, using this where appropriate
    * 10) toString(): friendly Cage description that includes the Animal’s toString
    *
    * ANIMAL CLASS (30 points, 5 points each )
    * 11) Private instance variable animalType (String)
    * 12) Static counter that tracks how many Animals have been instantiated; incremented in constructors
    * 13) Constructors: no-arg random type, and parameterized type; uses this(...) constructor chaining
    * 14) Getter and setter for animalType
    * 15) speak(): returns a sound based on animalType
    * 16) speakBackward(): returns reversed version of speak() (loop or StringBuilder)
    *
    * NOTE: Style/readability (meaningful names, consistent indentation, no magic numbers) can be used
    * as a tie-breaker if scores are close.
    */

    // Create 3 private instance variables of type Cage.
    // Only DECLARE them here (do not instantiate them in the declaration).
    private Cage c1;
    private Cage c2;
    private Cage c3;
   
    // CONSTRUCTORS
    // 1) No-arg constructor:
    //    - instantiate all 3 cages
    //    - each cage should start with a random Animal
    //    Hint: Cage() can create a random Animal by calling new Animal()
    public Zoo() {
      c1 = new Cage();
      c2 = new Cage();
      c3 = new Cage();
    }

    // 2) Overloaded constructor:
    //    - takes 3 Animal parameters and places them into the 3 cages
    //    - must demonstrate constructor overloading and use "this." at least once
    public Zoo(Animal a1, Animal a2, Animal a3) {
      this.c1 = new Cage(a1);
      this.c2 = new Cage(a2);
      this.c3 = new Cage(a3);
    }

    // howManyAnimals():
    // Returns the number of Animal objects that have been created so far.
    // Hint: use a static/class variable (and likely a static accessor) in Animal.
    public int howManyAnimals() {
      return Animal.getNumberOfAnimals();
    }

    // putAnimalInCage(Cage cage, Animal animal):
    // - If the Cage passed in is one of THIS Zoo's cages, replace the Animal inside it and return true.
    // - If the Cage does NOT belong to this Zoo, do nothing and return false.
    // Note: do NOT create any new cages here.
    public boolean putAnimalInCage(Cage cage, Animal animal) {
      if (cage == c1 || cage == c2 || cage == c3) {
         cage.setAnimal(animal);
         return true;
      } else {
         return false;
      }
    }

    // toString():
    // Return a multi-line description of the Zoo including each cage (and the animal inside).
    public String toString() {
      String zooDescription = "This zoo has 3 cages.\nCage 1: " + c1 + "\n"
                              + "Cage 2: " + c2 + "\n"
                              + "Cage 3: " + c3;
      return zooDescription;
    }
    
    public static void main(String[] args) {
      Zoo z1 = new Zoo();
      System.out.println(z1);
      
      Animal a1 = new Animal();
      Animal a2 = new Animal();
      Animal a3 = new Animal();
      Zoo z2 = new Zoo(a1, a2, a3);
      System.out.println(z2);
      
      Animal a4 = new Animal("lion");
      Animal a5 = new Animal("snake");
      Animal a6 = new Animal("cheetah");
      Zoo z3 = new Zoo(a4, a5, a6);
      System.out.println(z3);
      
    }
    
}
