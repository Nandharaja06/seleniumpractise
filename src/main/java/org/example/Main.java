package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.automationexercise.com/");
        driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]")).sendKeys("nandha");
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")).sendKeys("nandhaidhaya4@gmail.com");
        Thread.sleep(6000);
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button")).click();
        driver.findElement(By.xpath("//*[@id=\"uniform-id_gender1\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Nandha@2006");
        driver.findElement(By.xpath("//*[@id=\"first_name\"]")).sendKeys("Nandha");
        driver.findElement(By.xpath("//*[@id=\"last_name\"]")).sendKeys("Raja");
        driver.findElement(By.xpath("//*[@id=\"address1\"]")).sendKeys("New bus stand");
        driver.findElement(By.xpath("//*[@id=\"address2\"]")).sendKeys("karur");
        driver.findElement(By.xpath("//*[@id=\"state\"]")).sendKeys("Tamil nadu");
        driver.findElement(By.xpath("//*[@id=\"city\"]")).sendKeys("karur");
        driver.findElement(By.xpath("//*[@id=\"zipcode\"]")).sendKeys("639003");
        driver.findElement(By.xpath("//*[@id=\"mobile_number\"]")).sendKeys("98847809699");
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div[1]/form/button")).click();

        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"search_product\"]")).sendKeys("Soft Stretch Jeans");
        driver.findElement(By.xpath("//*[@id=\"submit_search\"]")).click();
        driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[2]/ul/li/a")).click();
        driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/button")).click();
        driver.findElement(By.xpath("//*[@id=\"cartModal\"]/div/div/div[3]/button")).click();
        driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("Nandha");
        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("nandharaja666@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"review\"]")).sendKeys("good fabric and good in quality");
        driver.findElement(By.xpath("//*[@id=\"button-review\"]")).click();
        Thread.sleep(3000);
        driver.quit();

    }
}

