import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class SAMPLE {

        private WebDriver driver;
        private WebDriverWait wait;

        @BeforeTest
        public void setUp() {
            System.setProperty("webdriver.gecko.driver", "resources/geckodriver.exe");
            driver = new FirefoxDriver();
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.manage().window().maximize();
            driver.get("https://www.konga.com/");
            System.out.println("✅ Opens Konga homepage");
        }

        @Test(priority = 1)
        public void loginPage() throws InterruptedException {
            driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/nav/div[3]/div[1]/div/div[4]/a")).click();
            driver.findElement(By.id("username")).sendKeys("emstechng@gmail.com");
            driver.findElement(By.id("password")).sendKeys("Ems@2020");
            driver.findElement(By.xpath("/html/body/div[1]/div/section/div[4]/section/section/div/aside/div[2]/div/form/div[3]/button")).click();
            Thread.sleep(8000);
            System.out.println("✅ Successfully logged in");
        }

        @Test(priority = 2)
        public void clickComputersCategory() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"nav-bar-fix\"]/div[2]/div/a[2]")).click();
            Thread.sleep(4000);
            driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/div/section/div[2]/div[2]/ul/li[6]/a/label/span")).click();
            Thread.sleep(4000);
            System.out.println("✅ Clicked Computers and Accessories");
        }

        @Test(priority = 3)
        public void clickLaptops() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"mainContent\"]/section/section/section/section/div/section/div[2]/div[2]/ul/li[3]/a/label/span")).click();
            Thread.sleep(4000);
            System.out.println("✅ Clicked Laptops");
        }

        @Test(priority = 4)
        public void addItemToCart() throws InterruptedException {
            driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/section/section/ul/li[5]/article/div[2]/form/div[2]/button")).click();
            Thread.sleep(4000);
            System.out.println("✅ Added item to cart");
        }

        @Test(priority = 5)
        public void proceedToCheckout() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"nav-bar-fix\"]/div[1]/div/a[3]")).click();
            Thread.sleep(4000);
            driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/section/div/aside/div[3]/div/div[2]/button")).click();
            Thread.sleep(4000);
            System.out.println("✅ Proceeded to checkout");
        }

        @Test(priority = 6)
        public void enterInvalidCardDetails() throws InterruptedException {
            driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/main/div/div[3]/div[1]/section[2]/div/div[2]/div[3]/div[2]/div")).click();
            Thread.sleep(4000);

            // switch to iframe for card input
            driver.switchTo().frame("kpg-frame-component");
            driver.findElement(By.xpath("/html/body/section/section/section/div[2]/div[3]/div[1]/div[2]/div/div[2]/button")).click();
            Thread.sleep(3000);

            // enter invalid card details
            driver.findElement(By.id("card-number")).sendKeys("1234567891012");
            driver.findElement(By.id("expiry")).sendKeys("07/27");
            driver.findElement(By.id("cvv")).sendKeys("525");
            driver.findElement(By.id("card-pin")).sendKeys("1234");
            Thread.sleep(3000);

            driver.findElement(By.xpath("//*[@id=\"validateCardForm\"]")).click();
            System.out.println("❌ Invalid card details submitted");
        }

        @AfterTest
        public void tearDown() {
            if (driver != null) {
                driver.quit();
                System.out.println("✅ Browser closed");
            }
        }

}
