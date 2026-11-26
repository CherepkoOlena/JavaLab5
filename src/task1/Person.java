package task1;

public class Person implements Comparable <Person>{
    int age;
    String name;

    public Person(int age, String name){
        this.age = age;
        this.name = name;
    }

    public String Show(){
        return String.format("Age: %d, Name: %s \n", this.age, this.name);
    }

    @Override
    public int compareTo(Person o) {

        return Integer.compare(o.age, this.age);
    }
}
