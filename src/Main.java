import org.w3c.dom.NodeList;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {

            String URL = "https://api.nbp.pl/api/exchangerates/tables/a/";
            DataConnectionProvider connection = new DataConnectionProvider();
            String Data = connection.getDataFromURL(URL);


            NodeListProvider nodeListProvider = new NodeListProvider();
            NodeList nodeList = nodeListProvider.makeNodeList(Data);

            CollectionProvider collectionProvider = new CollectionProvider();
            CurrencyList currencyList = collectionProvider.createCollection(nodeList);



            System.out.println("Currencies: ");
            for (Currency c : currencyList.getAll()) System.out.println(c);


            Scanner scanner = new Scanner(System.in);

            Currency fromCurrency = null;
            Currency toCurrency = null;

            System.out.println("Enter the currency Code:");
            System.out.println("You want to exchange from: ");
            while(fromCurrency == null){
                String fromCurrencyCode = scanner.nextLine().toUpperCase();
                fromCurrency = currencyList.findCurrency(fromCurrencyCode);

                if(fromCurrency == null){
                    System.out.println("Incorrect currency code. Try again");
                }
            }
            System.out.println("You want to exchange to: ");
            while(toCurrency == null){
                String toCurrencyCode = scanner.nextLine().toUpperCase();
                toCurrency = currencyList.findCurrency(toCurrencyCode);

                if(toCurrency == null){
                    System.out.println("Incorrect currency code. Try again");
                }
            }
            System.out.println("enter the amount you want to exchange: ");
            double amount = -1;
            while (amount<0) {
                amount = scanner.nextDouble();
                if(amount<0)
                    System.out.println("amount must be positive. try again");

            }




            Exchanger exchanger = new Exchanger();
            double exchangedCurrency = exchanger.exchange(fromCurrency, toCurrency,amount);

            System.out.println(amount + " " + fromCurrency.getCode() + " = " + exchangedCurrency + " " + toCurrency.getCode());

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}