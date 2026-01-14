package api.tests;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.PetEndpoints;
import api.payloads.CategoryPojo;
import api.payloads.PetDataPojo;
import api.payloads.TagsPojo;
import io.restassured.response.Response;

public class PetTestCases {
	
	Faker faker;
	CategoryPojo category;
	List<TagsPojo> tags;
	PetDataPojo payload;
	String petName;
	
	@BeforeClass
	void setUpPayload() {
		faker = new Faker();
		payload = new PetDataPojo();
		category = new CategoryPojo();	
		payload.setId(faker.number().numberBetween(10000, 50000));
		
		category.setId(faker.number().numberBetween(100, 500));
		category.setName(faker.animal().name());
		payload.setCategory(category);
		
		petName = faker.name().firstName();
		payload.setName(petName);
		
		List<String> photoUrls = new ArrayList<String>();
		photoUrls.add("https://www.example.com/lib/"+petName+".png");
		payload.setPhotoUrls(photoUrls);
		
		tags = new ArrayList<TagsPojo>();
		TagsPojo tag1 = new TagsPojo();
		tag1.setId(faker.number().numberBetween(500, 999));
		tag1.setName(faker.nation().language());
		tags.add(tag1);
		payload.setTags(tags);
		
		payload.setStatus("available");
	}
	
	@Test(priority = 1)
	void testCreatePet() {
		Response response = PetEndpoints.createPet(payload);
		Assert.assertEquals(response.getStatusCode(), 200,"Failed to create pet...");
//		System.out.println(response.body().asPrettyString());
	}
	
	@Test(priority = 2)
	void testGetPetDetails() {
		Response response = PetEndpoints.getPetById(payload.getId());
		System.out.println(response.body().asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200,"Failed to get pet details...");
		
		int id = response.jsonPath().getInt("id");
		Assert.assertEquals(id, payload.getId(),"IDs doesn't match...");
	}
	
	@Test(priority = 3)
	void testUpdatePetDetails() {
		//Category name updated...
		category.setName(faker.animal().name());
		payload.setCategory(category);
		
		//Tags updated...
		tags = new ArrayList<TagsPojo>();
		TagsPojo tag1 = new TagsPojo();
		tag1.setId(faker.number().numberBetween(500, 999));
		tag1.setName(faker.nation().language());
		tags.add(tag1);
		TagsPojo tag2 = new TagsPojo();
		tag2.setId(faker.number().numberBetween(500, 999));
		tag2.setName(faker.nation().language());
		tags.add(tag2);
		payload.setTags(tags);
		
		Response response = PetEndpoints.updatePetById(payload);
		System.out.println(response.body().asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200,"Failed to update pet details...");
	}
	
	@Test(priority = 4)
	void testDeletePet() {
		Response response = PetEndpoints.deletePetById(payload.getId());
		System.out.println(response.body().asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200,"Failed to delete the pet...");
	}

}
