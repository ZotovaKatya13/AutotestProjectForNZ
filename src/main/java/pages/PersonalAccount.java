package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class PersonalAccount {

    public SelenideElement personalAccount = $(By.xpath("//div[@class='profile__content']//div[contains(text(), 'Личный кабинет')]"));
}
