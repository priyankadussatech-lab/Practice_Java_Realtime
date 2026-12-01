import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class Multiplecheckboxes {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes =
                driver.findElements(By.xpath("//input[@type='checkbox']"));

        System.out.println("Total checkboxes: " + checkboxes.size());

        for (int i = 0; i < checkboxes.size(); i++) {

            if (!checkboxes.get(i).isSelected()) {

                checkboxes.get(i).click();
            }

            System.out.println(
                    "Checkbox " + (i + 1) + " selected: "
                            + checkboxes.get(i).isSelected());
        }

        driver.quit();
    }

}
