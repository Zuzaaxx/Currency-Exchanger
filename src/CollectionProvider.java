import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class CollectionProvider {
    public CurrencyList createCollection(NodeList nodeList){
        CurrencyList currencyList = new CurrencyList();

        for(int i=0; i<nodeList.getLength(); i++){
            Node node = nodeList.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE){
                Element element = (Element) node;


                String name = element.getElementsByTagName("Currency").item(0).getTextContent();
                String code = element.getElementsByTagName("Code").item(0).getTextContent();
                double rate = Double.parseDouble(element.getElementsByTagName("Mid").item(0).getTextContent());


                Currency currency = new Currency(name, code, rate);
                currencyList.add(currency);
            }
        }
        return currencyList;

    }
}
