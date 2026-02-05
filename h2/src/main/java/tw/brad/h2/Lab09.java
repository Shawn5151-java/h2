package tw.brad.h2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class Lab09 {

	public static void main (String[] args) {
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> map = new HashMap<>();
		map.put("name", "Alice");
		map.put("age", 18);
		String json = "";

		try {
			mapper.writeValueAsString(map);
		} catch (JacksonException je) {
			System.out.println(je);
		}
		System.out.println(json);
		System.out.println("---------");

		String json2 = """
								{
				  "date" : "1996-07-08 00:00:00",
				  "details" : [ {
				    "pname" : "Gustaf's Knckebrd",
				    "price" : 16.8000,
				    "qty" : 6
				  }, {
				    "pname" : "Ravioli Angelo",
				    "price" : 15.6000,
				    "qty" : 15
				  }, {
				    "pname" : "Louisiana Fiery Hot Pepper Sauce",
				    "price" : 16.8000,
				    "qty" : 20
				  } ],
				  "employee" : "Leverling",
				  "customer" : "Victuailles en stock"
				}
								""";

		Map<String, Object> result;
		result = mapper.readValue(json2, new TypeReference<Map<String, Object>>() {
		});
		System.out.println(result.get("date"));
		System.out.println(result.get("employee"));
		System.out.println(result.get("customer"));
		List<Map<String,Object>> details = (List<Map<String,Object>>)result.get("details");
		System.out.println(details.size());
		System.out.println(details.get(0).get("panme"));
	}

}
