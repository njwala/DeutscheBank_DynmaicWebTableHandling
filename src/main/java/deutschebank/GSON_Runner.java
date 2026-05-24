package deutschebank;

import com.google.gson.Gson;

public class GSON_Runner {

	public static void main(String[] args) {
		Person person2=new Person("Jungkook");
		System.out.println(person2);
		//converting Java aboject to json obj- serialization
		
		Gson gson=new  Gson();
		String name=gson.toJson(person2);
		System.out.println(name);
		
		// convert json to pretty format
		Gson gsonPretty=new Gson();
		String formattedData=gsonPretty.toJson(person2);
		System.out.println(formattedData);
		
	}

}
