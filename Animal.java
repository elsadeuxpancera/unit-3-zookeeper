import java.util.Random;

public class Animal {

    // creat a private instance variable to store the animal type (e.g. "Tiger" or "Bear" or any other type of animal)
    private String animalType;
    // create Static/class variable to track how many Animal objects have been created
    public static int animalCounter = 0;
    // No-argument constructor:
    // - Creates a random animal type using the randomAnimalType() method you should write in this class
   
    public Animal() {
      this.animalType = randomAnimalType();
      animalCounter +=1;
    }                      
    // Write a constructor that takes an animal type parameter
    public Animal(String animalType) {
      this.animalType = animalType;
      animalCounter += 1;
    }
    // Create a getter/accessor method that returns the static variable that counts how many
    // animals have been instatiated
    public static int getNumberOfAnimals() {
      return animalCounter; 
    }
    // Create a getter/accessor method for returning the animal type
    public String getAnimalType() {
      return animalType;
    }
    // Create a getter/ accessor method for updating the animal type
    public void updateAnimalType(String newType) {
      this.animalType = newType;
    }
    // Creat a speak() method that uses the animal type and returns
    // a sound based on the animal type. You can just return a String with the animal noise
    public String Speak() {
      if (animalType.equals("lion")) {
         return "rawr";
      } else if (animalType.equals("snake")) {
         return "hiss";
      } else {
         return "meow";
      }
    }

    // Create the speakBackward() method that calls speak() and returns the reversed String
    public String speakBackwards() {
      String noise = Speak();
      String backwardNoise = "";
      for (int i = noise.length() -1; i >= 0; i --) {
         backwardNoise = backwardNoise + noise.charAt(i);
      }
      return backwardNoise;
    }

    // Create the toString() method which returns friendly description of the animal
    public String toString() {
      return "Animal is a " + animalType + " and it says " + Speak();
    }
    
    // Create a static method called "randomAnimalType" that returns a random
    // animal type
    public static String randomAnimalType() {
      double randomNum = Math.random();
      if (randomNum >= 0 && randomNum < 0.3) {
         return "lion";
      } else if (randomNum >= 0.3 && randomNum < 0.6) {
         return "snake";
      } else {
         return "cheetah";
      }
    }
    // HINT: Decide how many animal types you want to be able to create, pick a random number
    // and then use if/else/if statements to determine what the animal should say
 
}
