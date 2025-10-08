package mongo.test

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime

class UserController {

    static scaffold = User

    def test() {
        Map m = [:]

        def instant = Instant.parse("2025-10-08T07:48:46.407254Z")
        def zone = ZoneId.systemDefault()
        m.instant = instant
        m.date = Date.from(instant)
        m.calendar = 'Caused by: java.lang.StackOverflowError' // GregorianCalendar.from(ZonedDateTime.ofInstant(instant, zone))
        m.localDate = LocalDate.ofInstant(instant, zone)
        m.localDateTime = LocalDateTime.ofInstant(instant, zone)
        m.offsetDateTime = instant.atOffset(zone.rules.getOffset(instant))
        m.zonedDateTime = 'Caused by IllegalAccessException' //instant.atZone(zone)

        respond m
    }
}
