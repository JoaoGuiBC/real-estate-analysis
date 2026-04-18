package crawler.core

import crawler.domain.Property
import crawler.ports.{PropertyScraper, PropertyStorage}

class ExtractionPipeline(scraper: PropertyScraper, storage: PropertyStorage) {
  def execute(targetUrl: String, destinyPath: String): Unit = {
    println(s"Iniciando extração em: $targetUrl")

    scraper.extract(targetUrl) match
      case Right(properties) if properties.nonEmpty =>
        println(s"${properties.size} imóveis encontrados. Salvando...")

        storage.save(properties, destinyPath) match
          case Right(_) =>
            println("Extração e salvamento concluídos com sucesso!")
          case Left(error) => println(s"Erro ao salvar dados no disco: $error")

      case Right(_) =>
        println("A página foi lida, mas nenhum imóvel foi encontrado.")
      case Left(error) => println(s"Falha na comunicação com o site: $error")
  }
}
