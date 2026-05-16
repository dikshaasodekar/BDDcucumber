package LibraryFiles;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class UtilityClass {
    //This method is used to get test data from Propert file
    //need to provide key name as a input & return value as output
    //sAuther name:@Sanjay
    public static String getPFdata(String key) throws IOException {
        {
            FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\LibraryFiles\\PropertyFile.properties");

            //open poroperty file
            Properties ProObj = new Properties();
            ProObj.load(file);

            String value = ProObj.getProperty(key);
            return value;

        }
    }
}
