import java.io.FileOutputStream;
import java.io.ObjectOutputStream;


//Serialization (Object → File )
public class Main {

    public static void main(String[] args) {

        try{
            Student s1 = new Student("kaml",22);

            FileOutputStream file = new FileOutputStream("student.ser");

            ObjectOutputStream out = new ObjectOutputStream(file);

            out.writeObject(s1);

            out.close();
            file.close();

            System.out.println("Object saved successfully");

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
