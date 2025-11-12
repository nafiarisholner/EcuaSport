package com.apps.ecuasport.btngdm.model

data class League(
    val id: String,
    val name: String,
    val sportType: SportType,
    val teams: List<Team>
)

object Leagues {
    val footballLeagues = listOf(
        League(
            "premier_league",
            "Premier League",
            SportType.FOOTBALL,
            listOf(
                Team("1", "Manchester City"),
                Team("2", "Liverpool"),
                Team("3", "Chelsea"),
                Team("4", "Arsenal"),
                Team("5", "Manchester United"),
                Team("6", "Tottenham")
            )
        ),
        League(
            "la_liga",
            "La Liga",
            SportType.FOOTBALL,
            listOf(
                Team("7", "Real Madrid"),
                Team("8", "Barcelona"),
                Team("9", "Atletico Madrid"),
                Team("10", "Sevilla"),
                Team("11", "Valencia"),
                Team("12", "Villarreal")
            )
        ),
        League(
            "serie_a",
            "Serie A",
            SportType.FOOTBALL,
            listOf(
                Team("13", "Juventus"),
                Team("14", "Inter"),
                Team("15", "Milan"),
                Team("16", "Napoli"),
                Team("17", "Roma"),
                Team("18", "Lazio")
            )
        ),
        League(
            "bundesliga",
            "Bundesliga",
            SportType.FOOTBALL,
            listOf(
                Team("37", "Bayern Munich"),
                Team("38", "Borussia Dortmund"),
                Team("39", "RB Leipzig"),
                Team("40", "Bayer Leverkusen"),
                Team("41", "Eintracht Frankfurt"),
                Team("42", "Borussia Monchengladbach")
            )
        ),
        League(
            "ligue_1",
            "Ligue 1",
            SportType.FOOTBALL,
            listOf(
                Team("43", "Paris Saint-Germain"),
                Team("44", "Monaco"),
                Team("45", "Lyon"),
                Team("46", "Marseille"),
                Team("47", "Lille"),
                Team("48", "Nice")
            )
        ),
        League(
            "eredivisie",
            "Eredivisie",
            SportType.FOOTBALL,
            listOf(
                Team("49", "Ajax"),
                Team("50", "PSV Eindhoven"),
                Team("51", "Feyenoord"),
                Team("52", "AZ Alkmaar"),
                Team("53", "Twente"),
                Team("54", "Utrecht")
            )
        ),
        League(
            "primeira_liga",
            "Primeira Liga",
            SportType.FOOTBALL,
            listOf(
                Team("55", "Benfica"),
                Team("56", "Porto"),
                Team("57", "Sporting CP"),
                Team("58", "Braga"),
                Team("59", "Vitoria Guimaraes"),
                Team("60", "Boavista")
            )
        )
    )

    val basketballLeagues = listOf(
        League(
            "nba",
            "NBA",
            SportType.BASKETBALL,
            listOf(
                Team("19", "Los Angeles Lakers"),
                Team("20", "Golden State Warriors"),
                Team("21", "Brooklyn Nets"),
                Team("22", "Boston Celtics"),
                Team("23", "Milwaukee Bucks"),
                Team("24", "Phoenix Suns")
            )
        ),
        League(
            "euroleague",
            "Euroleague",
            SportType.BASKETBALL,
            listOf(
                Team("25", "Real Madrid"),
                Team("26", "Barcelona"),
                Team("27", "Monaco"),
                Team("28", "Panathinaikos"),
                Team("29", "Fenerbahce"),
                Team("30", "Olympiacos")
            )
        ),
        League(
            "vtb",
            "VTB United League",
            SportType.BASKETBALL,
            listOf(
                Team("31", "CSKA"),
                Team("32", "Zenit"),
                Team("33", "UNICS"),
                Team("34", "Lokomotiv Kuban"),
                Team("35", "Khimki"),
                Team("36", "Nizhny Novgorod")
            )
        ),
        League(
            "eurocup",
            "EuroCup",
            SportType.BASKETBALL,
            listOf(
                Team("61", "Valencia"),
                Team("62", "Gran Canaria"),
                Team("63", "Partizan"),
                Team("64", "Virtus Bologna"),
                Team("65", "Paris"),
                Team("66", "Turk Telekom")
            )
        ),
        League(
            "acb",
            "ACB",
            SportType.BASKETBALL,
            listOf(
                Team("67", "Real Madrid"),
                Team("68", "Barcelona"),
                Team("69", "Baskonia"),
                Team("70", "Valencia"),
                Team("71", "Unicaja"),
                Team("72", "Gran Canaria")
            )
        ),
        League(
            "serie_a_basket",
            "Lega Basket Serie A",
            SportType.BASKETBALL,
            listOf(
                Team("73", "Olimpia Milano"),
                Team("74", "Virtus Bologna"),
                Team("75", "Venezia"),
                Team("76", "Trento"),
                Team("77", "Brindisi"),
                Team("78", "Trieste")
            )
        )
    )
}

