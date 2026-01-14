package api.endpoints;

public class Routes {

	public static String baseURL = "https://petstore.swagger.io/v2/";

	// Pet routes or end points...
	public static String createPet = baseURL + "pet";
	public static String getPet = baseURL + "pet/{idParam}";
	public static String updatePet = baseURL + "pet";
	public static String deletePet = baseURL + "pet/{idParam}";
}
