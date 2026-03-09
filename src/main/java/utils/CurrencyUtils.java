package utils;

import io.restassured.response.Response;
import pojo.Currencies;
import pojo.Rates;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class CurrencyUtils {

    public static double getCurrencyRate(Response response, String currency){
        Currencies[] currencies = response.getBody().as(Currencies[].class);
        List<Rates> ratesList = Arrays.stream(currencies).flatMap(rates -> rates.rates.stream().filter(r -> r.code.contains(currency))).toList();
        return Double.valueOf(ratesList.get(0).ask);
    }

    public static LocalDate getExchangeRateDate(Response response){
        Currencies[] currencies = response.getBody().as(Currencies[].class);
        return LocalDate.parse(currencies[0].effectiveDate);
    }
}


