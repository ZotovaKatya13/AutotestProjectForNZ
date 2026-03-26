package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    public String phone = "9696791313";
    public String code = "11111";

    public SelenideElement locationCity = $(By.xpath("//button[@class='custom-button custom-button--primary custom-button--sm location-confirmation-panel__action']"));
    public SelenideElement profileButton = $(By.xpath("//button[@aria-label='Профиль']"));
    public SelenideElement formAuthorization = $(By.xpath("//div[@class='default-panel-wrapper']"));
    public SelenideElement titleFormAuthorizationBefore = $(By.xpath("//div[contains(text(), 'Войдите или зарегистрируйтесь')]"));
    public SelenideElement inputFormNumberPhone = $(By.xpath("//input[@id='phoneInput']"));
    public SelenideElement buttonNumberPhone = $(By.xpath("//button[text()='Отправить код']"));
    public SelenideElement titleFormAuthorizationAfter = $(By.xpath("//div[contains(text(), 'Введите код')]"));
    public SelenideElement inputEnteringCode = $(By.xpath("//input[@id='code-0']"));
}

