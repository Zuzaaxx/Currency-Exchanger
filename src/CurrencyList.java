import java.util.ArrayList;
import java.util.List;

public class CurrencyList implements ICollection{
    private List<Currency> Currencies;

    public CurrencyList() {
        Currencies = new ArrayList<>();
    }

    @Override
    public Currency get(int index) {
        return Currencies.get(index);
    }

    @Override
    public void set(int index, Currency c) {
        Currencies.set(index, c);
    }

    @Override
    public void add(Currency c) {
        if(!Currencies.contains(c))
            Currencies.add(c);
    }

    @Override
    public void rem(int index) {
        Currencies.remove(index);
    }

    public List<Currency> getAll() {
        return Currencies;
    }

    public Currency findCurrency(String code) {
        for (Currency c : Currencies) {
            if(c.getCode().equalsIgnoreCase(code)) {
                return c;
            }
        }
        return null;
    }
}
