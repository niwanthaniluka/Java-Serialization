import java.io.FileInputStream;
import java.io.ObjectInputStream;


//Deserialization (File → Object)
public class ReadObject {

    public static void main(String[] args) {

        try{

            FileInputStream file  =  new FileInputStream("student.ser");

            ObjectInputStream in = new ObjectInputStream(file);

            Student s1 = (Student) in.readObject();

            in.close();
            file.close();

            System.out.println(" Name: " + s1.name);
            System.out.println(" Age: " + s1.age);

        }catch (Exception e){
            e.printStackTrace();
        }


    }
}
