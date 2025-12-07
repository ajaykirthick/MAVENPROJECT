package com.base;
import java.io.File;

import java.util.ArrayList;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;


public abstract class Base_Class {

    public static WebDriver driver;
    

    protected static WebDriver launchBrowser(String browserName) {
        try {
            if (browserName.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (browserName.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (browserName.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            }
        } catch (Exception e) {
            Assert.fail("ERROR : OCCUR DURING BROWSER LAUNCH");
        }

        driver.manage().window().maximize();
        return driver;
    }

    protected static void launchUrl(String url) {
        try {
            driver.get(url);
        } catch (Exception e) {
            throw new RuntimeException("ERROR : OCCURRED DURING URL LAUNCH");
        }
    }

    // =============================
    // GET CURRENT URL
    // =============================
    protected static String getCurrentUrl() {
        try {
            return driver.getCurrentUrl();
        } catch (Exception e) {
            throw new RuntimeException("ERROR : OCCURRED WHILE GETTING CURRENT URL");
        }
    }

    // =============================
    // CLOSE & QUIT
    // =============================
    protected static void closeBrowser() {
        try {
            driver.close();
        } catch (Exception e) {
            throw new RuntimeException("ERROR : OCCURRED DURING CLOSE");
        }
    }

    protected static void quitBrowser() {
        try {
            driver.quit();
        } catch (Exception e) {
            throw new RuntimeException("ERROR : OCCURRED DURING QUIT");
        }
    }
    

  

    protected static void Close() {
        try {
            driver.close();
        } catch (Exception e) {
            Assert.fail("ERROR : OCCUR DURING BROWSER CLOSE");
        }
    }

    protected static void Quit() {
        try {
            driver.quit();
        } catch (Exception e) {
            Assert.fail("ERROR : OCCUR DURING QUITING BROWSER");
        }
    }

    protected static void Navigation(String url) {
        try {

            if (url.equalsIgnoreCase("back")) {
                driver.navigate().back();

            } else if (url.equalsIgnoreCase("forward")) {
                driver.navigate().forward();

            } else if (url.equalsIgnoreCase("refresh")) {
                driver.navigate().refresh();
            }
        } catch (Exception e) {
            Assert.fail("ERROR: OCCUR WHILE NAVIGATING");
        }
    }
        	protected  static void windowhandling(int num) {
        		try {
        			List<String> windowList = new ArrayList<>(driver.getWindowHandles());
        			driver.switchTo().window(windowList.get(num));
        		}catch(Exception e) {
        			Assert.fail("ERROR:OCCUR WHILE HANDLING WINDOW");
        		}
        	}
        	protected static void Action(WebElement element, String value) {
        	    try {
        	        Actions a = new Actions(driver);

        	        if (value == null || value.isEmpty()) {     
        	            a.click(element).perform();

        	        } else if (value.equals("move")) {          
        	            a.moveToElement(element).perform();

        	        } else {                                    
        	            a.sendKeys(element, value).perform();
        	        }
        	    } catch (Exception e) {
        	        Assert.fail("ERROR:OCCUR WHILE PERFORMING");
        	    }
        	}
        	protected static void Alertaccept() {
        		try {
        			driver.switchTo().alert().accept();
        		}catch(Exception e) {
        			Assert.fail("ERROR:OCCUR WHILE ACCEPT ALERT");
        			}
        	}
        	
			protected static void Alertdismiss() {
				try {
				driver.switchTo().alert().dismiss();
			}catch(Exception e) {
				Assert.fail("ERROR:OCCUR WHILE DISMISS ALERT");
			}
			}
			protected static void AlertSendkeys(String value) {
			    try {
			        driver.switchTo().alert().sendKeys(value);
			    } catch (Exception e) {
			        Assert.fail("ERROR: OCCUR WHILE SEND VALUE ALERT");
			    }
			}

			protected static void FrameId(String id) {
				try {
					driver.switchTo().frame(id);
				} catch (Exception e) {
					Assert.fail("ERROR: OCCUR WHILE SWITCHING FRAME BY ID/NAME");
				}
			}
			protected static void FrameIndex(String value) {
				try {
					int index = Integer.parseInt(value);
					driver.switchTo().frame(index);
				} catch (Exception e) {
					Assert.fail("ERROR: OCCUR WHILE SWITCHING FRAME BY INDEX");
				}
			}
			protected void TakeScreenshot(String filePath) {
				try {
					TakesScreenshot ts = (TakesScreenshot) driver;
					File src = ts.getScreenshotAs(OutputType.FILE);
					File destination = new File("C:\\Users\\ZORO\\eclipse-workspace\\MAVENPROJECT\\Screenshot\\image.png");
					FileHandler.copy(src, destination);
				} catch (Exception e) {
					Assert.fail("ERROR: OCCUR WHILE TAKING SCREENSHOT");
    }
}
}
