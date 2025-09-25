import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import sample.jsonParser

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.setText(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/input_Username_username'), 'Admin')

WebUI.setEncryptedText(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/input_Password_password'), 'hUKwJTbofgPU9eVlw/CnDQ==')

WebUI.click(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/button_Login'))

WebUI.click(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/span_Recruitment'))
WebUI.waitForPageLoad(10)

// Get the candidates from API Service
//Use the Json parser to drive the test data from API response
def candidates = jsonParser.getReqResCandidates(2, 5)

for (def c: candidates) {
	
	WebUI.click(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/button_Add'))
	
	WebUI.setText(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/input_Full Name_firstName'), c.firstName)
	
	//WebUI.setText(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/input_Full Name_middleName'), 'R')
	
	WebUI.setText(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/input_Full Name_lastName'), c.lastName)
	
	WebUI.setText(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/input_Email_oxd-input oxd-input--active'),
		c.email)
	
	WebUI.setText(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/input_Contact Number_oxd-input oxd-input--active'),
		c.phone)
	
	WebUI.setText(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/textarea_Notes_oxd-textarea oxd-textarea--f_0ce0e8'),
		c.notes)
	
	WebUI.click(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/button_Save'))
	
	WebUI.click(findTestObject('Object Repository/OrangeHRM_DDT/Page_OrangeHRM/span_Recruitment'))
	
}


WebUI.closeBrowser()

