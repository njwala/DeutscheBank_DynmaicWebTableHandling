package deutschebank;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization_Runner {

	public static void main(String[] args) {
		Person person1=null;
		File myfile=new File("person.ser");
		
		FileInputStream fis;
		ObjectInputStream ois;
		try {
			 fis=new FileInputStream(myfile);
			 ois=new ObjectInputStream(fis);
			 person1=(Person) ois.readObject();
			} catch (IOException  | ClassNotFoundException ie) {
				// TODO Auto-generated catch block
				ie.printStackTrace();
		}
		System.out.println("Data: " +person1);
	}
}
	
