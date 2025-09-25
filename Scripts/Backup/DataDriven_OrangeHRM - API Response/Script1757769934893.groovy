// Test Cases/Recruitment/TC_AddCandidates_FromReqRes
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import sample.jsonParser

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/')

// 1) Admin Login
WebUI.setText(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/input_Username_username'), 'Admin')
WebUI.setText(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/input_Password_password'), 'admin123')
WebUI.click(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/button_Login'))

// 2) Navigate to Recruitment
WebUI.click(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/a_Recruitment'))
WebUI.waitForPageLoad(10)

// 3) Get candidates from ReqRes

def candidates = jsonParser.getReqResCandidates(2, 5) // page=2, max=5
for (def c : candidates) {
	// Open Add Candidate
	WebUI.click(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/button_Add'))

	// Fill form
	WebUI.setText(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/input_Full Name_firstName'), c.firstName)
	WebUI.setText(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/input_Full Name_lastName'), c.lastName)
	WebUI.setText(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/input_Email_oxd-input oxd-input--active'), c.email)
	WebUI.setText(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/input_Contact Number_oxd-input oxd-input--active'), c.phone)
	
	WebUI.setText(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/textarea_Notes_oxd-textarea oxd-textarea--f_0ce0e8'), c.notes)

	// Save
	WebUI.click(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/button_Save'))
	WebUI.waitForPageLoad(10)
	// Navigate back to Recruitment list for next user
	WebUI.click(findTestObject('Object Repository/Backup/OrangeHRM/Page_OrangeHRM/a_Recruitment'))
	WebUI.waitForPageLoad(10)
}

// 4) End session
WebUI.closeBrowser()