package sample

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.testobject.ObjectRepository as OR
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import groovy.json.JsonSlurper

import internal.GlobalVariable

public class jsonParser {

	@Keyword
	static List<Map<String, String>> getReqResCandidates(int page = 2, int max = 5) {
		def testObject

		//Load or create TestObect from Object Repository OR
		try {
			testObject = OR.findTestObject('Object Repository/APIServiceRequest/GetUsers')
		} catch (Exception e) {
			testObject = null
		}

		//Fallback": If TestObject not found, create new one

		if (testObject == null) {
			testObject = new RequestObject("dynamicReqRes")
			testObject.setRestRequestMethod("GET")
		}

		//Always pass the URL dynamically
		testObject.setRestUrl("https://reqres.in/api/users?page=${page}")

		//send request
		def response = WS.sendRequest(testObject)
		def json = new JsonSlurper().parseText(response.getResponseBodyContent())

		//Extract 'data' array

		def users = (json?.data?: []) as List
		users = users.take(max)

		//transform into candidate format with key value pair
		def candidates = []

		users.each { user ->

			candidates << [

				id : user.id?.toString(),

				firstName : user.first_name?.toString(),

				lastName : user.last_name?.toString(),

				email : user.email?.toString(),

				avatar : user.avatar?.toString(),

				phone : randomPhone(),

				notes : "Imported ReqRes user ID=${user.id} at ${new Date()}"

			]
		}

		return candidates
	}

	private static String randomPhone() {

		def r = new Random()

		"555-${100 + r.nextInt(900)}-${1000 + r.nextInt(9000)}"
	}
}