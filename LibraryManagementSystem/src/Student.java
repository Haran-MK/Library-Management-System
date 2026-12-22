/**
 * Represents a student registered in the library.
 * Demonstrates Inheritance (extends Person) and Polymorphism (overrides displayInfo).
 */
public class Student extends Person {
    private String department;
    private String phoneNumber;

    public Student(int id, String name, String department, String phoneNumber) {
        super(id, name);
        this.department = department;
        this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-10d %-22s %-25s %-15s%n",
                getId(), getName(), department, phoneNumber);
    }

    /**
     * Formats student data for pipe-delimited file storage.
     */
    public String toFileString() {
        return getId() + "|" + getName() + "|" + department + "|" + phoneNumber;
    }

    @Override
    public String toString() {
        return "Student [ID=" + getId() + ", Name=" + getName()
                + ", Department=" + department + ", Phone=" + phoneNumber + "]";
    }
}

