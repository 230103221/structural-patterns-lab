public class XmlStockTicker {
    // Имитация получения XML-пакета от устаревшего биржевого фида
    // Обрати внимание: во второй записи отсутствует необязательный узел <exchange> и атрибут currency
    public String fetchLatestXmlFeed() {
        return """
               <marketFeed timestamp="2026-12-04T12:30:00Z">
                   <quote symbol="AAPL" currency="USD">
                       <price>228.50</price>
                       <volume>15400</volume>
                       <exchange>NASDAQ</exchange>
                   </quote>
                   <quote symbol="KASE_KZ">
                       <price>5120.00</price>
                       <volume>320</volume>
                   </quote>
               </marketFeed>
               """;
    }
}