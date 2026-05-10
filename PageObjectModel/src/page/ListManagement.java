package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ListManagement {
	@FindBy(xpath="//span[@class='components-TruncatedText-oneLine--k4DPsC7f']")
	private WebElement TimeTrack;
	
	@FindBy(xpath="//button[@class='components-Buttons-button--IKM9MApF components-Buttons-default--g7RfRZ_H components-ItemListPage-newOptionBtn--Jy1UjtMw components-Buttons-container--s28hMSMm']")
	private WebElement NewButton;
	
	public ListManagement(WebDriver driver1) {
		PageFactory.initElements(driver1, this);
			}
	public void List1() {
		NewButton.click();
	}

}
