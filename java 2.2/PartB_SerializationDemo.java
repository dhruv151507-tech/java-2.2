import java.io.*;

public class PartB_SerializationDemo {
    public static void main(String[] args) throws Exception {
        PartB_Student s = new PartB_Student(101, "Dhruv", 9.5);

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.dat"));
        oos.writeObject(s);
        oos.close();
        System.out.println("Object Serialized.");

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.dat"));
        PartB_Student obj = (PartB_Student) ois.readObject();
        ois.close();

        System.out.println("Deserialized Object: " + obj);
    }
}
