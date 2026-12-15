import java.io.FileInputStream;
import java.util.Properties;

public class ApiKeyDemo {
    public static void main(String[] args) {
        try {
            Properties prop = new Properties();
            FileInputStream fis = new FileInputStream("config.properties");
            prop.load(fis);

            String apiKey = prop.getProperty("api.key");
            System.out.println("API Key loaded successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}