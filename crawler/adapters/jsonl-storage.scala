package crawler.adapters

import upickle.default.write
import java.nio.file.{Files, Paths, StandardOpenOption}
import scala.util.{Try, Success, Failure}

import crawler.domain.Property
import crawler.ports.PropertyStorage

class JsonlStorage extends PropertyStorage {
  override def save(
      properties: List[Property],
      path: String
  ): Either[String, Unit] = {
    Try {
      val filePath = Paths.get(path)

      if (filePath.getParent() != null) {
        Files.createDirectories(filePath.getParent)
      }

      val jsonLines = properties.map(property => write(property) + "\n")

      val writer = Files.newBufferedWriter(
        filePath,
        StandardOpenOption.CREATE,
        StandardOpenOption.APPEND
      )

      try { jsonLines.foreach(writer.write) }
      finally { writer.close() }
    } match {
      case Failure(exception) =>
        Left(s"Failed to write to $path: ${exception.getMessage}")
      case Success(_) => Right(())
    }
  }
}
