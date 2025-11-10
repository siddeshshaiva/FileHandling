package json;

//1. Need the Json Dependency to read the Json object
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonFile {
	public static void main(String[] args) throws Exception {
		// 2.create the object of json parser
		JSONParser j = new JSONParser();
		// 3.Load the json File
		FileReader fr = new FileReader(
				"C:\\Users\\sidde\\eclipse-workspace\\siddesh\\JsonProject\\src\\json\\mydata.json");
		// 4.parse the json content
		Object o = j.parse(fr);
		// 5.convert the parsing object to Json object
		JSONObject details = (JSONObject) o;
		// 6.Read the data from Json File
		String username = (String) details.get("username");
		String password = (String) details.get("password");
		Long Age = (Long) details.get("Age");
		// print the data:
		System.out.println("Username is " + username);
		System.out.println("Password is " + password);
		System.out.println("Age is " + Age);

	}

}
