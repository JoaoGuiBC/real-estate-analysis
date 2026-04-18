package crawler.domain

import upickle.default.ReadWriter

case class Property(
    title: String,
    price: Double,
    district: String,
    category: String,
    url: String,
    source: String
) derives ReadWriter
