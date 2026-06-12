
package ConstantsData;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConstantData {
	
	public static final String PROP_FILE_PATH="src/main/java/Global.properties"; 
    public static final String EXCEL_FILE_PATH="D:/logindetails.xlsx";
    public static final String FailedScreen_FILE_PATH="target/FailedScreenShot/"
    		+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))+
    		"_Test.png";
    
    public static final String Actual_Urlof_Login="https://katalon-demo-cura.herokuapp.com/profile.php#login";
    public static final String AppActual_Urlof_AppValidation="https://katalon-demo-cura.herokuapp.com/history.php#history";
    


















}











