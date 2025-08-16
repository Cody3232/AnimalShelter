public class Main {
    public static void main(String[] args) {
        AnimalShelter shelter = new AnimalShelter();

        shelter.enqueue(new Dog("Rex"));
        shelter.enqueue(new Cat("Misty"));
        shelter.enqueue(new Dog("Botl"));
        shelter.enqueue(new Cat("Luna"));

        System.out.println("deqAny -> " + shelter.dequeueAny());
        System.out.println("deqCat -> " + shelter.dequeueCat());
        System.out.println("deqDog -> " + shelter.dequeueDog());
        System.out.println("deqAny -> " + shelter.dequeueAny());
        System.out.println("empty? " + shelter.isEmpty());
    }
}
