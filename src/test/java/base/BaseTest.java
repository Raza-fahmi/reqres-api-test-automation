package base;

import utils.ConfigReader;
import utils.ExtentReportManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected static RequestSpecification requestSpec;
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite
    public void setUp() {
        extent = ExtentReportManager.getInstance();

        String baseUrl = ConfigReader.getBaseUrl();
        String apiKey = ConfigReader.getApiKey();

        RestAssured.baseURI = baseUrl;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        // Build Request Specification dengan API Key
        RequestSpecBuilder specBuilder = new RequestSpecBuilder()
                .setContentType("application/json")
                .setAccept("application/json")
                .setRelaxedHTTPSValidation();

        // Tambahkan API Key ke header
        if (apiKey != null && !apiKey.isEmpty() && !apiKey.equals("YOUR_API_KEY_HERE")) {
            specBuilder.addHeader("x-api-key", apiKey);
            System.out.println("✅ API Key loaded successfully");
            System.out.println("🔑 API Key: " + apiKey.substring(0, 8) + "********");
        } else {
            System.out.println("❌ ERROR: API Key tidak valid!");
            System.out.println("❌ Pastikan Anda sudah mengisi api.key di config.properties");
        }

        requestSpec = specBuilder.build();

        System.out.println("========================================");
        System.out.println("🚀 API Automation Test Started");
        System.out.println("📍 Base URL: " + baseUrl);
        System.out.println("========================================");
    }

    @AfterSuite
    public void tearDown() {
        if (extent != null) {
            extent.flush();
            System.out.println("========================================");
            System.out.println("📊 Extent Report generated at: " + ExtentReportManager.getReportPath());
            System.out.println("========================================");
        }
    }

    public String getBaseUrl() {
        return ConfigReader.getBaseUrl();
    }
}