package TestNGPrograms;

import org.testng.annotations.DataProvider;

public class DataProviderDiffClass1 {

	@DataProvider(name = "Login")
	public Object[][] data(){
		
		return new Object [][] {{"deepak@gmail.com","Deepak@123"},{"balaji@gmail.com","balaji@1965"},
			{"Lakshmidevi@gmail.com","Lakshmi@1971"}};
		
		
	}
}
