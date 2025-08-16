import java.util.LinkedList;
import java.util.Queue;

// animal shelter logic, holds dogs and cats in fifo
public class AnimalShelter {
    private final Queue<Dog> dogs = new LinkedList<>();
    private final Queue<Cat> cats = new LinkedList<>();
    private long nextOrder = 0; // order counter

    // add any animal
    public void enqueue(Animal a) {
        a.setOrder(nextOrder++);
        if (a instanceof Dog d) {
            dogs.offer(d);
        } else if (a instanceof Cat c) {
            cats.offer(c);
        }
    }

    // get oldest animal overall
    public Animal dequeueAny() {
        if (dogs.isEmpty() && cats.isEmpty()) return null;
        if (dogs.isEmpty()) return cats.poll();
        if (cats.isEmpty()) return dogs.poll();

        return (dogs.peek().getOrder() < cats.peek().getOrder())
                ? dogs.poll()
                : cats.poll();
    }

    // oldest dog
    public Dog dequeueDog() { return dogs.poll(); }

    // oldest cat
    public Cat dequeueCat() { return cats.poll(); }

    public boolean isEmpty() { return dogs.isEmpty() && cats.isEmpty(); }
}
