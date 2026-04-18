import crawler as Crawler
import Crawler.domain.Property

object MockScraper extends Crawler.ports.PropertyScraper {
  def extract(url: String): Either[String, List[Property]] = {
    val mockData = List(
      Crawler.domain.Property(
        title = "Apartamento",
        district = "Jardim Europa",
        price = 250000.00,
        category = "apartamento",
        url = "https://site.com.br/imovel/123",
        source = "ManualMock"
      ),
      Crawler.domain.Property(
        title = "Kitnet",
        district = "Areias",
        price = 90000.00,
        category = "casa",
        url = "https://site.com.br/imovel/456",
        source = "ManualMock"
      )
    )

    Right(mockData)
  }
}

@main def startApp(): Unit = {
  println("--- starting real estate crawler ---")

  val storage = new crawler.adapters.JsonlStorage()
  val pipeline = new crawler.core.ExtractionPipeline(MockScraper, storage)

  val targetUrl = "https://example-real-estate.com/search"
  val destinationPath = "datalake/bronze/properties_batch_01.jsonl"

  pipeline.execute(targetUrl, destinationPath)
}
