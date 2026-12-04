import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

public class XmlFeedAdapter {
    private final XmlStockTicker legacyTicker;
    private final JsonAnalyticsConsumer jsonConsumer;

    public XmlFeedAdapter(XmlStockTicker legacyTicker, JsonAnalyticsConsumer jsonConsumer) {
        this.legacyTicker = legacyTicker;
        this.jsonConsumer = jsonConsumer;
    }

    public void syncFeedToAnalytics() {
        String rawXml = legacyTicker.fetchLatestXmlFeed();
        String jsonPayload = convertXmlToJson(rawXml);
        jsonConsumer.consumeJsonEvent(jsonPayload);
    }

    private String convertXmlToJson(String xml) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new InputSource(new StringReader(xml)));
            doc.getDocumentElement().normalize();

            Element root = doc.getDocumentElement();
            String timestamp = root.hasAttribute("timestamp") ? root.getAttribute("timestamp") : "UNKNOWN";

            NodeList quoteNodes = doc.getElementsByTagName("quote");
            List<String> jsonItems = new ArrayList<>();

            for (int i = 0; i < quoteNodes.getLength(); i++) {
                Element quote = (Element) quoteNodes.item(i);

                String symbol = quote.getAttribute("symbol");
                // Необязательный атрибут currency -> значение по умолчанию "N/A"
                String currency = quote.hasAttribute("currency") ? quote.getAttribute("currency") : "N/A";

                double price = Double.parseDouble(getTagTextOrDefault(quote, "price", "0.0"));
                int volume = Integer.parseInt(getTagTextOrDefault(quote, "volume", "0"));
                // Необязательный узел <exchange> -> значение по умолчанию "OTC"
                String exchange = getTagTextOrDefault(quote, "exchange", "OTC");

                String itemJson = String.format(
                        "    {\"ticker\": \"%s\", \"price\": %.2f, \"currency\": \"%s\", \"volume\": %d, \"exchange\": \"%s\"}",
                        symbol, price, currency, volume, exchange
                );
                jsonItems.add(itemJson);
            }

            return "{\n" +
                   "  \"eventType\": \"MARKET_TICKER_BATCH\",\n" +
                   "  \"timestamp\": \"" + timestamp + "\",\n" +
                   "  \"quotes\": [\n" +
                   String.join(",\n", jsonItems) + "\n" +
                   "  ]\n" +
                   "}";
        } catch (Exception e) {
            throw new RuntimeException("Failed to adapt XML feed to JSON", e);
        }
    }

    private String getTagTextOrDefault(Element parent, String tagName, String defaultValue) {
        NodeList list = parent.getElementsByTagName(tagName);
        if (list.getLength() == 0 || list.item(0).getTextContent() == null) {
            return defaultValue;
        }
        String text = list.item(0).getTextContent().trim();
        return text.isEmpty() ? defaultValue : text;
    }
}