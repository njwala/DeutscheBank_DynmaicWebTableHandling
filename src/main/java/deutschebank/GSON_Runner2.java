package deutschebank;

import com.google.gson.Gson;

public class GSON_Runner2 {

	public static void main(String[] args) {
		
		//converting Json aboject to Java obj- Deserialization
		String data="{\"name\":\"Jungkook\"}";
		Gson gson=new  Gson();
		Person person=gson.fromJson(data,Person.class);
		System.out.println(person);
		
		
	}

}
