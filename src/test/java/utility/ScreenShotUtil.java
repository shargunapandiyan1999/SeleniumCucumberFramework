package utility;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import base.BaseClass;

public class ScreenShotUtil extends BaseClass {

	public static void caputre(String testName) throws IOException {

		// time -> path -> ts type casting -> src -> destination -> copy

		String time = LocalDateTime.now().toString().replace(":", "-");

		String path = "screenshot/" + testName + "_" + time + ".png";

		TakesScreenshot ts = (TakesScreenshot) getDriver();
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File des = new File(path);
		
		FileUtils.copyFile(src, des);
		
		System.out.println("Screenshot saved : " + path);

	}

}
