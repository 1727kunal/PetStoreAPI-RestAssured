package api.endpoints;

import static io.restassured.RestAssured.*;

import api.payloads.PetDataPojo;
import io.restassured.response.Response;

public class PetEndpoints {

	public static Response createPet(PetDataPojo petPayload) {
		Response response =
		given()
			.contentType("application/json")
			.body(petPayload)
			
		.when()
			.post(Routes.createPet);
		
		return response;
	}
	
	public static Response getPetById(int petId) {
		Response response =
		given()
			.contentType("application/json")
			.pathParam("idParam", petId)
		.when()
			.get(Routes.getPet);
		
		return response;
	}
	
	public static Response updatePetById(PetDataPojo petPayload) {
		Response response =
		given()
			.contentType("application/json")
			.body(petPayload)
		.when()
			.put(Routes.updatePet);
		
		return response;
	}
	
	public static Response deletePetById(int petId) {
		Response response =
		given()
			.contentType("application/json")
			.pathParam("idParam", petId)
		.when()
			.delete(Routes.deletePet);
		
		return response;
	}

}
