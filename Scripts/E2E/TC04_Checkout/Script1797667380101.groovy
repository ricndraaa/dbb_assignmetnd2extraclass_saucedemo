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

String productName = 'Sauce Labs Backpack'
String firstName   = 'Eric'
String lastName    = 'Indrawan'
String postalCode  = '14045'

WebUI.callTestCase(findTestCase('Test Cases/Common/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.waitForElementClickable(findTestObject('Object Repository/Product/btn_add_to_cart', [('productName') : productName]), 10)
WebUI.click(findTestObject('Object Repository/Product/btn_add_to_cart', [('productName') : productName]))

WebUI.click(findTestObject('Object Repository/Product/btn_cart'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Cart/txt_item_name', [('productName') : productName]), 10)

WebUI.click(findTestObject('Object Repository/Cart/btn_checkout'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout/input_firstname'), 10)
WebUI.setText(findTestObject('Object Repository/Checkout/input_firstname'), firstName)
WebUI.setText(findTestObject('Object Repository/Checkout/input_lastname'), lastName)
WebUI.setText(findTestObject('Object Repository/Checkout/input_postalcode'), postalCode)

WebUI.click(findTestObject('Object Repository/Checkout/btn_continue'))

WebUI.waitForElementClickable(findTestObject('Object Repository/Checkout/btn_finish'), 10)
WebUI.click(findTestObject('Object Repository/Checkout/btn_finish'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Product/lbl_title'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/Product/lbl_title'), 'Checkout: Complete!')

WebUI.closeBrowser()