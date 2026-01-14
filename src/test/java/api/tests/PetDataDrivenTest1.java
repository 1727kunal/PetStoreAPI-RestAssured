package api.tests;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.PetEndpoints;
import api.payloads.CategoryPojo;
import api.payloads.PetDataPojo;
import api.payloads.TagsPojo;
import api.utilities.DataProviderUtility;
import io.restassured.response.Response;

public class PetDataDrivenTest1 {

	@Test(dataProviderClass = DataProviderUtility.class, dataProvider = "getPayloadData", priority = 1)
	void testCreatePetUsingExcelData(String id, String catId, String catName, String name, String photoUrl1,
			String photoUrl2, String tagId1, String tagName1, String tagId2, String tagName2, String tagId3,
			String tagName3, String status) {
		
		PetDataPojo payload = new PetDataPojo();
		CategoryPojo category = new CategoryPojo();
		List<TagsPojo> tags = new ArrayList<TagsPojo>();
		
		payload.setId(Integer.parseInt(id));
		
		category.setId(Integer.parseInt(catId));
		category.setName(catName);
		payload.setCategory(category);
		
		payload.setName(name);
		
		List<String> photoUrls = new ArrayList<String>();
		photoUrls.add(photoUrl1);
		if(!photoUrl2.isEmpty()) {
			photoUrls.add(photoUrl2);
		}
		payload.setPhotoUrls(photoUrls);
		
		TagsPojo t1 = new TagsPojo();
		t1.setId(Integer.parseInt(tagId1));
		t1.setName(tagName1);
		tags.add(t1);
		
		if(!tagId2.isEmpty() && !tagName2.isEmpty()) {
			TagsPojo t2 = new TagsPojo();
			t2.setId(Integer.parseInt(tagId2));
			t2.setName(tagName2);
			tags.add(t2);
		}
		
		if(!tagId3.isEmpty() && !tagName3.isEmpty()) {
			TagsPojo t3 = new TagsPojo();
			t3.setId(Integer.parseInt(tagId3));
			t3.setName(tagName3);
			tags.add(t3);
		}
		payload.setTags(tags);
		
		payload.setStatus(status);
		
		Response response = PetEndpoints.createPet(payload);
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(dataProviderClass = DataProviderUtility.class, dataProvider = "getAllPetIds", priority = 2)
	void testGetPetDetailsById(String data) {
		Response response = PetEndpoints.getPetById(Integer.parseInt(data));
		System.out.println(response.asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(dataProviderClass = DataProviderUtility.class, dataProvider = "getAllPetIds", priority = 3)
	void testDeletePetById(String data) {
		Response response = PetEndpoints.deletePetById(Integer.parseInt(data));
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
