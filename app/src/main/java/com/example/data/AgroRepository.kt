package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Nature
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.ui.graphics.vector.ImageVector

data class Product(
    val id: String,
    val name: String,
    val category: String,
    val description: String,
    val price: String,
    val hpRequired: String,
    val weight: String,
    val width: String,
    val keyFeatures: List<String>,
    val icon: ImageVector
)

data class ReelVideo(
    val id: String,
    val title: String,
    val description: String,
    val productName: String,
    val duration: String,
    val views: String,
    val likes: Int,
    val fieldActionType: String // e.g., "Plowing", "Sowing", "Soil Prep"
)

object AgroRepository {
    val categories = listOf(
        "Trolleys & Tankers" to Icons.Default.LocalShipping,
        "Sowing & Tillage" to Icons.Default.Agriculture,
        "Shutters & Gates" to Icons.Default.Build,
        "Machinery Repair" to Icons.Default.Settings
    )

    val products = listOf(
        Product(
            id = "p1",
            name = "Tractor Trolley / Heavy Dump Trailer (ट्रॅक्टर ट्रॉली)",
            category = "Trolleys & Tankers",
            description = "उच्च दर्जाचे चॅनेल व पत्रा वापरून बनवलेली अत्यंत मजबूत व टिकावू हायड्रोलिक ट्रॅक्टर ट्रॉली. शेती माल आणि अवजड वाळू, माती वाहतुकीसाठी उत्तम पर्याय. (Premium quality structural steel tipping trailer built to handle heavy agricultural transport and rough terrain.)",
            price = "Contact Manoj Lohar (Rathod) for Best Offer",
            hpRequired = "35 - 65 HP",
            weight = "1,150 kg (unloaded)",
            width = "8 ft x 5 ft x 2 ft (Customizable)",
            keyFeatures = listOf(
                "Robust single-stroke heavy lifting hydraulic jack",
                "High-grade military-type heavy duty tires and axle",
                "Durable dual channel structural frame with secure safety door locking"
            ),
            icon = Icons.Default.LocalShipping
        ),
        Product(
            id = "p2",
            name = "Agricultural Water Tanker (पाण्याचे टँकर)",
            category = "Trolleys & Tankers",
            description = "शेती आणि पिण्याच्या पाण्याच्या सप्लायसाठी अतिशय खात्रीशिर पाण्याचे टँकर. गंजरोधक कोटिंग आणि दर्जेदार वेल्डिंग युनिट. (Extremely durable water tanker for crop irrigation and water distribution, featuring leak-proof heavy welding and professional inner protective lining.)",
            price = "Request Price Quote / दर पत्रक मिळवा",
            hpRequired = "35 - 55 HP",
            weight = "950 kg",
            width = "3000L - 5000L Capacity",
            keyFeatures = listOf(
                "Heavy-gauge steel sheets built to withstand heavy hydraulic pressure",
                "Leak-proof automatic double-seal welding work",
                "Sturdy high-traction wheels with integrated mudguards and heavy tow-hook"
            ),
            icon = Icons.Default.LocalShipping
        ),
        Product(
            id = "p3",
            name = "Automatic Seed Drill / Sowing Machine (पेरणी यंत्र)",
            category = "Sowing & Tillage",
            description = "दर्जेदार पेरणी यंत्र - धान्य व खते एकाच वेळी योग्य खोलीवर आणि अंतर ठेवून पेरण्यासाठी डिझाइन केलेले. वाया जाणारे बियाणे वाचून योग्य उगवण क्षमता प्रदान करते. (Uniform multi-row seed drill suitable for sowing wheat, soybean, maize, pulses perfectly in a single run.)",
            price = "Contact Creator",
            hpRequired = "35 - 45 HP",
            weight = "340 kg",
            width = "9 Row / 11 Row Options",
            keyFeatures = listOf(
                "Easily adjustable seed-to-seed spacing & fertilizer distribution rate",
                "Rust-proof premium dual-compartment seed and fertilizer distribution box",
                "Heavy-duty spring protection mechanism on tynes for stone protection"
            ),
            icon = Icons.Default.Nature
        ),
        Product(
            id = "p4",
            name = "Tractor Reversible / Disc Plough (पलटी नांगर)",
            category = "Sowing & Tillage",
            description = "कठीण आणि काळ्या मातीच्या खोल नांगरणीसाठी बनवलेले अत्यंत मजबूत नांगर. जमिनीची सुपीकता व वायुवीजन सुधारण्यासाठी अत्यंत फायदेशीर. (Tough structural steel disc plow built for difficult rocky and clay agricultural land pre-sowing prep.)",
            price = "Request Custom Manufacture",
            hpRequired = "40 - 60 HP",
            weight = "380 kg",
            width = "2-Bottom / 3-Bottom Ploughs",
            keyFeatures = listOf(
                "High-grade wear-resistant carbon steel scraping blades",
                "Double pivot heavy reversible gear for bidirectional operations",
                "Perfect 3-point linkage system mounting directly to heavy tractors"
            ),
            icon = Icons.Default.Terrain
        ),
        Product(
            id = "p5",
            name = "Rolling Shutters & Steel Gates (लोखंडी शटर व गेट)",
            category = "Shutters & Gates",
            description = "दुकान, गोडाऊन, शेतीचे शेड आणि गॅरेजसाठी अतिशय सुरक्षित लोखंडी रोलिंग शटर, बारीक वेल्डिंग गेट्स व चॅनल दरवाजे. उत्कृष्ट सुरक्षा देणारा मजबूत पर्याय. (High durability sliding and rolling shutter gates fabricated with precision welds, offering heavy-duty safety for storefronts and grain silos.)",
            price = "Made to Order - Call for Quote",
            hpRequired = "N/A",
            weight = "Custom as per Size",
            width = "Designed as per client dimensions",
            keyFeatures = listOf(
                "Smooth oil-lubricated high-grade balanced tension spring system",
                "Heavy-duty locking channels and safety slide locks",
                "Rust-resistant grey primer coating applied to all joints"
            ),
            icon = Icons.Default.Build
        ),
        Product(
            id = "p6",
            name = "Machinery Servicing & Custom Gas Cutting (दुरुस्ती व गॅस कटिंग)",
            category = "Machinery Repair",
            description = "रोटवाटरचे रोटर सर्व्हिसिंग, पेरणी यंत्र रिपेअरिंग, शेड वेल्डिंग आणि सर्व प्रकारच्या अवजारांची दुरुस्ती. गॅस कटिंगचे सर्व अवघड कामे अचूकपणे केली जातात. (Expert repairs, bearing replacements, rotor alignment checks for rotavator machines, and professional arc and gas cutting services.)",
            price = "Affordable Workshop Rates / वाजवी दर",
            hpRequired = "N/A",
            weight = "N/A",
            width = "At Nardana Workshop",
            keyFeatures = listOf(
                "Precision electric arc welding and gas cutting machinery",
                "Quick on-demand farm equipment breakdown response and parts assembly",
                "Genuine strong spare parts and bearings provided for longevity"
            ),
            icon = Icons.Default.Settings
        )
    )

    val reelsList = listOf(
        ReelVideo(
            id = "r1",
            title = "Heavy hydraulic trolley test at Govinda Welding",
            description = "Watch the 10-Ton Single stroke hydraulic tipper unloading complete sand block safely at 45 degree tipping angle at Nardana workshop.",
            productName = "Tractor Trolley / Heavy Dump Trailer (ट्रॅक्टर ट्रॉली)",
            duration = "0:35",
            views = "8.4K",
            likes = 789,
            fieldActionType = "Unloading"
        ),
        ReelVideo(
            id = "r2",
            title = "Water tanker pressure weld & leak test",
            description = "Water tanker pressure leak testing using automatic high pressure seal checks at Manoj Lohar (Rathod)'s workshop. 100% leak-proof guaranteed.",
            productName = "Agricultural Water Tanker (पाण्याचे टँकर)",
            duration = "0:42",
            views = "11.2K",
            likes = 945,
            fieldActionType = "Leakage Check"
        ),
        ReelVideo(
            id = "r3",
            title = "Automatic Seed Drill 9-Row sowing demo",
            description = "Witness the high-performance Govinda sowing machine sowing wheat uniformly in soft black soil in local farmer's field.",
            productName = "Automatic Seed Drill / Sowing Machine (पेरणी यंत्र)",
            duration = "0:28",
            views = "6.5K",
            likes = 482,
            fieldActionType = "Sowing"
        ),
        ReelVideo(
            id = "r4",
            title = "Reversible Plow steel turn demonstration",
            description = "Deep clay soil inversion by Govinda 3-disk plow with high carbon wear-resistant blades under hard soil dry conditions.",
            productName = "Tractor Reversible / Disc Plough (पलटी नांगर)",
            duration = "0:30",
            views = "9.1K",
            likes = 612,
            fieldActionType = "Deep Plowing"
        )
    )
}
