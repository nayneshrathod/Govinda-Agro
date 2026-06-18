package com.example.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object LanguageManager {
    var isMarathi by mutableStateOf(true) // Default to Marathi

    fun toggleLanguage() {
        isMarathi = !isMarathi
    }

    fun getString(en: String, mr: String): String {
        return if (isMarathi) mr else en
    }
    
    // Core translation mappings for all screens
    val translations = mapOf(
        "app_title" to ("Govinda Agro & Welding" to "गोविंदा ॲग्रो व वेल्डिंग"),
        "app_subtitle" to ("Manoj Lohar (Rathod)" to "मनोज लोहार (राठोड)"),
        "home" to ("Home" to "मुख्यपृष्ठ"),
        "catalog" to ("Products" to "उत्पादने"),
        "media" to ("Videos & Reels" to "व्हिडिओ आणि रील्स"),
        "contact" to ("Contact Us" to "संपर्क करा"),
        "view_all" to ("View All" to "सर्व पहा"),
        "categories" to ("Categories" to "वर्ग"),
        "featured_products" to ("Featured Products" to "खास उत्पादने"),
        "contact_expert" to ("Contact expert Manoj Champalal Lohar now for a direct quote or field demonstration queries." to "उत्कृष्ट ऑफर मिळवण्यासाठी मनोज चंपालाल लोहार यांच्याशी आजच संपर्क साधा."),
        "call_now" to ("Call Now" to "कॉल करा"),
        "inquire_whatsapp" to ("WhatsApp Inquiry" to "व्हॉट्सॲप चौकशी"),
        "proprietor" to ("Proprietor" to "प्रोप्रायटर"),
        "helpline" to ("Farmer Helpline" to "शेतकरी मदत केंद्र"),
        "address" to ("Nardana, Tal. Sindkheda, Dist. Dhule" to "नरडाणा, ता. शिंदखेडा, जि. धुळे"),
        "specifications" to ("Specifications" to "तपशील / वैशिष्ट्ये"),
        "hp_required" to ("HP Required" to "आवश्यक ट्रॅक्टर एचपी"),
        "weight" to ("Weight" to "वजन"),
        "width" to ("Dimensions" to "आकारमान"),
        "key_features" to ("Key Features" to "महत्त्वाची वैशिष्ट्ये"),
        "price" to ("Price Info" to "दर / किंमत"),
        "working_hours" to ("Working Hours: 8:00 AM - 8:00 PM" to "कामाची वेळ: सकाळी ८:०० ते रात्री ८:००"),
        "map_location" to ("Our Workshop Location" to "आमच्या वर्कशॉपचे स्थान"),
        "get_directions" to ("Get Directions on Google Map" to "गुगल मॅपवर दिशा मिळवा"),
        "address_label" to ("Address" to "पत्ता"),
        "address_details" to ("Opposite M. D. College, Amalner Road, Nardana, Tal. Sindkheda, Dist. Dhule" to "M. D. College समोर, अमळनेर रोड, नरडाणा, ता. शिंदखेडा, जि. धुळे"),
        "owner_name" to ("Manoj Champalal Lohar (Rathod)" to "मनोज चंपालाल लोहार (राठोड)"),
        "manager" to ("Owner / Operator" to "संचालक / मालक"),
        "call" to ("Call" to "फोन करा"),
        "direction" to ("Navigate" to "नकाशा"),
        "bilingual_card" to ("Digital Visiting Card" to "डिजिटल व्हिजिटिंग कार्ड"),
        "share_card" to ("Share Business Card" to "कारण कार्ड शेअर करा"),
        "trolleys_tankers" to ("Trolleys & Tankers" to "ट्रॉली आणि टँकर"),
        "sowing_tillage" to ("Sowing & Tillage" to "पेरणी आणि नांगरणी"),
        "shutters_gates" to ("Shutters & Gates" to "शटर आणि गेट्स"),
        "machinery_repair" to ("Machinery Repair" to "मशिनरी दुरुस्ती"),
        "search_hint" to ("Search premium tools..." to "उत्पादने शोधा..."),
        "all_items" to ("All Implements" to "सर्व अवजारे"),
        "no_products" to ("No items match your search or filter." to "शोध जुळत असलेला कोणताही प्रकार नाही.")
    )

    fun t(key: String): String {
        val entry = translations[key] ?: return key
        return if (isMarathi) entry.second else entry.first
    }
}
