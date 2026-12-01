import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

    public class LaunchBrowser {

        public static void main(String[] args) {

            WebDriver driver = new ChromeDriver();

            driver.get("https://www.google.com");

            System.out.println("The title of page: " + driver.getTitle());

            System.out.println("The current URL: " + driver.getCurrentUrl());

            List<WebElement> links =
                    driver.findElements(By.tagName("a"));

            System.out.println("Total links: " + links.size());

            for (int i = 0; i < links.size(); i++) {

                System.out.println(links.get(i).getText());

            }

            driver.quit();
        }

}
