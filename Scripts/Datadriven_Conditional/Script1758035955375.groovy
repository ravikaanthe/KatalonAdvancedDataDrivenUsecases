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
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

//Load Test Data

def testData = TestDataFactory.findTestData("Data Files/OrangeHRM_Login")

for (def i = 1; i <= testData.getRowNumbers(); i++) {
	def username = testData.getValue("Username", i)
	def password = testData.getValue("Password", i)
	def exepctedresult = testData.getValue("ExpectedResult", i)
	def executeFlag = testData.getValue("Execute", i)

if (executeFlag.equalsIgnoreCase("Yes")) {
WebUI.comment("Executing test for user: ${username}")

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.setText(findTestObject('Object Repository/HRM_COnditional/Page_OrangeHRM/input_Username_username'), username)

WebUI.setText(findTestObject('Object Repository/HRM_COnditional/Page_OrangeHRM/input_Password_password'), password)

WebUI.click(findTestObject('Object Repository/HRM_COnditional/Page_OrangeHRM/button_Login'))

if (exepctedresult == "Success") {

WebUI.verifyElementPresent(findTestObject('Object Repository/HRM_COnditional/Page_OrangeHRM/h6_Dashboard'), 0)
WebUI.click(findTestObject('Object Repository/HRM_COnditional/Page_OrangeHRM/i_Upgrade_oxd-icon bi-caret-down-fill oxd-u_ca92f9'))
WebUI.click(findTestObject('Object Repository/HRM_COnditional/Page_OrangeHRM/a_Logout'))

} else if (exepctedresult == "Failure") {
	WebUI.verifyElementPresent(findTestObject('Object Repository/HRM_COnditional/Page_OrangeHRM/p_Invalid credentials'), 5)
}


WebUI.closeBrowser()

} else {
	
	WebUI.comment("Skipped test for user: ${username}")
}

}
