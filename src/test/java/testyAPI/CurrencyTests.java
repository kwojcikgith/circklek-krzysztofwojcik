package testyAPI;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;

import static utils.CurrencyUtils.getCurrencyRate;
import static utils.CurrencyUtils.getExchangeRateDate;

@Slf4j
public class CurrencyTests {

    private static final Logger log = LoggerFactory.getLogger(CurrencyTests.class);
    static {
        RestAssured.baseURI = "https://api.nbp.pl/api/exchangerates/tables";
    }

    @Test
    public void checkEuroIsLessThan5PLN(){
        log.info("Test checkEuroIsLessThan5PLN");
        SoftAssert softAssert = new SoftAssert();
        Response response = RestAssured.get("/C");

        String s = null;
        System.out.println(s.length());

        softAssert.assertEquals(response.getStatusCode(), 200);
        softAssert.assertTrue(getCurrencyRate(response, "EUR") < 5);
        softAssert.assertAll();
    }

    @Test
    public void checkIfExchangeRateIsCurrent(){
        log.info("Test checkIfExchangeRateIsCurrent");
        SoftAssert softAssert = new SoftAssert();
        Response response = RestAssured.get("/C");

        softAssert.assertEquals(response.getStatusCode(), 200);
        switch (LocalDate.now().getDayOfWeek()){
            case SATURDAY -> softAssert.assertTrue(getExchangeRateDate(response).equals(LocalDate.now().minusDays(1)));
            case SUNDAY -> softAssert.assertTrue(getExchangeRateDate(response).equals(LocalDate.now().minusDays(2)));
            case null, default -> softAssert.assertTrue(getExchangeRateDate(response).equals(LocalDate.now()));
        }

        softAssert.assertAll();
    }
}
