import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

WebUI.openBrowser('')
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com')
WebUI.maximizeWindow()


WebUI.click(findTestObject('Page_CURA/btn_MakeAppointment'))

WebUI.setText(findTestObject('Page_CURA/txt_Username'), username)
WebUI.setEncryptedText(findTestObject('Page_CURA/txt_Password'), password)

WebUI.click(findTestObject('Page_CURA/btn_Login'))

if (expected_result == 'success') {
    WebUI.verifyElementPresent(
        findTestObject('Page_CURA/h2_MakeAppointment'),
        10
    )
    WebUI.comment('Login thành công với: ' + username)
} else {
    WebUI.verifyElementPresent(
        findTestObject('Page_CURA/txt_LoginFailed'),
        10
    )
    WebUI.comment('Login thất bại như mong đợi với: ' + username)
}

WebUI.closeBrowser()