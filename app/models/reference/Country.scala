/*
 * Copyright 2024 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package models.reference

import cats.Order
import play.api.libs.json.{Format, Json, Reads, __}

case class Country(code: String)

object Country {

  val reads: Reads[Country] =
    (__ \ "key").read[String].map(Country(_))

  implicit val format: Format[Country] = Json.format[Country]

  implicit val order: Order[Country] = (x: Country, y: Country) => (x, y).compareBy(_.code)

  def queryParameters(code: String): Seq[(String, String)] =
    Seq("keys" -> code)

}
