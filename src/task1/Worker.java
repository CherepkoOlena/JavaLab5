package task1;

public class Worker extends Person{
    int exp;

    public Worker(int age, String name, int exp){
        super(age, name);
        this.exp = exp;
    }

    @Override
    public String Show() {
        return String.format("Age: %d, Name: %s, Experience: %d \n", this.age, this.name, this.exp);
    }
}
