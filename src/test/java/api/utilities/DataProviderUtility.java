package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviderUtility {
	
	@DataProvider
	public String [][] getPayloadData() {
		ExcelUtility e = new ExcelUtility("C:\\Users\\admin\\Eclipse-Workspace-3\\PetStoreAPI\\TestData\\PetStore-TestData.xlsx");
		String [][] data = e.getAllData("AllData");
		return data;
	}
	
	@DataProvider
	public String [][] getAllPetIds(){
		ExcelUtility e = new ExcelUtility("C:\\Users\\admin\\Eclipse-Workspace-3\\PetStoreAPI\\TestData\\PetStore-TestData.xlsx");
		String [][] data = e.getAllData("PetIDs");
		return data;
	}
	
}
