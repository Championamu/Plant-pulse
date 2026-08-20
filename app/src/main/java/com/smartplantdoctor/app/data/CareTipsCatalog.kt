package com.smartplantdoctor.app.data

/**
 * A curated set of general plant-care best practices.
 */
data class CareTip(val title: String, val body: String)

object CareTipsCatalog {

    val tips: List<CareTip> = listOf(
        CareTip(
            "Water the soil, not the leaves",
            "Wet foliage encourages fungal diseases like blight and mildew. Water at the base of the plant, "
                + "preferably in the morning, so any splashes dry during the day."
        ),
        CareTip(
            "Give plants room to breathe",
            "Crowded plants trap humidity and spread disease. Space plants and prune dense growth so air can "
                + "circulate freely through the canopy."
        ),
        CareTip(
            "Feed the soil",
            "Healthy, fertile soil grows resilient plants. Add compost or well-rotted manure each season and "
                + "avoid over-fertilizing with nitrogen, which produces soft, disease-prone growth."
        ),
        CareTip(
            "Rotate your crops",
            "Many soil-borne diseases persist from year to year. Avoid planting the same crop family in the "
                + "same spot for at least two seasons."
        ),
        CareTip(
            "Keep tools clean",
            "Diseases and viruses spread easily on dirty pruners and stakes. Disinfect tools between plants, "
                + "especially when working with tomatoes and peppers."
        ),
        CareTip(
            "Scout regularly",
            "Check leaves — especially the undersides — once a week. Catching a problem early is the cheapest "
                + "and most effective treatment."
        ),
        CareTip(
            "Remove sick leaves promptly",
            "Prune and dispose of infected leaves and fallen debris (not in the compost pile) to stop diseases "
                + "from producing the next round of spores."
        ),
        CareTip(
            "Choose the right spot",
            "Match plants to their preferred light. Most vegetables and fruit need six or more hours of direct "
                + "sun; leafy herbs and many houseplants prefer bright, indirect light."
        ),
        CareTip(
            "Start with healthy stock",
            "Use certified disease-free seeds, tubers and transplants. Many of the worst problems — including "
                + "viruses and late blight — arrive already on the planting material."
        ),
        CareTip(
            "Use disease-resistant varieties",
            "Breeders have developed cultivars resistant to common diseases like early blight, powdery mildew "
                + "and rust. Choosing them is the easiest form of prevention."
        ),
        CareTip(
            "Mulch the soil surface",
            "A layer of organic mulch conserves moisture, suppresses weeds and stops soil (and its pathogens) "
                + "from splashing onto lower leaves."
        ),
        CareTip(
            "Quarantine new plants",
            "Keep newly purchased plants separate for a week or two and inspect them for pests and symptoms "
                + "before adding them to your garden or collection."
        )
    )
}
