package pojo;

import java.util.List;

public class Currencies {
    public String table;
    public String no;
    public String tradingDate;
    public String effectiveDate;
    public List<Rates> rates;

    public Currencies(String table, String no, String tradingDate, String effectiveDate, List<Rates> rates) {
        this.table = table;
        this.no = no;
        this.tradingDate = tradingDate;
        this.effectiveDate = effectiveDate;
        this.rates = rates;
    }
}
