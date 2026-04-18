package crawler.ports

import crawler.domain.Property

trait PropertyScraper {
  def extract(url: String): Either[String, List[Property]]
}

trait PropertyStorage {
  def save(properties: List[Property], path: String): Either[String, Unit]
}
