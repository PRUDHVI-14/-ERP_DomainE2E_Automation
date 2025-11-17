	package ERP_E2E;
	
	import java.io.BufferedReader;
	import java.io.IOException;
	import java.io.InputStreamReader;
	import java.net.MalformedURLException;
	import java.net.URL;
	import java.time.Duration;
	import java.util.Random;
	
	import org.apache.poi.EncryptedDocumentException;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.remote.DesiredCapabilities;
	import org.openqa.selenium.support.ui.Select;
	import org.testng.Assert;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.Test;
	
	
    import BaseClassutility.BaseClass;
import genericUtilities.FileUtility;
import genericUtilities.JavaUtilities;
import io.appium.java_client.AppiumBy;
	import io.appium.java_client.android.AndroidDriver;
	import io.appium.java_client.android.options.UiAutomator2Options;
	import io.appium.java_client.windows.WindowsDriver;
//	import io.github.bonigarcia.wdm.WebDriverManager;
	import io.restassured.http.ContentType;
	import io.restassured.response.Response;
	
	import static io.restassured.RestAssured.*;
	
	public class ERP_Domain_E2E extends BaseClass{
	
		
		
		JavaUtilities javaUtil = new JavaUtilities();
		static FileUtility fileUtil = new FileUtility();
		private static WindowsDriver driver = null;
		
		@Test(priority = 1)
		public static void InventoryManagement() throws EncryptedDocumentException, IOException, InterruptedException {
			
			String USERNAME = "rmgyantra";
			String PASSWORD = "rmgy@9999";
			String URL = "http://49.249.28.218:8097/";
//			WebDriverManager.edgedriver().setup();
			WebDriver driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(URL);
			driver.findElement(By.id("username")).sendKeys(USERNAME);
			driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
			driver.findElement(By.xpath("//button[.='Login']")).click();
			
			//add vendors
			String name = "Prudhvi";
			String email = "dummy1@gmail.com";
			String mobileNo = fileUtil.readDataFromExcelFile("ERP_E2E", 1, 3);
			System.out.println(mobileNo);
			
			driver.findElement(By.xpath("//a[.='Vendors']")).click();
			driver.findElement(By.xpath("//span[.='Add New Vendor']")).click();
			driver.findElement(By.xpath("(//label[contains(.,'Name')]/following-sibling::input[@type='text'])[2]")).sendKeys(name);
			driver.findElement(By.xpath("(//label[contains(.,'Email')]/following-sibling::input[@type='email'])[2]")).sendKeys(email);
			driver.findElement(By.xpath("//span[.='*']/parent::label[contains(.,'Phone')]/following-sibling::input")).sendKeys(mobileNo);
			
			 WebElement categoryDropDown = driver.findElement(By.xpath("//span[.='*']/parent::label[contains(.,'Category')]/following-sibling::select"));
			 String category = fileUtil.readDataFromExcelFile("ERP_E2E", 1, 4);
			 Select obj = new Select(categoryDropDown);
			 obj.selectByValue(category);
			 
			 driver.findElement(By.xpath("//input[@type='submit' and @value='Add']")).click();
			 
			 
	
			 Thread.sleep(2000);
			 if(driver.findElement(By.xpath("//div[@role='alert' and .='Vendor "+name+" Successfully Created']")).isDisplayed()) {
				 System.out.println("Vender Successfully created");
			 driver.findElement(By.xpath("//button[@aria-label='close']")).click();
			 }
			 else 
				 System.err.println("Vender Not created");
			 
			 
			 WebElement serachByPhoneNo = driver.findElement(By.xpath("//select[@class='form-control']"));
			 Select obj1 = new Select(serachByPhoneNo);
			 obj1.selectByValue("mobileNo");
			 driver.findElement(By.xpath("//input[@placeholder='Search by Phone']")).sendKeys(mobileNo);
			 String venderID = driver.findElement(By.xpath("//tr/td[contains(.,'VID')]")).getText();
			 fileUtil.writeToExcel("ERP_E2E", 1, 2, venderID);
			 
			 
			 
			 //add products
			 driver.findElement(By.xpath("//a[.='Products']")).click();
			 String prodName = "iphone_pro_"+new Random().nextInt(1000);
			 System.out.println(prodName);
			 driver.findElement(By.xpath("//span[.='Create Product']")).click();
			 driver.findElement(By.xpath("//span[.='*']/parent::label[contains(.,'Product Name')]/following-sibling::input")).sendKeys(prodName);
			 WebElement prodCategory = driver.findElement(By.xpath("//select[@name='productCategory']"));
			Select prodObj = new Select(prodCategory);
			prodObj.selectByValue(category);
			driver.findElement(By.xpath("//span[.='*']/parent::label[contains(.,'Quantity')]/following-sibling::input")).sendKeys(fileUtil.readDataFromExcelFile("ERP_E2E", 1, 8));
			driver.findElement(By.xpath("//span[.='*']/parent::label[contains(.,'Price Per Unit($)')]/following-sibling::input")).sendKeys(fileUtil.readDataFromExcelFile("ERP_E2E", 1, 9));
			WebElement venderIdinput = driver.findElement(By.xpath("//select[@name='vendorId']"));
			Select venderObj = new Select(venderIdinput);
			venderObj.selectByVisibleText("Prudhvi - (Electronics)");
			driver.findElement(By.xpath("//input[@type='submit' and @value='Add product']")).click();
	
			 Thread.sleep(2000);
			 if(driver.findElement(By.xpath("//div[@role='alert' and .='Product "+prodName+" Successfully Added'] ")).isDisplayed()) {
				 System.out.println("Product is  Successfully Added");
			 driver.findElement(By.xpath("//button[@aria-label='close']")).click();
			 }
			 else 
				 System.err.println("Products Not created");
			 
			 Thread.sleep(2000);
			 WebElement serachByProdName = driver.findElement(By.xpath("//select[@class='form-control']"));
			 Select obj2 = new Select(serachByProdName);
			 obj2.selectByValue("productName");
			 driver.findElement(By.xpath("//input[@placeholder='Search by product Name']")).sendKeys(prodName);
			 String prodId = driver.findElement(By.xpath("//tr/td[contains(.,'IM_PROD')]")).getText();
			 fileUtil.writeToExcel("ERP_E2E", 1, 6, prodId);
			 fileUtil.writeToExcel("ERP_E2E", 1, 5, prodName);
			 Thread.sleep(3000);
			 driver.close();
		}
		
		
		@Test(priority = 2)
		public void ninzaCRM() throws EncryptedDocumentException, IOException {
	//		swagger documnet of ninzaCRM --> http://49.249.28.218:8091/swagger-ui.html
			
			String USERNAME = "rmgyantra";
			String PASSWORD = "rmgy@9999";
			
			String prodId = fileUtil.readDataFromExcelFile("ERP_E2E", 1, 6);
			
			String BaseURI = "http://49.249.28.218:8098";
			
			//Create Campaign
			String campainName = "Latest"+javaUtil.getRandomNum(30);
			String targetSize = fileUtil.readDataFromExcelFile("ERP_E2E", 1, 11);
			System.out.println("=======Create Campaign=====");
			String campainBody = "{\r\n"
					+ "  \"campaignId\": \"string\",\r\n"
					+ "  \"campaignName\": \""+campainName+"\",\r\n"
					+ "  \"campaignStatus\": \"string\",\r\n"
					+ "  \"description\": \"string\",\r\n"
					+ "  \"expectedCloseDate\": \"string\",\r\n"
					+ "  \"targetAudience\": \"string\",\r\n"
					+ "  \"targetSize\": "+targetSize+"\r\n"
					+ "}";
			Response campaignResp = given()
				.contentType(ContentType.JSON)
				.body(campainBody)
			.when()
				.post(BaseURI+"/campaign");
			campaignResp.then()
			.log().all();
			String campaignId = campaignResp.jsonPath().get("campaignId");
			
			fileUtil.writeToExcel("ERP_E2E", 1, 10, campaignId);
			System.out.println(campaignId);
			
			
			
			//Create Contact
			System.out.println("=======Create Contact=====");
	
			String organizationName = "IPL";
			String email = "dummy767"+ javaUtil.getRandomNum(200)+"@gmail.com";
			String phoneNo = "98763"+javaUtil.getRandomNum(10000);
			
			String contactBody = "{\r\n"
					+ "  \"campaign\": {\r\n"
					+ "    \"campaignId\": \"\",\r\n"
					+ "    \"campaignName\": \"string\",\r\n"
					+ "    \"campaignStatus\": \"string\",\r\n"
					+ "    \"description\": \"string\",\r\n"
					+ "    \"expectedCloseDate\": \"string\",\r\n"
					+ "    \"targetAudience\": \"string\",\r\n"
					+ "    \"targetSize\": "+targetSize+"\r\n"
					+ "  },\r\n"
					+ "  \"contactId\": \"string\",\r\n"
					+ "  \"contactName\": \"Rcb franchise\",\r\n"
					+ "  \"department\": \"string\",\r\n"
					+ "  \"email\": \""+email+"\",\r\n"
					+ "  \"mobile\": \""+phoneNo+"\",\r\n"
					+ "  \"officePhone\": \"string\",\r\n"
					+ "  \"organizationName\": \""+organizationName+"\",\r\n"
					+ "  \"title\": \"ipl\"\r\n"
					+ "}";
			Response contactResp = given()
					.queryParam("campaignId", campaignId)
					.contentType(ContentType.JSON)
					.body(contactBody)
				.when()
					.post(BaseURI+"/contact");
			contactResp.then()
				.log().all();
				String contactId = contactResp.jsonPath().get("contactId");
				fileUtil.writeToExcel("ERP_E2E", 1, 12, contactId);
				System.out.println(contactId);
				
				
				//Generate Lead  
				System.out.println("=======Lead Creation=====");
	
				String leadName = "Akash"+javaUtil.getRandomNum(50);
				String company = "Google";
				String leadSource = "LinkedIn";
				String industry = "IT";
				String leadStatus = "converted";
				
				String leadBody = "{\r\n"
						+ "  \"address\": \"string\",\r\n"
						+ "  \"annualRevenue\": 0,\r\n"
						+ "  \"assignedTo\": \"string\",\r\n"
						+ "  \"campaign\": {\r\n"
						+ "    \"campaignId\": \""+campaignId+"\",\r\n"
						+ "    \"campaignName\": \"string\",\r\n"
						+ "    \"campaignStatus\": \"string\",\r\n"
						+ "    \"description\": \"string\",\r\n"
						+ "    \"expectedCloseDate\": \"string\",\r\n"
						+ "    \"targetAudience\": \"string\",\r\n"
						+ "    \"targetSize\": 0\r\n"
						+ "  },\r\n"
						+ "  \"city\": \"string\",\r\n"
						+ "  \"company\": \""+company+"\",\r\n"
						+ "  \"country\": \"string\",\r\n"
						+ "  \"description\": \"string\",\r\n"
						+ "  \"email\": \""+email+"\",\r\n"
						+ "  \"industry\": \""+industry+"\",\r\n"
						+ "  \"leadId\": \"string\",\r\n"
						+ "  \"leadSource\": \""+leadSource+"\",\r\n"
						+ "  \"leadStatus\": \""+leadStatus+"\",\r\n"
						+ "  \"name\": \"string\",\r\n"
						+ "  \"noOfEmployees\": 0,\r\n"
						+ "  \"phone\": \""+phoneNo+"\",\r\n"
						+ "  \"postalCode\": 0,\r\n"
						+ "  \"rating\": \"string\",\r\n"
						+ "  \"secondaryEmail\": \"string\",\r\n"
						+ "  \"website\": \"string\"\r\n"
						+ "}";
				
				
				Response leadResp = given()
						.queryParam("campaignId", campaignId)
						.contentType(ContentType.JSON)
						.body(contactBody)
					.when()
						.post(BaseURI+"/lead");
				leadResp.then()
					.log().all();
					String leadId = leadResp.jsonPath().get("leadId");
					fileUtil.writeToExcel("ERP_E2E", 1, 14, leadId);
					System.out.println(leadId);
					
					
			//create opportuity
					System.out.println("=======Create Opportunity=====");
	
					int amt = javaUtil.getRandomNum(200000);
					String businessType = "Marketing";
					String nextStep = "meeting";
					String salesStage = "Acknowledgement done";
					
				
				String opportunityBody = "{\r\n"
						+ "  \"amount\": \"string\",\r\n"
						+ "  \"assignedTo\": \"string\",\r\n"
						+ "  \"businessType\": \""+businessType+"\",\r\n"
						+ "  \"description\": \"string\",\r\n"
						+ "  \"expectedCloseDate\": \"string\",\r\n"
						+ "  \"lead\": {\r\n"
						+ "    \"address\": \"string\",\r\n"
						+ "    \"annualRevenue\": "+amt+",\r\n"
						+ "    \"assignedTo\": \"string\",\r\n"
						+ "    \"campaign\": {\r\n"
						+ "      \"campaignId\": \"string\",\r\n"
						+ "      \"campaignName\": \"string\",\r\n"
						+ "      \"campaignStatus\": \"string\",\r\n"
						+ "      \"description\": \"string\",\r\n"
						+ "      \"expectedCloseDate\": \"string\",\r\n"
						+ "      \"targetAudience\": \"string\",\r\n"
						+ "      \"targetSize\": 0\r\n"
						+ "    },\r\n"
						+ "    \"city\": \"string\",\r\n"
						+ "    \"company\": \"string\",\r\n"
						+ "    \"country\": \"string\",\r\n"
						+ "    \"description\": \"string\",\r\n"
						+ "    \"email\": \"string\",\r\n"
						+ "    \"industry\": \"string\",\r\n"
						+ "    \"leadId\": \"string\",\r\n"
						+ "    \"leadSource\": \"string\",\r\n"
						+ "    \"leadStatus\": \"string\",\r\n"
						+ "    \"name\": \"string\",\r\n"
						+ "    \"noOfEmployees\": 0,\r\n"
						+ "    \"phone\": \"string\",\r\n"
						+ "    \"postalCode\": 0,\r\n"
						+ "    \"rating\": \"string\",\r\n"
						+ "    \"secondaryEmail\": \"string\",\r\n"
						+ "    \"website\": \"string\"\r\n"
						+ "  },\r\n"
						+ "  \"nextStep\": \""+nextStep+"\",\r\n"
						+ "  \"opportunityId\": \"string\",\r\n"
						+ "  \"opportunityName\": \""+leadName+"\",\r\n"
						+ "  \"probability\": \"string\",\r\n"
						+ "  \"salesStage\": \""+salesStage+"\"\r\n"
						+ "}";
				
				
				Response opportunityResp = given()
						.queryParam("campaignId", campaignId)
						.queryParam("leadId", leadId)
						.contentType(ContentType.JSON)
						.body(opportunityBody)
					.when()
						.post(BaseURI+"/opportunity");
				opportunityResp.then()
					.log().all();
					String opportunityId = opportunityResp.jsonPath().get("opportunityId");
					fileUtil.writeToExcel("ERP_E2E", 1, 19, opportunityId);
					System.out.println(opportunityId);
					
					
					//create Quote
					System.out.println("=======Create Quote=====");
	
					
					String quoteBody = "{\r\n"
							+ "  \"opportunityId\": \""+opportunityId+"\",\r\n"
							+ "  \"contactId\": \""+contactId+"\",\r\n"
							+ "  \"quotes\": {\r\n"
							+ "    \"quoteId\": null,\r\n"
							+ "    \"quoteStage\": \"sfd\",\r\n"
							+ "    \"netTotal\": 99,\r\n"
							+ "    \"shippingAndHandlingCharges\": 0,\r\n"
							+ "    \"discount\": 0,\r\n"
							+ "    \"grandTotal\": 99,\r\n"
							+ "    \"subject\": \"Quote for iPhones\",\r\n"
							+ "    \"validTill\": \"2025-12-31\"\r\n"
							+ "  },\r\n"
							+ "  \"products\": [\r\n"
							+ "    {\r\n"
							+ "      \"productId\": \""+prodId+"\",\r\n"
							+ "      \"productName\": \"Iphone\",\r\n"
							+ "      \"price\": \"99\"\r\n"
							+ "    }\r\n"
							+ "  ],\r\n"
							+ "  \"billingAddress\": {\r\n"
							+ "    \"address\": \"Jayanagar\",\r\n"
							+ "    \"poBox\": \"Jayanagar\",\r\n"
							+ "    \"city\": \"Bangalore\",\r\n"
							+ "    \"state\": \"Karnataka\",\r\n"
							+ "    \"postalCode\": \"560007\",\r\n"
							+ "    \"country\": \"India\"\r\n"
							+ "  },\r\n"
							+ "  \"shippingAddress\": {\r\n"
							+ "    \"address\": \"Jayanagar\",\r\n"
							+ "    \"poBox\": \"Jayanagar\",\r\n"
							+ "    \"city\": \"bangalore\",\r\n"
							+ "    \"state\": \"Karnataka\",\r\n"
							+ "    \"postalCode\": \"560007\",\r\n"
							+ "    \"country\": \"India\"\r\n"
							+ "  },\r\n"
							+ "  \"productQuantities\": {\r\n"
							+ "    \""+prodId+"\": 1\r\n"
							+ "  }\r\n"
							+ "}\r\n"
							+ "";
					
					Response quoteResp = given()
							.queryParam("campaignId", campaignId)
							.queryParam("leadId", leadId)
							.queryParam("contactId", contactId)
							.queryParam("opportunityId", opportunityId)
							.queryParam("productId", prodId)
							.contentType(ContentType.JSON)
							.body(quoteBody)
						.when()
							.post(BaseURI+"/quote");
					quoteResp.then()
						.log().all();
						String quoteId = quoteResp.jsonPath().get("quoteId");
						fileUtil.writeToExcel("ERP_E2E", 1, 21, quoteId);
						System.out.println(quoteId);
						
					//create sales order
						System.out.println("=======Create Sales Order=====");
	
						
						String salesBody = "{\r\n"
								+ "    \"opportunityId\": \""+opportunityId+"\",\r\n"
								+ "    \"contactId\": \""+contactId+"\",\r\n"
								+ "    \"quoteId\": \""+quoteId+"\",\r\n"
								+ "    \"salesOrder\": {\r\n"
								+ "        \"quoteId\": \""+quoteId+"\",\r\n"
								+ "        \"subject\": \"salesOrder for iphones\",\r\n"
								+ "        \"validTill\": \"14-04-2030\",\r\n"
								+ "        \"status\": \"InProgress\",\r\n"
								+ "        \"netTotal\": 99,\r\n"
								+ "        \"shippingAndHandlingCharges\": \"\",\r\n"
								+ "        \"discount\": \"\",\r\n"
								+ "        \"grandTotal\": 99\r\n"
								+ "    },\r\n"
								+ "    \"products\": [\r\n"
								+ "        {\r\n"
								+ "            \"productId\": \""+prodId+"\",\r\n"
								+ "            \"productName\": \"iphone 381\",\r\n"
								+ "            \"price\": \"99\"\r\n"
								+ "        }\r\n"
								+ "    ],\r\n"
								+ "    \"billingAddress\": {\r\n"
								+ "        \"address\": \"Kolar\",\r\n"
								+ "        \"poBox\": \"Jayanagar\",\r\n"
								+ "        \"city\": \"Kolar\",\r\n"
								+ "        \"state\": \"Karnataka\",\r\n"
								+ "        \"postalCode\": \"560085\",\r\n"
								+ "        \"country\": \"India\"\r\n"
								+ "    },\r\n"
								+ "    \"shippingAddress\": {\r\n"
								+ "        \"address\": \"Kolar\",\r\n"
								+ "        \"poBox\": \"Jayanagar\",\r\n"
								+ "        \"city\": \"Kolar\",\r\n"
								+ "        \"state\": \"Karnataka\",\r\n"
								+ "        \"postalCode\": \"560085\",\r\n"
								+ "        \"country\": \"India\"\r\n"
								+ "    },\r\n"
								+ "    \"productQuantities\": {\r\n"
								+ "        \""+prodId+"\": 1\r\n"
								+ "    }\r\n"
								+ "}";
				
				
				Response salesresp = given()
						.queryParam("campaignId", campaignId)
						.queryParam("leadId", leadId)
						.queryParam("contactId", contactId)
						.queryParam("opportunityId", opportunityId)
						.queryParam("productId", prodId)
						.queryParam("quoteId", quoteId)
						.contentType(ContentType.JSON)
						.body(salesBody)
					.when()
						.post(BaseURI+"/sales-order");
				salesresp.then()
					.log().all();
					String salesOrderId = salesresp.jsonPath().get("orderId");
					System.out.println(salesOrderId);
					
					String addressId = salesresp.jsonPath().get("billingAddress.addressId");
					fileUtil.writeToExcel("ERP_E2E", 1, 22, salesOrderId);
					System.out.println(addressId);
					
					
				//Create Invoice
					System.out.println("=======Create Invoice=====");
					String invoiceBody = "{\r\n"
							+ "  \"billingAddress\": {\r\n"
							+ "    \"addressId\": \""+addressId+"\"\r\n"
							+ "  },\r\n"
							+ "  \"contactId\": \""+contactId+"\",\r\n"
							+ "  \"invoice\": {\r\n"
							+ "    \"billingAddress\": {\r\n"
							+ "      \"addressId\": \""+addressId+"\"\r\n"
							+ "    },\r\n"
							+ "    \"contact\": {\r\n"
							+ "      \"campaign\": {\r\n"
							+ "        \"campaignId\": \""+campaignId+"\"\r\n"
							+ "      },\r\n"
							+ "      \"contactId\": \""+contactId+"\"\r\n"
							+ "    },\r\n"
							+ "    \"invoiceId\": \""+" " +"\",\r\n"
							+ "    \"products\": [\r\n"
							+ "      {\r\n"
							+ "        \"productId\": \""+prodId+"\"\r\n"
							+ "      }\r\n"
							+ "    ],\r\n"
							+ "    \"salesOrder\": {\r\n"
							+ "      \"billingAddress\": {\r\n"
							+ "        \"addressId\": \""+addressId+"\"\r\n"
							+ "      },\r\n"
							+ "      \"contact\": {\r\n"
							+ "        \"campaign\": {\r\n"
							+ "          \"campaignId\": \""+campaignId+"\"\r\n"
							+ "        },\r\n"
							+ "        \"contactId\": \""+contactId+"\"\r\n"
							+ "      },\r\n"
							+ "      \"opportunity\": {\r\n"
							+ "        \"lead\": {\r\n"
							+ "          \"campaign\": {\r\n"
							+ "            \"campaignId\": \""+campaignId+"\"\r\n"
							+ "          },\r\n"
							+ "          \"leadId\": \""+leadId+"\"\r\n"
							+ "        },\r\n"
							+ "        \"opportunityId\": \""+opportunityId+"\"\r\n"
							+ "      },\r\n"
							+ "      \"orderId\": \""+salesOrderId+"\",\r\n"
							+ "      \"products\": [\r\n"
							+ "        {\r\n"
							+ "          \"productId\": \""+prodId+"\"\r\n"
							+ "        }\r\n"
							+ "      ],\r\n"
							+ "      \"quote\": {\r\n"
							+ "        \"billingAddress\": {\r\n"
							+ "          \"addressId\": \""+addressId+"\"\r\n"
							+ "        },\r\n"
							+ "        \"contact\": {\r\n"
							+ "          \"campaign\": {\r\n"
							+ "            \"campaignId\": \""+campaignId+"\"\r\n"
							+ "          },\r\n"
							+ "          \"contactId\": \""+contactId+"\"\r\n"
							+ "        },\r\n"
							+ "        \"opportunity\": {\r\n"
							+ "          \"lead\": {\r\n"
							+ "            \"campaign\": {\r\n"
							+ "              \"campaignId\": \""+campaignId+"\"\r\n"
							+ "            },\r\n"
							+ "            \"leadId\": \""+leadId+"\"\r\n"
							+ "          },\r\n"
							+ "          \"opportunityId\": \""+opportunityId+"\"\r\n"
							+ "        },\r\n"
							+ "        \"products\": [\r\n"
							+ "          {\r\n"
							+ "            \"productId\": \""+prodId+"\"\r\n"
							+ "          }\r\n"
							+ "        ],\r\n"
							+ "        \"quoteId\": \""+quoteId+"\",\r\n"
							+ "        \"shippingAddress\": {\r\n"
							+ "          \"addressId\": \""+addressId+"\"\r\n"
							+ "        }\r\n"
							+ "      },\r\n"
							+ "      \"shippingAddress\": {\r\n"
							+ "        \"addressId\": \""+addressId+"\"\r\n"
							+ "      }\r\n"
							+ "    },\r\n"
							+ "    \"shippingAddress\": {\r\n"
							+ "      \"addressId\": \""+addressId+"\"\r\n"
							+ "    }\r\n"
							+ "  },\r\n"
							+ "  \"orderId\": \""+salesOrderId+"\",\r\n"
							+ "  \"productQuantities\": {\r\n"
							+ "    \""+prodId+"\": 1\r\n"
							+ "  },\r\n"
							+ "  \"products\": [\r\n"
							+ "    {\r\n"
							+ "      \"productId\": \""+prodId+"\"\r\n"
							+ "    }\r\n"
							+ "  ],\r\n"
							+ "  \"shippingAddress\": {\r\n"
							+ "    \"addressId\": \""+addressId+"\"\r\n"
							+ "  }\r\n"
							+ "}";
					
					Response invoiceResp = given()
							.queryParam("campaignId", campaignId)
							.queryParam("leadId", leadId)
							.queryParam("contactId", contactId)
							.queryParam("opportunityId", opportunityId)
							.queryParam("productId", prodId)
							.queryParam("quoteId", quoteId)
							.contentType(ContentType.JSON)
							.body(invoiceBody)
						.when()
							.post(BaseURI+"/invoice");
					invoiceResp.then()
						.log().all();
						String invoiceOrderId = invoiceResp.jsonPath().get("invoiceId");
						fileUtil.writeToExcel("ERP_E2E", 1, 23, invoiceOrderId);
						System.out.println(invoiceOrderId);
		}
		
		@Test(priority = 3)
		public void verifyInvoiceIDInBRM_DesktopAPP() throws EncryptedDocumentException, IOException {
	//		try {
	//            // ✅ Path to your JAR file
	//            String jarPath = "C:\\Users\\User\\Documents\\DeepakSir_Challenges\\ERP_E2E_Scenario\\Desktop_BRM_Automation.jar";
	//            
	//
	//            // ✅ Argument you want to pass (e.g., INVOICE_00024)
	//            String invoiceNumber = fileUtil.readDataFromExcelFile("ERP_E2E", 1, 23);
	//            String portNo = "9965";//based the server port running give the same port number
	//
	//            // ✅ Build the command
	//            String[] command = {"java", "-jar", jarPath, portNo, invoiceNumber};
	//
	//            // ✅ Create a process builder
	//            ProcessBuilder processBuilder = new ProcessBuilder(command);
	//
	//            // ✅ Optional: Set working directory (where JAR runs)
	//            processBuilder.directory(new java.io.File("C:\\Users\\User\\Documents\\DeepakSir_Challenges\\ERP_E2E_Scenario"));
	//
	//            // ✅ Start the process
	//            Process process = processBuilder.start();
	//
	//            // ✅ Read and print the output from the JAR
	//            BufferedReader reader = new BufferedReader(
	//                    new InputStreamReader(process.getInputStream()));
	//            String line;
	//            while ((line = reader.readLine()) != null) {
	//                System.out.println(line);
	//            }
	//
	//            // ✅ Wait for the process to complete
	//            int exitCode = process.waitFor();
	//            System.out.println("\nProcess exited with code: " + exitCode);
	//
	//        } catch (Exception e) {
	//            e.printStackTrace();
	//        }
			
			String invoiceId = fileUtil.readDataFromExcelFile("ERP_E2E", 1, 23);
			 try {
		            // 1️⃣ Set Desired Capabilities
		            DesiredCapabilities caps = new DesiredCapabilities();
		            caps.setCapability("platformName", "Windows");
		            caps.setCapability("deviceName", "WindowsPC");
		            caps.setCapability("app", "C:\\Program Files\\brm-app\\brm-app.exe");
		            caps.setCapability("newCommandTimeout", 300);
	
		            // 2️⃣ Connect to WinAppDriver
		            driver = new WindowsDriver(new URL("http://127.0.0.1:4723/"), caps);
	
		            Thread.sleep(3000);
	
		            // 3️⃣ Login actions
		            String username = "rmgyantra";
		            for(int i=0;i<username.length();i++) {
		            	String c = ""+username.charAt(i);
		            	driver.findElement(AppiumBy.accessibilityId("username")).sendKeys(c);
		            }
		            String password = "rmgy@9999";
		            for(int i=0;i<password.length();i++) {
		            	String c = ""+password.charAt(i);
		            	driver.findElement(AppiumBy.accessibilityId("password")).sendKeys(c);
		            }
		            driver.findElement(AppiumBy.accessibilityId("loginButton")).click();
	
		            Thread.sleep(4000);
	
		            // 4️⃣ Navigate and verify
		            driver.findElement(AppiumBy.name("Invoices")).click();
		            Thread.sleep(3000);
		            driver.findElement(AppiumBy.accessibilityId("refreshInvoices")).click();
		            Thread.sleep(3000);
	
		            WebElement invoiceElement = driver.findElement(AppiumBy.name(invoiceId));
		            String text = invoiceElement.getText();
	
		            System.out.println("Invoice found: " + text);
		            System.out.println("✅ Successfully verified in Desktop BRM application");
	
		        } catch (MalformedURLException e) {
		            e.printStackTrace();
		        } catch (InterruptedException e) {
		            e.printStackTrace();
		        } finally {
		            if (driver != null) {
		                driver.quit();
		            }
		        }
		}
		
		
		@Test(priority = 4)
		public void logiTrackMobileAutomation() throws EncryptedDocumentException, IOException, InterruptedException {
			UiAutomator2Options options = new UiAutomator2Options();
			String invoiceID = fileUtil.readDataFromExcelFile("ERP_E2E", 1, 23);
	
	        options.setPlatformName("Android");
	        options.setDeviceName("emulator-5554");
	        options.setAutomationName("UiAutomator2");
	        options.setAppPackage("com.acoe.logistics_app");
	        options.setAppActivity("com.acoe.logistics_app.MainActivity");
	        options.setNoReset(true);
	        options.amend("appium:forceAppLaunch", true);
	
	        AndroidDriver driver = new AndroidDriver(
	            new URL(" http://127.0.0.1:4723/"), options);
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        
	        driver.findElement(By.id("com.acoe.logistics_app:id/usernameEditText")).sendKeys("rmgyantra");
	        
	        driver.findElement(By.id("com.acoe.logistics_app:id/passwordEditText")).sendKeys("rmgy@9999");
	        
	        
	
	        driver.findElement(By.id("com.acoe.logistics_app:id/loginButton")).click();
	        
	        Thread.sleep(2000);
	       boolean homeHeading = driver.findElement(By.xpath("//android.widget.TextView[contains(@class,\"android.widget.TextView\") and normalize-space(@text)=\"LogiTrack\"]")).isDisplayed();
	        
	        
	       Assert.assertTrue(homeHeading);
	       
	       driver.findElement(By.id("com.acoe.logistics_app:id/searchInput")).sendKeys(invoiceID);
	       
	       Thread.sleep(3000); 
	       
	       String actualText = driver.findElement(By.id("com.acoe.logistics_app:id/invoice_id")).getText();
	       
	       System.out.println(actualText);
	//       Assert.assertEquals(actualText, "INVOICE_00");
		}
		
	}
