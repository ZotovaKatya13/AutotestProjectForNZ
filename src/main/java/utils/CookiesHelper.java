package utils;
import org.openqa.selenium.Cookie;
import com.codeborne.selenide.WebDriverRunner;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.refresh;



public class CookiesHelper {
    public static void addAuthCookies() {
        Cookie cookie1 = new Cookie(
                "www_l10__user__token",
                "a14c9e1e29cec92889dcc2fb216cfd67fe6ca5cf70ef3fe1000a8d786a756bea"
        );

        Cookie cookie2 = new Cookie(
                "www_l10__user__login_attempt",
                "1747043149965"
        );
        WebDriverRunner.getWebDriver().manage().deleteAllCookies();

        WebDriverRunner.getWebDriver().manage().addCookie(cookie1);
        WebDriverRunner.getWebDriver().manage().addCookie(cookie2);

        refresh();
    }
}
