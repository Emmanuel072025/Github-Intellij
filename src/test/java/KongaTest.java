import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class KongaTest {


    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "resources/geckodriver.exe");

        WebDriver driver = new FirefoxDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        driver.manage().window().maximize();

        //input konga url
        driver.get("https://www.konga.com/");
        System.out.println("opens konga homepage");


        //log in to konga successfully
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/nav/div[3]/div[1]/div/div[4]/a")).click();
        driver.findElement(By.id("username")).sendKeys("emstechng@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Ems@2020");
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[4]/section/section/div/aside/div[2]/div/form/div[3]/button")).click();
        try {
            Thread.sleep(15000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //click on the "computers and accessories"
        driver.findElement(By.xpath("//*[@id=\"nav-bar-fix\"]/div[2]/div/a[2]")).click();
        try {
            Thread.sleep(20000);  // 10 seconds = 10000 ms
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/div/section/div[2]/div[2]/ul/li[6]/a/label/span")).click();
        try {
            Thread.sleep(20000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("computers and accessories");

            //click on "laptops"
        driver.findElement(By.xpath("//*[@id=\"mainContent\"]/section/section/section/section/div/section/div[2]/div[2]/ul/li[3]/a/label/span")).click();
            try {
                Thread.sleep(50000);  // 10 seconds = 10000 ms
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("laptops");

        //click on apple macbook
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/div/section/div[2]/div[2]/ul/li[1]/a/ul/li[1]/a/label/span")).click();
        try {
            Thread.sleep(50000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("apple macbooks");

        //click add to cart
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/main/section/section/section/section/section/section/ul/li[5]/article/div[2]/form/div[2]/button")).click();
        try {
            Thread.sleep(50000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("add to cart");

        //click my cart
        driver.findElement(By.xpath("//*[@id=\"nav-bar-fix\"]/div[1]/div/a[3]")).click();
        try {
            Thread.sleep(60000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("my cart");

        // click check out
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[3]/section/section/div/aside/div[3]/div/div[2]/button")).click();
        try {
            Thread.sleep(60000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("checkout");

        // click add delivery address
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/main/div/div[3]/div[1]/section[2]/div/div[2]/div[1]/div[1]/span/input")).click();
        try {
            Thread.sleep(50000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("add delivery address");

        //select pay now
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/main/div/div[3]/div[1]/section[2]/div/div[2]/div[1]/div[1]/span/input")).click();
        try {
            Thread.sleep(50000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("pay now");

        //click continue to payment
        driver.findElement(By.xpath("/html/body/div[1]/div/section/div[2]/section/main/div/div[3]/div[1]/section[2]/div/div[2]/div[3]/div[2]/div")).click();
        try {
            Thread.sleep(60000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("continue to payment");

        //switch to iframe
        driver.switchTo().frame("kpg-frame-component");
        try {
            Thread.sleep(50000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //click card
        driver.findElement(By.xpath("/html/body/section/section/section/div[2]/div[3]/div[1]/div[2]/div/div[2]/button")).click();
        try {
            Thread.sleep(50000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("card payment");

        // input card details
        driver.findElement(By.id("card-number")).sendKeys("1234567891012");
        driver.findElement(By.id("expiry")).sendKeys("07/27");
        driver.findElement(By.id("cvv")).sendKeys("525");
        driver.findElement(By.id("card-pin")).sendKeys("1234");
        try {
            Thread.sleep(50000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("card number, expiry date, cvv and card pin");

        //click pay now button
        driver.findElement(By.xpath("//*[@id=\"validateCardForm\"]")).click();
        try {
            Thread.sleep(50000);  // 10 seconds = 10000 ms
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("pay now");

        //print out error messages
        System.out.println("Invalid card number");
        System.out.println("Invalid expiry date");
        System.out.println("Invalid cvv");

        driver.quit();
    }
}

