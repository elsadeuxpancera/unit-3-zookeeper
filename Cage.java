public class Cage {

    // Create a private instance variable of type Animal. Don't instantiate the variable, only declare it
    private Animal a1;
    // No-arg constructor:
    // - Instantiates this cage with a random Animal.
    // Hint: Animal() can choose a random type.
    public Cage() {
      a1 = new Animal();
    }

    // Constructor with Animal parameter:
    // - Places that Animal into the cage.
    // - Use this.animal to avoid shadowing confusion.
    public Cage(Animal a1) {
      this.a1 = a1;
    }

    // Write a Getter/Accessor for returning the Animal instance variable
    public Animal getAnimal() {
      return a1;
   }

    // Write a Setter/Mutator for editing the Animal instance variable
    public void setAnimal(Animal newAnimal) {
      this.a1 = newAnimal;
    }


    // toString():
    // - Friendly cage description including the animal.
    public String toString() {
      return "This cage has: " + a1;
    }

}
