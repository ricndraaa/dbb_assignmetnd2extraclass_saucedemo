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
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.WebElement

WebUI.callTestCase(findTestCase('Test Cases/Common/Login'), [:], FailureHandling.STOP_ON_FAILURE)


WebUI.waitForElementClickable(findTestObject('Object Repository/Product/dd_sort'), 10)
WebUI.selectOptionByValue(findTestObject('Object Repository/Product/dd_sort'), 'lohi', false)

WebUI.verifyOptionSelectedByValue(findTestObject('Object Repository/Product/dd_sort'), 'lohi', false, 10)

WebUI.waitForElementVisible(findTestObject('Object Repository/Product/txt_item_price'), 10)
List<WebElement> priceElements = WebUI.findWebElements(findTestObject('Object Repository/Product/txt_item_price'), 10)

List<Double> prices = []
for (WebElement element : priceElements) {
    String priceText = element.getText()            
    String cleanText = priceText.replace('$', '')   
    prices.add(Double.parseDouble(cleanText))       
}
KeywordUtil.logInfo('Harga tampil: ' + prices)

for (int i = 0; i < prices.size() - 1; i++) {
    WebUI.verifyLessThanOrEqual(prices[i], prices[i + 1])
}

WebUI.closeBrowser()

