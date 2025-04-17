package etf.ri.rma.newsfeedapp.data
import etf.ri.rma.newsfeedapp.model.NewsItem

object NewsData {
    fun getAllNews(): List<NewsItem> {
        return listOf(
            NewsItem("1", "Nova politička odluka", "Vlada donijela novu mjeru ", null, "Politika", false, "Avaz", "2025-04-01"),
            NewsItem("2", "Fudbalska utakmica", "Rezultat derbija je iznenadio...", null, "Sport", false, "Klix", "2025-04-02"),
            NewsItem("3", "Nova tehnologija otkrivena", "Tim naučnika otkrio...", null, "Nauka/tehnologija", true, "N1", "2025-04-03"),
            NewsItem("4", "Skupštinsko zasjedanje", "Rasprava o budžetu...", null, "Politika", true, "Hayat", "2025-04-04"),
            NewsItem("5", "Pobjeda reprezentacije", "Reprezentacija slavila u gostima...", null, "Sport", true, "Sportsport", "2025-04-05"),
            NewsItem("6", "Novi pametni telefon", "Predstavljen najnoviji model...", null, "Nauka/tehnologija", false, "Bug", "2025-04-06"),
            NewsItem("7", "Izbori 2025", "Pripreme za izbore u toku...", null, "Politika", false, "Avaz", "2025-04-07"),
            NewsItem("8", "Košarkaški turnir", "Završena liga mladih...", null, "Sport", false, "Dnevni avaz", "2025-04-08"),
            NewsItem("9", "Ekološke inovacije", "Nova rješenja za zaštitu okoliša...", null, "Nauka/tehnologija", true, "Start", "2025-04-09"),
            NewsItem("10", "Politička reforma", "Nova pravila u proceduri...", null, "Politika", true, "N1", "2025-04-10"),
            NewsItem("11", "Teniski meč", "Veliko finale u Parizu...", null, "Sport", true, "Sport klub", "2025-04-11"),
            NewsItem("12", "Roboti u svakodnevnici", "Sve više kućnih robota...", null, "Nauka/tehnologija", false, "Pc chip", "2025-04-12"),
            NewsItem("13", "Političke afere", "Istraga u toku...", null, "Politika", false, "Oslobođenje", "2025-04-13"),
            NewsItem("14", "Atletsko prvenstvo", "Zlato za našeg trkača...", null, "Sport", false, "Al jazeera", "2025-04-14"),
            NewsItem("15", "Svemirska misija", "Lansiranje nove sonde...", null, "Nauka/tehnologija", true, "Nasa", "2025-04-15"),
            NewsItem("16", "Budžetski prijedlog", "Premijer predstavio nacrt...", null, "Politika", false, "Federalna.ba", "2025-04-16"),
            NewsItem("17", "Novi fudbalski transferi", "Veliki prelazak u PL...", null, "Sport", true, "Transfermarkt", "2025-04-17"),
            NewsItem("18", "Digitalna valuta", "Uvođenje e-novca u BiH...", null, "Nauka/tehnologija", false, "Bloomberg adria", "2025-04-18"),
            NewsItem("19", "Politička kampanja", "Počela borba za mandate...", null, "Politika", true, "Nezavisne", "2025-04-19"),
            NewsItem("20", "Zimske olimpijske igre", "Bosna i Hercegovina šalje 12 sportista...", null, "Sport", false, "Bhrt", "2025-04-20")
        )
    }
}