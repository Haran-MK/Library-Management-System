/**
 * Abstract parent class representing a person in the library system.
 * Demonstrates Abstraction and Encapsulation.
 */
public abstract class Person {
    private int id;
    private String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Abstract method to display person details.
     * Subclasses must implement this method (Runtime Polymorphism).
     */
    public abstract void displayInfo();
}

