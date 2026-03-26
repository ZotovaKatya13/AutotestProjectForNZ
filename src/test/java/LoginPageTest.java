import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PersonalAccount;
import utils.CookiesHelper;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.refresh;
import static java.lang.Thread.sleep;
import static org.testng.Assert.assertEquals;

public class LoginPageTest extends BaseTest {
    LoginPage loginPage = new LoginPage();
    PersonalAccount personalAccount = new PersonalAccount();

    @Test
    public void testLoginPage() throws InterruptedException {

        loginPage.profileButton.click();
        loginPage.formAuthorization.shouldBe(Condition.visible, Duration.ofSeconds(10));
        loginPage.titleFormAuthorizationBefore.shouldHave(Condition.exactText("Войдите или зарегистрируйтесь"));
        loginPage.inputFormNumberPhone.click();
        loginPage.inputFormNumberPhone.sendKeys("9696791313");
        loginPage.buttonNumberPhone.click();
        loginPage.titleFormAuthorizationAfter.shouldHave(Condition.exactText("Введите код"), Duration.ofSeconds(20));
        loginPage.inputEnteringCode.click();
        loginPage.inputEnteringCode.sendKeys(loginPage.code);
        loginPage.locationCity.click();
        personalAccount.personalAccount.shouldHave(Condition.exactText("Личный кабинет"), Duration.ofSeconds(20));


        String actual = personalAccount.personalAccount.getValue();
        String expected = "Личный кабинет";
        assertEquals("Не осуществился переход в ЛК.\n Expected: " + expected + "\nActual: " + actual,
                expected, actual);

    }
}
