package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.model.NewsItem

object NewsData {
    fun getAllNews(): List<NewsItem> {
        return listOf(

                NewsItem(
                    uuid = "d7c50299-e207-4b63-a443-e2ae4daad1a9",
                    title = "Nick Taylor's late-round eagle, birdie keep Canadian in contention at the Memorial",
                    snippet = "Scottie Scheffler felt he was hitting all the right shots and only had 13 straight pars to show for it Saturday on a tough day at the Memorial. As usual, he had...",
                    imageUrl = "https://i.cbc.ca/1.7549332.1748785525!/fileImage/httpImage/image.jpg_gen/derivatives/16x9_1180/taylor-nick-250531-1180.jpg?im=Resize%3D620",
                    category = "sports",
                    isFeatured = true,
                    source = "cbc.ca",
                    publishedDate = "31-05-2025",
                    imageTags = arrayListOf()
                ),
        NewsItem(
            uuid = "70f1f07b-c0f4-4b9b-ab46-803e8b3899f8",
            title = "Looking back on first Stanley Cup Final between Oilers, Panthers",
            snippet = "The 2025 Stanley Cup Final comes with a healthy dose of deja vu. The same two teams, the same goaltenders and the same future Hall-of-Fame superstars.\n\nBut the ...",
            imageUrl = "https://www.sportsnet.ca/wp-content/uploads/2025/05/Edmonton-Oilers-captain-Connor-McDavid-97-shakes-hands-with-Panthers-counterpart-Aleksander-Barkov-16.jpg",
            category = "sports",
            isFeatured = false,
            source = "sportsnet.ca",
            publishedDate = "31-05-2025",
            imageTags = arrayListOf()
        ),
        NewsItem(
            uuid = "b70a283e-17a9-4206-9181-1070c561dd70",
            title = "Man United sign Matheus Cunha from Wolves in £62.5m deal",
            snippet = "The ESPN FC crew discuss whether or not Matheus Cunha would be a positive signing for Manchester United. (2:18)\n\nWould Matheus Cunha be a smart signing for Man ...",
            imageUrl = "https://a1.espncdn.com/combiner/i?img=%2Fphoto%2F2025%2F0120%2Fr1441153_1296x729_16%2D9.jpg",
            category = "sports",
            isFeatured = false,
            source = "espn.com",
            publishedDate = "31-05-2025",
            imageTags = arrayListOf()
        ),
        NewsItem(
            uuid = "0768d2c4-8730-4927-b1e6-cae8f279376f",
            title = "US women’s-only spa barred from excluding transwomen with penises",
            snippet = "Such an approach would violate Washington state’s anti-discrimination law, a court has ruled\n\nA federal appeals court has obliged a Korean spa in Lynnwood, Wa...",
            imageUrl = "https://mf.b37mrtl.ru/files/2025.06/article/683c5d142030272da32f18d8.jpg",
            category = "politics",
            isFeatured = false,
            source = "rt.com",
            publishedDate = "31-05-2025",
            imageTags = arrayListOf()
        ),
        NewsItem(
            uuid = "b8c5b96d-26eb-482f-a0e0-c0ad04bf68bc",
            title = "Nature: Fur seals in New Zealand",
            snippet = "Nature: Fur seals in New Zealand We leave you this Sunday with fur seals hanging out near Cape Foulwind in New Zealand. Videographer: Russell Nickerson.",
            imageUrl = "https://assets1.cbsnewsstatic.com/hub/i/r/2025/06/01/9dec9a5c-e957-4471-b6c7-44efdcdb5e1c/thumbnail/1200x630/86c6abadbebe3bdfcdc5bb190809831c/0601-sunmo-nature.jpg?v=15603985a4508c8e7bc83d8e4e73c5d0",
            category = "general",
            isFeatured = true,
            source = "cbsnews.com",
            publishedDate = "31-05-2025",
            imageTags = arrayListOf()
        ),
        NewsItem(
            uuid = "809e7505-6291-4178-a807-4c33b4baa4d7",
            title = "Tyrese Haliburton dunks on Ben Stiller after Pacers clinch NBA Finals berth with win over Knicks",
            snippet = "NEW You can now listen to Fox News articles!\n\nTyrese Haliburton got the last laugh on Saturday night as he fired back at New York Knicks fan Ben Stiller on soci...",
            imageUrl = "https://static.foxnews.com/foxnews.com/content/uploads/2025/06/haliburton-stiller.jpg",
            category = "sports",
            isFeatured = false,
            source = "foxnews.com",
            publishedDate = "31-05-2025",
            imageTags = arrayListOf()
        ),
                NewsItem(
                    uuid = "ba329a0a-da76-48c7-8399-96a1895aaab9",
                    title = "Del Toro brings Frankenstein to Life in new Netflix teaser",
                    snippet = "Here we finally have the first teaser for Guillermo del Toro's long-awaited Frankenstein — and it's nothing short of a gothic feast for the eyes. Oscar Isaac ...",
                    imageUrl = "https://www.gamereactor.eu/media/74/_4567443b.png",
                    category = "tech",
                    isFeatured = false,
                    source = "gamereactor.eu",
                    publishedDate = "01-06-2025",
                    imageTags = arrayListOf()
                ),
        NewsItem(
            uuid = "3f68ff4e-999b-4a4c-8037-78b11788402f",
            title = "How far will AI go to defend its own survival?",
            snippet = "Some of the most powerful artificial intelligence models today have exhibited behaviors that mimic a will to survive.\n\nRecent tests by independent researchers, ...",
            imageUrl = "https://media-cldnry.s-nbcnews.com/image/upload/t_nbcnews-fp-1200-630,f_auto,q_auto:best/rockcms/2025-05/250530-AI-defying-orders-ms-f4a479.png",
            category = "tech",
            isFeatured = false,
            source = "nbcnews.com",
            publishedDate = "01-06-2025",
            imageTags = arrayListOf()
        ),
        NewsItem(
            uuid = "c40f49ac-8bb8-4931-834d-d3142db5aa73",
            title = "The Happy Gilmore 2 trailer takes us back to the golf course",
            snippet = "HQ\n\nHappy is back on the golf course, ready to raise money for his daughter Vienna's ballet school in what looks to be a classic underdog story with a twist of ...",
            imageUrl = "https://www.gamereactor.eu/media/34/_4503483b.png",
            category = "tech",
            isFeatured = false,
            source = "gamereactor.eu",
            publishedDate = "01-06-2025",
            imageTags = arrayListOf()
        ),
        NewsItem(
            uuid = "64fbc982-af60-4470-9a9d-27d5ae1b6e4e",
            title = "Stuffed Sicilian Eggplant Rolls",
            snippet = "When I have guests at my home, I often like to assemble an antipasti platter or even a table if it is a large group. This starter allows folks to try what they ...",
            imageUrl = "https://italianfoodforever.com/wp-content/uploads/2017/10/eggplantrolls7.jpg",
            category = "food",
            isFeatured = false,
            source = "italianfoodforever.com",
            publishedDate = "28-05-2025",
            imageTags = arrayListOf()
        )
        )


    }
}