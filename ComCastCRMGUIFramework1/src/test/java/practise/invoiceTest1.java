package practise;

import org.testng.Assert;
import org.testng.annotations.Test;

public class invoiceTest1 {
	@Test(retryAnalyzer=com.comcast.crm.listenerutility.RetryListenerImp.class)

	public void createsimcardTest() {
		System.out.println("execute create invoiceTest");
	
		Assert.assertEquals(" " ,"Login");
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");
}
}