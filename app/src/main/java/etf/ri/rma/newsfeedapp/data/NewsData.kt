package etf.ri.rma.newsfeedapp.data
import etf.ri.rma.newsfeedapp.model.NewsItem

object NewsData {
    fun getAllNews(): List<NewsItem> {
        return listOf(
            NewsItem("1", "Nova politička odluka", "Vlada donijela novu mjeru ", null, "Politika", false, "Avaz", "01-04-2025"),
            NewsItem("2", "Fudbalska utakmica", "Rezultat derbija je iznenadio...", null, "Sport", false, "Klix", "02-04-2025"),
            NewsItem("3", "Nova tehnologija otkrivena", "Tim naučnika otkrio...", null, "Nauka/tehnologija", true, "N1", "03-04-2025"),
            NewsItem("4", "Skupštinsko zasjedanje", "Rasprava o budžetu...", null, "Politika", true, "Hayat", "04-04-2025"),
            NewsItem("5", "Pobjeda reprezentacije", "Reprezentacija slavila u gostima...", null, "Sport", true, "Sportsport", "05-04-2025"),
            NewsItem("6", "Novi pametni telefon", "Predstavljen najnoviji model...", null, "Nauka/tehnologija", false, "Bug", "06-04-2025"),
            NewsItem("7", "Izbori 2025", "Pripreme za izbore u toku...", null, "Politika", false, "Avaz", "07-04-2025"),
            NewsItem("8", "Košarkaški turnir", "Završena liga mladih...", null, "Sport", false, "Dnevni avaz", "08-04-2025"),
            NewsItem("9", "Ekološke inovacije", "Nova rješenja za zaštitu okoliša...", null, "Nauka/tehnologija", true, "Start", "09-04-2025"),
            NewsItem("10", "Politička reforma", "Nova pravila u proceduri...", null, "Politika", true, "N1", "10-04-2025"),
            NewsItem("11", "Teniski meč", "Veliko finale u Parizu...", null, "Sport", true, "Sport klub", "11-04-2025"),
            NewsItem("12", "Roboti u svakodnevnici", "Sve više kućnih robota...", null, "Nauka/tehnologija", false, "Pc chip", "12-04-2025"),
            NewsItem("13", "Političke afere", "Istraga u toku...", null, "Politika", false, "Oslobođenje", "13-04-2025"),
            NewsItem("14", "Atletsko prvenstvo", "Zlato za našeg trkača...", null, "Sport", false, "Al jazeera", "14-04-2025"),
            NewsItem("15", "Svemirska misija", "Lansiranje nove sonde...", null, "Nauka/tehnologija", true, "Nasa", "15-04-2025"),
            NewsItem("16", "Budžetski prijedlog", "Premijer predstavio nacrt...", null, "Politika", false, "Federalna.ba", "16-04-2025"),
            NewsItem("17", "Novi fudbalski transferi", "Veliki prelazak u PL...", null, "Sport", true, "Transfermarkt", "17-04-2025"),
            NewsItem("18", "Digitalna valuta", "Uvođenje e-novca u BiH...", null, "Nauka/tehnologija", false, "Bloomberg adria", "18-04-2025"),
            NewsItem("19", "Politička kampanja", "Počela borba za mandate...", null, "Politika", true, "Nezavisne", "19-04-2025"),
            NewsItem("20", "Zimske olimpijske igre", "Bosna i Hercegovina šalje 12 sportista...", null, "Sport", false, "Bhrt", "20-04-2025")
        )
    }
}