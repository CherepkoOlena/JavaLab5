package task1;

public class Specialist extends Person{
    String department;

    public Specialist(int age, String name, String department){
        super(age, name);
        this.department = department;
    }

    @Override
    public String Show() {
        return String.format("Age: %d, Name: %s, Department: %s \n", this.age, this.name, this.department);
    }
}
