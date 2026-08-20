package com.smartplantdoctor.app.data

/**
 * Human-friendly information for a single model label.
 */
data class DiseaseInfo(
    val label: String,
    val plant: String,
    val disease: String,
    val isHealthy: Boolean,
    val summary: String,
    val symptoms: List<String>,
    val treatment: List<String>,
    val prevention: List<String>
)

/**
 * Knowledge base covering every class of the bundled PlantVillage model.
 * Labels are keyed by their trimmed, lower-case form so lookups tolerate the
 * trailing whitespace present in the shipped labels file.
 */
object DiseaseCatalog {

    private val entries: Map<String, DiseaseInfo> = listOf(
        DiseaseInfo(
            label = "apple apple scab",
            plant = "Apple",
            disease = "Apple Scab",
            isHealthy = false,
            summary = "A common fungal disease that spots leaves and fruit, causing early leaf drop and reduced yield.",
            symptoms = listOf(
                "Olive-green to brown velvety spots on leaves",
                "Leaves yellow and drop early",
                "Corky, cracked scabs on fruit"
            ),
            treatment = listOf(
                "Rake up and dispose of fallen leaves and fruit",
                "Apply a fungicide early in the season, starting at bud break",
                "Prune the canopy to improve air flow"
            ),
            prevention = listOf(
                "Plant scab-resistant varieties",
                "Avoid overhead watering",
                "Keep the orchard floor clean of debris"
            )
        ),
        DiseaseInfo(
            label = "apple black rot",
            plant = "Apple",
            disease = "Black Rot",
            isHealthy = false,
            summary = "A fungal rot that attacks leaves, fruit and branches, recognized by its distinctive bullseye leaf spots.",
            symptoms = listOf(
                "Purple spots that grow into 'frog-eye' lesions with a purple ring",
                "Fruit rot with concentric rings",
                "Sunken cankers on branches"
            ),
            treatment = listOf(
                "Prune out infected twigs and cankers",
                "Remove mummified fruit from the tree",
                "Apply a suitable fungicide during the growing season"
            ),
            prevention = listOf(
                "Remove fruit mummies and dead wood each year",
                "Prune to keep the canopy open",
                "Disinfect pruning tools between cuts"
            )
        ),
        DiseaseInfo(
            label = "apple cedar apple rust",
            plant = "Apple",
            disease = "Cedar Apple Rust",
            isHealthy = false,
            summary = "A rust fungus that alternates between apple trees and junipers, producing bright orange leaf spots.",
            symptoms = listOf(
                "Bright yellow-orange spots on upper leaf surfaces",
                "Orange, spore-producing pustules appear later",
                "Fruit may develop similar orange lesions"
            ),
            treatment = listOf(
                "Apply a protective fungicide at the pink-bud stage",
                "Remove nearby juniper/cedar hosts where practical",
                "Pick off and destroy affected leaves early"
            ),
            prevention = listOf(
                "Grow rust-resistant apple cultivars",
                "Avoid planting apples next to junipers",
                "Maintain good air circulation"
            )
        ),
        healthy("apple healthy", "Apple"),
        healthy("blueberry healthy", "Blueberry"),
        DiseaseInfo(
            label = "cherry including sour powdery mildew",
            plant = "Cherry",
            disease = "Powdery Mildew",
            isHealthy = false,
            summary = "A fungal coating that covers young leaves and shoots with a white powder, weakening new growth.",
            symptoms = listOf(
                "White powdery patches on leaves and shoots",
                "Leaves curl, distort and turn pale",
                "Stunted, weak new growth"
            ),
            treatment = listOf(
                "Spray with sulfur or potassium bicarbonate",
                "Prune out heavily infected shoots",
                "Avoid excess nitrogen fertilizer"
            ),
            prevention = listOf(
                "Choose resistant varieties",
                "Improve air circulation with pruning",
                "Water at the base in the morning"
            )
        ),
        healthy("cherry including sour healthy", "Cherry"),
        DiseaseInfo(
            label = "corn maize cercospora leaf spot gray leaf spot",
            plant = "Corn / Maize",
            disease = "Gray Leaf Spot",
            isHealthy = false,
            summary = "A fungal leaf blight that forms rectangular gray-brown lesions, reducing photosynthesis and yield.",
            symptoms = listOf(
                "Small tan spots that widen into rectangular gray-brown lesions",
                "Lesions run parallel to leaf veins",
                "Leaves die back from the bottom of the plant"
            ),
            treatment = listOf(
                "Apply a labeled fungicide at early lesion development",
                "Rotate away from corn for one to two years",
                "Bury or remove crop residue after harvest"
            ),
            prevention = listOf(
                "Plant resistant hybrids",
                "Practice crop rotation",
                "Reduce residue with tillage where suitable"
            )
        ),
        DiseaseInfo(
            label = "corn maize common rust",
            plant = "Corn / Maize",
            disease = "Common Rust",
            isHealthy = false,
            summary = "A rust fungus producing cinnamon-brown pustules on leaves, favored by cool, humid weather.",
            symptoms = listOf(
                "Small, round to elongated cinnamon-brown pustules",
                "Pustules on both leaf surfaces",
                "Severe infections yellow and dry the leaves"
            ),
            treatment = listOf(
                "Apply a fungicide only when infection is severe and early",
                "Irrigate to reduce plant stress",
                "Remove volunteer corn that carries the disease"
            ),
            prevention = listOf(
                "Use rust-resistant hybrids",
                "Plant early to avoid peak spore periods",
                "Rotate crops"
            )
        ),
        DiseaseInfo(
            label = "corn maize northern leaf blight",
            plant = "Corn / Maize",
            disease = "Northern Leaf Blight",
            isHealthy = false,
            summary = "A fungal blight that forms long, cigar-shaped gray-green lesions, a serious threat in humid conditions.",
            symptoms = listOf(
                "Long, cigar-shaped gray-green lesions",
                "Lesions turn brown as they mature",
                "Lower leaves are affected first"
            ),
            treatment = listOf(
                "Apply a labeled fungicide early if disease pressure is high",
                "Plant resistant hybrids",
                "Manage residue with rotation or tillage"
            ),
            prevention = listOf(
                "Grow resistant hybrids",
                "Rotate crops and bury residue",
                "Scout fields regularly"
            )
        ),
        healthy("corn maize healthy", "Corn / Maize"),
        DiseaseInfo(
            label = "grape black rot",
            plant = "Grape",
            disease = "Black Rot",
            isHealthy = false,
            summary = "A destructive fungal disease that shrivels berries into black mummies and spots the leaves.",
            symptoms = listOf(
                "Small brown circular spots on leaves",
                "Berries shrivel into hard, black mummies",
                "Dark lesions may appear on shoots"
            ),
            treatment = listOf(
                "Remove and destroy mummified berries",
                "Apply fungicide early in the season",
                "Prune for open canopy and air flow"
            ),
            prevention = listOf(
                "Remove all mummies during winter pruning",
                "Use good canopy management",
                "Apply protectant fungicides on schedule"
            )
        ),
        DiseaseInfo(
            label = "grape esca black measles",
            plant = "Grape",
            disease = "Esca / Black Measles",
            isHealthy = false,
            summary = "A fungal complex that causes 'tiger stripe' leaf symptoms and dark spotting on berries; there is no cure.",
            symptoms = listOf(
                "Interveinal yellowing with a 'tiger stripe' pattern",
                "Dark spots ('measles') on berries",
                "Gradual decline of infected vines"
            ),
            treatment = listOf(
                "No chemical cure — remove severely infected vines",
                "Prune out dead and infected wood",
                "Avoid large pruning wounds"
            ),
            prevention = listOf(
                "Use clean, certified planting material",
                "Minimize large pruning wounds",
                "Maintain balanced irrigation and nutrition"
            )
        ),
        DiseaseInfo(
            label = "grape leaf blight isariopsis leaf spot",
            plant = "Grape",
            disease = "Leaf Blight (Isariopsis Leaf Spot)",
            isHealthy = false,
            summary = "A fungal leaf spot common in humid regions that causes angular dark spots and premature defoliation.",
            symptoms = listOf(
                "Angular dark-brown spots with yellow halos",
                "Spots merge and kill large leaf areas",
                "Premature leaf fall weakens the vine"
            ),
            treatment = listOf(
                "Apply copper or mancozeb fungicides",
                "Remove and destroy fallen leaves",
                "Improve air circulation around vines"
            ),
            prevention = listOf(
                "Avoid overhead irrigation",
                "Space vines for good airflow",
                "Apply dormant-season sprays where recommended"
            )
        ),
        healthy("grape healthy", "Grape"),
        DiseaseInfo(
            label = "orange haunglongbing citrus greening",
            plant = "Orange / Citrus",
            disease = "Huanglongbing (Citrus Greening)",
            isHealthy = false,
            summary = "A bacterial disease spread by psyllid insects; incurable and devastating to citrus worldwide.",
            symptoms = listOf(
                "Blotchy, mottled yellowing of leaves",
                "Yellow shoots and twig dieback",
                "Small, lopsided fruit that stays green and tastes bitter"
            ),
            treatment = listOf(
                "No cure — remove infected trees to protect neighbors",
                "Control the Asian citrus psyllid vector",
                "Feed and water trees to prolong productive life"
            ),
            prevention = listOf(
                "Plant certified disease-free trees only",
                "Manage psyllid populations",
                "Report suspected cases to local authorities"
            )
        ),
        DiseaseInfo(
            label = "peach bacterial spot",
            plant = "Peach",
            disease = "Bacterial Spot",
            isHealthy = false,
            summary = "A bacterial disease that spots and pits leaves and fruit, especially in warm, wet weather.",
            symptoms = listOf(
                "Small dark spots on leaves that drop out, leaving a shot-hole look",
                "Yellowing and premature leaf drop",
                "Pitted, cracked lesions on fruit"
            ),
            treatment = listOf(
                "Apply copper-based sprays early in the season",
                "Prune out infected twigs",
                "Avoid working among trees when foliage is wet"
            ),
            prevention = listOf(
                "Plant resistant cultivars",
                "Avoid overhead watering",
                "Maintain tree vigor with balanced nutrition"
            )
        ),
        healthy("peach healthy", "Peach"),
        DiseaseInfo(
            label = "pepper bell bacterial spot",
            plant = "Bell Pepper",
            disease = "Bacterial Spot",
            isHealthy = false,
            summary = "A bacterial disease causing water-soaked spots on leaves and fruit, thriving in warm, wet weather.",
            symptoms = listOf(
                "Water-soaked spots that turn dark and greasy",
                "Leaf yellowing and drop",
                "Raised, scabby lesions on fruit"
            ),
            treatment = listOf(
                "Apply copper-based bactericides",
                "Remove and destroy badly infected plants",
                "Avoid overhead watering"
            ),
            prevention = listOf(
                "Use certified disease-free seed and transplants",
                "Rotate crops away from peppers and tomatoes",
                "Space plants for good air flow"
            )
        ),
        healthy("pepper bell healthy", "Bell Pepper"),
        DiseaseInfo(
            label = "potato early blight",
            plant = "Potato",
            disease = "Early Blight",
            isHealthy = false,
            summary = "A fungal disease causing target-shaped spots on older leaves, reducing yield when severe.",
            symptoms = listOf(
                "Dark brown spots with concentric rings (target pattern)",
                "Yellowing of lower leaves",
                "Stem and tuber lesions in heavy infections"
            ),
            treatment = listOf(
                "Apply chlorothalonil or mancozeb fungicides",
                "Remove and destroy infected leaves",
                "Hill soil and mulch to reduce splash"
            ),
            prevention = listOf(
                "Rotate crops and use certified seed",
                "Avoid overhead irrigation",
                "Grow resistant varieties where available"
            )
        ),
        DiseaseInfo(
            label = "potato late blight",
            plant = "Potato",
            disease = "Late Blight",
            isHealthy = false,
            summary = "The infamous blight behind the Irish famine; it spreads explosively in cool, wet weather.",
            symptoms = listOf(
                "Large water-soaked dark lesions on leaves",
                "White mold on the underside of lesions",
                "Rapid collapse and rotting of tubers"
            ),
            treatment = listOf(
                "Apply preventive copper or mancozeb sprays",
                "Remove and destroy infected plants immediately",
                "Harvest and store only healthy tubers"
            ),
            prevention = listOf(
                "Use certified disease-free seed potatoes",
                "Plant resistant varieties",
                "Avoid overhead watering and scout regularly"
            )
        ),
        healthy("potato healthy", "Potato"),
        healthy("raspberry healthy", "Raspberry"),
        healthy("soybean healthy", "Soybean"),
        DiseaseInfo(
            label = "squash powdery mildew",
            plant = "Squash",
            disease = "Powdery Mildew",
            isHealthy = false,
            summary = "A fungal disease covering leaves in white powder, weakening plants and reducing fruit quality.",
            symptoms = listOf(
                "White powdery coating on leaves and stems",
                "Leaves yellow and wither",
                "Stunted growth and smaller fruit"
            ),
            treatment = listOf(
                "Spray with sulfur, potassium bicarbonate or neem oil",
                "Remove badly infected leaves",
                "Apply fungicide at the first sign of disease"
            ),
            prevention = listOf(
                "Grow mildew-resistant varieties",
                "Space plants for air circulation",
                "Water at the base in the morning"
            )
        ),
        DiseaseInfo(
            label = "strawberry leaf scorch",
            plant = "Strawberry",
            disease = "Leaf Scorch",
            isHealthy = false,
            summary = "A fungal disease producing dark blotches that scorch leaf edges, weakening the plant over time.",
            symptoms = listOf(
                "Small purple spots that enlarge into dark blotches",
                "Leaf edges turn brown and 'scorched'",
                "No white center in the spots (unlike leaf spot)"
            ),
            treatment = listOf(
                "Remove and destroy infected leaves",
                "Apply a labeled fungicide",
                "Renovate and thin strawberry beds"
            ),
            prevention = listOf(
                "Plant resistant cultivars",
                "Space plants and rows well",
                "Avoid wetting foliage"
            )
        ),
        healthy("strawberry healthy", "Strawberry"),
        DiseaseInfo(
            label = "tomato bacterial spot",
            plant = "Tomato",
            disease = "Bacterial Spot",
            isHealthy = false,
            summary = "A bacterial disease producing dark greasy lesions on leaves, stems and fruit in warm, wet weather.",
            symptoms = listOf(
                "Small dark, greasy lesions on leaves and stems",
                "Yellowing and drop of infected leaves",
                "Raised, scabby spots on fruit"
            ),
            treatment = listOf(
                "Apply copper-based sprays",
                "Remove and destroy infected plants",
                "Avoid handling plants when wet"
            ),
            prevention = listOf(
                "Use certified seed and disease-free transplants",
                "Rotate crops and use drip irrigation",
                "Space plants for airflow"
            )
        ),
        DiseaseInfo(
            label = "tomato early blight",
            plant = "Tomato",
            disease = "Early Blight",
            isHealthy = false,
            summary = "A fungal disease producing bullseye spots that start on lower leaves and move up the plant.",
            symptoms = listOf(
                "Brown spots with concentric rings",
                "Yellowing around lesions",
                "Dark stem cankers and fruit rot near the stem"
            ),
            treatment = listOf(
                "Apply chlorothalonil or mancozeb fungicides",
                "Remove infected lower leaves",
                "Mulch to reduce soil splash"
            ),
            prevention = listOf(
                "Rotate crops and stake plants",
                "Avoid overhead watering",
                "Grow resistant varieties"
            )
        ),
        DiseaseInfo(
            label = "tomato late blight",
            plant = "Tomato",
            disease = "Late Blight",
            isHealthy = false,
            summary = "A fast-moving fungal disease that can destroy a crop in days during cool, wet weather.",
            symptoms = listOf(
                "Water-soaked gray-green lesions on leaves",
                "White mold on the underside of leaves",
                "Brown, firm rot on fruit"
            ),
            treatment = listOf(
                "Apply preventive copper or mancozeb sprays",
                "Destroy infected plants immediately",
                "Keep foliage as dry as possible"
            ),
            prevention = listOf(
                "Use certified seed and healthy transplants",
                "Space and prune for airflow",
                "Avoid overhead watering"
            )
        ),
        DiseaseInfo(
            label = "tomato leaf mold",
            plant = "Tomato",
            disease = "Leaf Mold",
            isHealthy = false,
            summary = "A fungal disease of humid conditions — especially greenhouses — marked by velvety mold under leaves.",
            symptoms = listOf(
                "Pale yellow spots on upper leaf surfaces",
                "Olive-green velvety mold underneath",
                "Leaves yellow and drop"
            ),
            treatment = listOf(
                "Apply a labeled fungicide",
                "Remove infected leaves",
                "Improve ventilation and reduce humidity"
            ),
            prevention = listOf(
                "Improve air circulation and ventilation",
                "Keep greenhouse humidity low",
                "Grow resistant varieties"
            )
        ),
        DiseaseInfo(
            label = "tomato septoria leaf spot",
            plant = "Tomato",
            disease = "Septoria Leaf Spot",
            isHealthy = false,
            summary = "A fungal disease with small gray-centered spots that defoliate plants from the bottom up.",
            symptoms = listOf(
                "Small circular spots with gray centers and dark margins",
                "Yellowing leaves",
                "Defoliation starting on lower leaves"
            ),
            treatment = listOf(
                "Apply chlorothalonil or mancozeb fungicides",
                "Remove and destroy infected leaves",
                "Mulch to prevent soil splash"
            ),
            prevention = listOf(
                "Rotate crops away from tomatoes",
                "Avoid overhead watering",
                "Improve air flow with staking and spacing"
            )
        ),
        DiseaseInfo(
            label = "tomato spider mites two spotted spider mite",
            plant = "Tomato",
            disease = "Two-Spotted Spider Mite",
            isHealthy = false,
            summary = "Tiny sap-sucking mites that speckle and bronze leaves and can web over plants in hot, dry weather.",
            symptoms = listOf(
                "Fine yellow stippling on leaves",
                "Bronzing and drying of foliage",
                "Fine webbing on the underside of leaves"
            ),
            treatment = listOf(
                "Spray with insecticidal soap or neem oil",
                "Blast plants with a strong jet of water",
                "Introduce predatory mites"
            ),
            prevention = listOf(
                "Avoid dusty, dry conditions",
                "Inspect new plants before introducing them",
                "Avoid excess nitrogen fertilizer"
            )
        ),
        DiseaseInfo(
            label = "tomato target spot",
            plant = "Tomato",
            disease = "Target Spot",
            isHealthy = false,
            summary = "A fungal disease producing ringed 'target' spots on leaves, stems and fruit in warm, humid weather.",
            symptoms = listOf(
                "Brown spots with concentric rings on leaves",
                "Lesions on stems and fruit",
                "Leaf yellowing and drop"
            ),
            treatment = listOf(
                "Apply chlorothalonil-based fungicides",
                "Remove infected leaves and debris",
                "Improve air circulation"
            ),
            prevention = listOf(
                "Rotate crops",
                "Space and stake plants for airflow",
                "Use resistant varieties where available"
            )
        ),
        DiseaseInfo(
            label = "tomato tomato yellow leaf curl virus",
            plant = "Tomato",
            disease = "Tomato Yellow Leaf Curl Virus",
            isHealthy = false,
            summary = "A whitefly-transmitted virus that stunts plants and curls their leaves; there is no cure.",
            symptoms = listOf(
                "Upward curling and yellowing of leaves",
                "Stunted, bushy growth",
                "Reduced flowering and fruit set"
            ),
            treatment = listOf(
                "No cure — remove and destroy infected plants",
                "Control whiteflies with traps and insecticides",
                "Use reflective mulch to repel whiteflies"
            ),
            prevention = listOf(
                "Grow resistant varieties",
                "Manage whitefly populations",
                "Use virus-free transplants"
            )
        ),
        DiseaseInfo(
            label = "tomato tomato mosaic virus",
            plant = "Tomato",
            disease = "Tomato Mosaic Virus",
            isHealthy = false,
            summary = "A highly contagious virus causing mottled leaves and stunted growth; spread by touch and tools.",
            symptoms = listOf(
                "Mottled light-and-dark green leaves",
                "Distorted, fern-like leaf growth",
                "Stunted plants and mottled fruit"
            ),
            treatment = listOf(
                "No cure — remove and destroy infected plants",
                "Disinfect tools and wash hands between plants",
                "Control aphids that spread the virus"
            ),
            prevention = listOf(
                "Grow resistant varieties",
                "Do not smoke near plants (tobacco carries the virus)",
                "Sanitize tools and stakes"
            )
        ),
        healthy("tomato healthy", "Tomato")
    ).associateBy { it.label }

    /** Returns catalog info for a raw model label, or null if unknown. */
    fun lookup(label: String): DiseaseInfo? = entries[normalize(label)]

    private fun normalize(label: String): String = label.trim().lowercase()

    private fun healthy(label: String, plant: String) = DiseaseInfo(
        label = label,
        plant = plant,
        disease = "Healthy",
        isHealthy = true,
        summary = "No disease detected. The leaf looks healthy — keep up the good care!",
        symptoms = emptyList(),
        treatment = listOf(
            "Continue regular watering and feeding",
            "Prune dead or crowded growth",
            "Monitor for early signs of stress"
        ),
        prevention = listOf(
            "Inspect plants weekly",
            "Keep tools clean",
            "Maintain consistent watering and good airflow"
        )
    )
}
