import task1.*;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Task 1 and 2");
        task();
    }

    public static BufferedReader getReader(File file)
    {
        try
        {
            return new BufferedReader(new FileReader(file));
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Failed to find file!");
            return null;
        }
    }

    public static BufferedWriter getWriter(File file, boolean append)
    {
        try
        {
            return new BufferedWriter(new FileWriter(file, append));
        }
        catch(FileNotFoundException e)
        {
            System.out.println("File not found!");
            return null;
        }
        catch(IOException e)
        {
            System.out.println("Couldn't write to the file.");
            return null;
        }
    }

    private static void task() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Task 1");

        BufferedReader engineerReader = null;
        BufferedReader specialistReader = null;
        BufferedReader workerReader = null;

        System.out.println("Input file for inputting Engineer entries");
        while (engineerReader == null) {
            String file = scanner.next();
            engineerReader = getReader(new File(file));
        }

        System.out.println("Input file for inputting Specialist entries");
        while (specialistReader == null) {
            String file = scanner.next();
            specialistReader = getReader(new File(file));
        }

        System.out.println("Input file for inputting Worker entries");
        while (workerReader == null) {
            String file = scanner.next();
            workerReader = getReader(new File(file));
        }

        List<Engineer> engineers = new ArrayList<>();
        engineerReader.lines().forEach(str ->
        {
            String[] vals = str.split("[ ,.:;-?!]+");
            if (vals.length != 4) {
                String er = String.format("Must have 4, has %d", vals.length);
                throw new RuntimeException(
                        "Engineer entry does not have the correct amount of parameters! \n" + er);
            } else engineers.add(
                    new Engineer(Integer.parseInt(vals[0]), vals[1], vals[2], vals[3]));
        });

        List<Specialist> specialists = new ArrayList<>();
        specialistReader.lines().forEach(str ->
        {
            String[] vals = str.split("[ ,.:;-?!]+");
            if (vals.length != 3) {
                String er = String.format("Must have 3, has %d", vals.length);
                throw new RuntimeException(
                        "Specialist entry does not have the correct amount of parameters! \n" + er);
            } else specialists.add(new Specialist(Integer.parseInt(vals[0]), vals[1], vals[2]));
        });

        List<Worker> workers = new ArrayList<>();
        workerReader.lines().forEach(str ->
        {
            String[] vals = str.split("[ ,.:;-?!]+");
            if (vals.length != 3) {
                String er = String.format("Must have 3, has %d", vals.length);
                throw new RuntimeException(
                        "Worker entry does not have the correct amount of parameters! \n" + er);
            } else workers.add(new Worker(Integer.parseInt(vals[0]), vals[1], Integer.parseInt(vals[2])));
        });

        List<Person> persons = new ArrayList<>();
        persons.addAll(engineers);
        persons.addAll(specialists);
        persons.addAll(workers);

        Collections.sort(persons, new PersonComparator());

        BufferedWriter writer = getWriter(new File("output.txt"), true);
        if (writer != null) {
            try {
                for (Person person : persons)
                    writer.write(person.Show());
                writer.close();
                System.out.println("Finished Writing to output.txt!");
            } catch (IOException e) {
                System.out.println("An error occured while writing to output.txt!");
            }
        }

        System.out.println("Task 1 Finished.");
        System.out.println("Task 2");

        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < persons.size(); i++) {
            stack.push(i);
        }

        boolean looking = true;
        while(looking) {
            System.out.println("Take element out of Stack?");
            String in = scanner.next();
            if(in.equalsIgnoreCase("yes")) {
                int i = stack.pop();
                System.out.printf("Element: %s \n", persons.get(i).Show());
            }
            else looking = false;
        }

        System.out.println("Task 2 Finished");
    }
}