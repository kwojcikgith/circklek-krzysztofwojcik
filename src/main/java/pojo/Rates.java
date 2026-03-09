package pojo;

public class Rates {
    public String currency;
    public String code;
    public String bid;
    public String ask;

    public Rates(String currency, String code, String bid, String ask) {
        this.currency = currency;
        this.code = code;
        this.bid = bid;
        this.ask = ask;
    }
}
