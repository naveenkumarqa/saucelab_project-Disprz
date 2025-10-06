package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(className="product_label")
	WebElement productTitle;
	
	@FindBy(className="inventory_item_price")
	List<WebElement> productPrice;
	
	@FindBy(xpath="//button[contains(text(),'ADD TO CART')]")
	List<WebElement> addToCartBtn;
	
	@FindBy(css=".shopping_cart_badge")
	WebElement cartBadge;
	
	public ProductsPage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean isProductPage() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(productTitle));
		
		return productTitle.isDisplayed();
	}
	
	public void addLowestPricedProd() {
		double minPrice = Double.MAX_VALUE;
		int minIndex = 0;
		
		for (int i=0; i<productPrice.size(); i++) {
			double price = Double.parseDouble(productPrice.get(i).getText().replace("$", ""));
			if (price < minPrice) {
				minPrice = price;
				minIndex =i;
			}
		}
		addToCartBtn.get(minIndex).click();
	}
	
	
	public void addHighestPriceProd() {
		double maxPrice = Double.MIN_VALUE;
		int maxIndex = 0;
		
		for (int i=0; i<productPrice.size(); i++) {
			double price = Double.parseDouble(productPrice.get(i).getText().replace("$", ""));
			if (price > maxPrice) {
				maxPrice = price;
				maxIndex =i;
			}
		}
		addToCartBtn.get(maxIndex).click();
	}
	
	public String getCartCount() {
		return cartBadge.getText();
	}
 }
